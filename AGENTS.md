# ZOONIQ — PET FASHION HOUSE (Workspace Rules)

## Brand & Design System (Jewel-Tone Atelier)
- **Brand Name:** ZOONIQ — PET FASHION HOUSE
- **Tagline:** Paws. Pose. Slay.
- **Colors:**
  - Warm Ivory Canvas: `#FBF8F3`
  - Champagne Silk Surface: `#F3ECE1`
  - Royal Emerald Primary: `#0D3B2E`
  - Regal Maroon Festive Accent (Indian Ethnic / Utsav): `#6B1D2F`
  - Burnished Gold Highlight: `#C9A24B`
  - Rich Espresso Text: `#1C1613`
- **Typography:** Playfair Display (headings) + Plus Jakarta Sans (UI, filters, tables).

## Architecture & ₹0/Month Hosting Constraints
- **Monorepo Layout:** `/backend` (Java 21, Spring Boot 3, Maven, Spring Data JPA, Spring Security 6) and `/frontend` (React 18, Vite, TypeScript, Tailwind CSS).
- **Database:** PostgreSQL (Neon or Supabase free tier via JDBC env vars; H2/Testcontainers only for tests).
- **Container Memory Limit:** Tune `backend/Dockerfile` for 512 MB RAM free containers (`JAVA_OPTS="-Xmx300m -Xss256k -XX:+UseContainerSupport"`).
- **Checkout:** Default to ₹0-fee WhatsApp + UPI Checkout (persist order in PostgreSQL first, generate `ZNQ-YYYY-XXXX`, then open pre-filled WhatsApp Business link).

## Engineering & Security Invariants
- Never hardcode secrets, DB passwords, or JWT keys; read all config from environment variables and maintain `.env.example`.
- Use Java `record` DTOs with Jakarta Bean Validation (`@NotBlank`, `@Min`, `@Email`, `@Pattern`) on all request payloads.
- Protect every `/api/admin/**` route with `@PreAuthorize("hasRole('ADMIN')")` and stateless JWT auth (Access Token + HttpOnly Refresh Cookie) + `BCryptPasswordEncoder`.
- Use `@Transactional` + `@Version` optimistic locking whenever decrementing or restoring `product_variants.stock_qty`.
- Return RFC-7807 `ProblemDetail` errors via `@RestControllerAdvice`; never leak stack traces.
- Never delete brands or cloth styles that have linked products—soft-delete (`is_active = false`) instead.
- Validate uploaded images strictly (`image/jpeg`, `image/png`, `image/webp`, max 5 MB).

## Verification Commands
- Backend tests: `cd backend && mvn test`
- Frontend build: `cd frontend && npm run build`
