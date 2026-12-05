# ZOONIQ — PET FASHION HOUSE: ₹0/Month Deployment Guide

This stack is engineered to run at **₹0/month** on free-tier cloud infrastructure:

1. **PostgreSQL Database:** [Neon](https://neon.tech) (or Supabase Free Tier)
2. **Spring Boot Backend:** [Render](https://render.com) Free Web Service (512 MB RAM Docker container)
3. **React + Vite Frontend:** [Cloudflare Pages](https://pages.cloudflare.com)

---

## 1. Database — Neon PostgreSQL (₹0/month)
1. Create a free Neon project (`zooniq`).
2. Copy the JDBC connection string:
   ```text
   jdbc:postgresql://<neon-host>/zooniq?sslmode=require
   ```
3. Flyway automatically runs `V1__init_schema.sql` on first backend boot, and `DataSeeder` seeds the initial `ROLE_ADMIN`, 12 breed profiles, starter brands, cloth styles, and sample products.

## 2. Backend — Render Web Service (512 MB RAM Free Tier)
1. Create a **New Web Service** connected to your repository with:
   - **Root Directory:** `backend`
   - **Runtime:** Docker (`backend/Dockerfile` sets `JAVA_OPTS="-Xmx300m -Xss256k -XX:+UseContainerSupport"`)
2. Set Environment Variables (never hardcode secrets):
   - `SPRING_DATASOURCE_URL`: `jdbc:postgresql://<neon-host>/zooniq?sslmode=require`
   - `SPRING_DATASOURCE_USERNAME`: `<neon-user>`
   - `SPRING_DATASOURCE_PASSWORD`: `<neon-password>`
   - `JWT_SECRET`: `<64+ char random secret>`
   - `ADMIN_EMAIL`: `admin@zooniq.in`
   - `ADMIN_PASSWORD`: `<strong-admin-password>`
   - `FRONTEND_URL`: `https://zooniq.pages.dev` (your Cloudflare Pages URL)
   - `WHATSAPP_BUSINESS_NUMBER`: `91XXXXXXXXXX`
   - `UPI_ID`: `zooniq@upi`
   - `COOKIE_SECURE`: `true`

## 3. Frontend — Cloudflare Pages (₹0/month)
1. Create a **Pages** project connected to your repository:
   - **Root Directory:** `frontend`
   - **Build Command:** `npm run build`
   - **Build Output Directory:** `dist`
2. Set Environment Variables:
   - `VITE_API_BASE_URL`: `https://<your-render-service>.onrender.com`
   - `VITE_WHATSAPP_BUSINESS_NUMBER`: `91XXXXXXXXXX`
   - `VITE_UPI_ID`: `zooniq@upi`

## 4. Local Development
- **With Docker Compose (PostgreSQL):**
  ```bash
  cp .env.example .env
  docker compose up -d
  cd backend && ./mvnw spring-boot:run
  ```
- **Without Docker (H2 PostgreSQL-compatibility mode for instant local dev):**
  ```bash
  cd backend && ./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
  ```
- **Frontend:**
  ```bash
  cd frontend && npm install && npm run dev
  ```
