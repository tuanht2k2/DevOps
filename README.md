# FCO Market Backend

Spring Boot backend cho FCO Market - một marketplace cho game FIFA Online.

## Công nghệ sử dụng

- **Spring Boot 3.2.0**
- **Spring Security** với JWT authentication
- **Spring Data JPA** với H2 database
- **Maven** cho dependency management
- **Java 17**

## Cấu trúc API

### Authentication Endpoints
- `POST /api/auth/login` - Đăng nhập
- `POST /api/auth/register` - Đăng ký
- `POST /api/auth/logout` - Đăng xuất
- `GET /api/auth/profile` - Lấy thông tin profile
- `POST /api/auth/refresh` - Refresh token

### User Endpoints
- `GET /api/users` - Lấy danh sách users
- `GET /api/users/{id}` - Lấy thông tin user theo ID
- `PUT /api/users/{id}` - Cập nhật user
- `DELETE /api/users/{id}` - Xóa user

## Cách chạy

1. **Cài đặt dependencies:**
   ```bash
   mvn clean install
   ```

2. **Chạy ứng dụng:**
   ```bash
   mvn spring-boot:run
   ```

3. **Truy cập:**
   - API: http://localhost:8080/api
   - H2 Console: http://localhost:8080/api/h2-console

## Database

Sử dụng H2 in-memory database cho development. Dữ liệu sẽ reset mỗi khi restart ứng dụng.

**H2 Console:**
- URL: `jdbc:h2:mem:fcomarket`
- Username: `sa`
- Password: (để trống)

## JWT Configuration

- Secret key được cấu hình trong `application.yml`
- Access token: 24 giờ
- Refresh token: 7 ngày

## CORS

Đã cấu hình CORS cho frontend Next.js:
- http://localhost:3000
- http://localhost:3001

## Test API

Có thể test API bằng Postman hoặc curl:

```bash
# Đăng ký
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"email":"test@example.com","password":"123456","name":"Test User"}'

# Đăng nhập
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"email":"test@example.com","password":"123456"}'
```