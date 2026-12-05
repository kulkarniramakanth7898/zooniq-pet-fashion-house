package com.zooniq;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.zooniq.domain.ProductVariant;
import com.zooniq.dto.AuthDtos.LoginRequest;
import com.zooniq.dto.CustomOrderDtos.CreateCustomOrderRequest;
import com.zooniq.dto.OrderDtos.CreateOrderRequest;
import com.zooniq.dto.OrderDtos.OrderItemRequest;
import com.zooniq.dto.OrderDtos.UpdateOrderStatusRequest;
import com.zooniq.repository.ClothStyleRepository;
import com.zooniq.repository.ProductVariantRepository;
import com.zooniq.service.OrderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.*;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class ZooniqBackendTests {

    @Autowired private MockMvc mockMvc;
    @Autowired private ObjectMapper objectMapper;
    @Autowired private ProductVariantRepository variantRepository;
    @Autowired private ClothStyleRepository clothStyleRepository;
    @Autowired private OrderService orderService;

    @Test
    void adminRoutesRequireAdminRole() throws Exception {
        mockMvc.perform(get("/api/admin/kpis"))
                .andExpect(status().isUnauthorized());

        String loginJson = objectMapper.writeValueAsString(
                new LoginRequest("admin@zooniq.in", "TestAdminPassword123!"));

        MvcResult loginResult = mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.accessToken").isNotEmpty())
                .andReturn();

        String token = objectMapper.readTree(loginResult.getResponse().getContentAsString())
                .get("accessToken").asText();

        mockMvc.perform(get("/api/admin/kpis")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalProducts").isNumber());
    }

    @Test
    void stockDecrementPreventsOversellingUnderConcurrency() throws Exception {
        ProductVariant variant = variantRepository.findAll().stream()
                .filter(v -> v.getStockQty() > 0)
                .findFirst()
                .orElseThrow();
        variant.setStockQty(1);
        variant = variantRepository.saveAndFlush(variant);
        final Long variantId = variant.getId();

        ExecutorService pool = Executors.newFixedThreadPool(2);
        CountDownLatch latch = new CountDownLatch(1);

        Callable<Boolean> placeOrderTask = () -> {
            latch.await();
            try {
                orderService.createOrder(new CreateOrderRequest(
                        "Aarav Sharma", "9876543210", "aarav@example.com",
                        "14 MG Road", "Bengaluru", "560001",
                        List.of(new OrderItemRequest(variantId, 1))
                ));
                return true;
            } catch (Exception ex) {
                return false;
            }
        };

        Future<Boolean> f1 = pool.submit(placeOrderTask);
        Future<Boolean> f2 = pool.submit(placeOrderTask);
        latch.countDown();

        int successes = (f1.get() ? 1 : 0) + (f2.get() ? 1 : 0);
        pool.shutdown();

        assertThat(successes).isEqualTo(1);
        ProductVariant reloaded = variantRepository.findById(variantId).orElseThrow();
        assertThat(reloaded.getStockQty()).isEqualTo(0);
    }

    @Test
    void cancellingOrderRestoresVariantStock() {
        ProductVariant variant = variantRepository.findAll().stream()
                .filter(v -> v.getStockQty() >= 2)
                .findFirst()
                .orElseThrow();
        int initialStock = variant.getStockQty();

        var created = orderService.createOrder(new CreateOrderRequest(
                "Meera Nair", "9811122233", "meera@example.com",
                "22 Indiranagar", "Bengaluru", "560038",
                List.of(new OrderItemRequest(variant.getId(), 2))
        ));

        assertThat(variantRepository.findById(variant.getId()).orElseThrow().getStockQty())
                .isEqualTo(initialStock - 2);

        orderService.updateOrderStatus(created.id(), new UpdateOrderStatusRequest("REFUNDED", "CANCELLED"));

        assertThat(variantRepository.findById(variant.getId()).orElseThrow().getStockQty())
                .isEqualTo(initialStock);
    }

    @Test
    void customOrderCreationAndImageValidation() throws Exception {
        Long styleId = clothStyleRepository.findAll().getFirst().getId();
        var req = new CreateCustomOrderRequest(
                "Kavya Iyer", "9822334455", "kavya@example.com",
                "Nawab", "DOG", "Pug", "BARREL",
                styleId, 34, 52, 33, "M", "NAWAB", "Royal Emerald & Gold", "Diwali"
        );
        MockMultipartFile orderPart = new MockMultipartFile(
                "order", "", MediaType.APPLICATION_JSON_VALUE,
                objectMapper.writeValueAsBytes(req));

        MockMultipartFile validPng = new MockMultipartFile(
                "photo", "nawab.png", "image/png", new byte[]{1, 2, 3, 4});

        mockMvc.perform(multipart("/api/custom-orders")
                        .file(orderPart)
                        .file(validPng))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.ticketNumber").isNotEmpty())
                .andExpect(jsonPath("$.stitchingStatus").value("PENDING_REVIEW"));

        MockMultipartFile invalidFile = new MockMultipartFile(
                "photo", "bad.txt", "text/plain", "not-an-image".getBytes(StandardCharsets.UTF_8));

        mockMvc.perform(multipart("/api/custom-orders")
                        .file(orderPart)
                        .file(invalidFile))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.title").value("Invalid Request"));
    }
}
