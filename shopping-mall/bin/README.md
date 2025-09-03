# 쇼핑몰 애플리케이션

Spring Boot 기반의 쇼핑몰 웹 애플리케이션입니다.

## 주요 기능

### 사용자 기능
- 회원가입
- 로그인/로그아웃
- 회원정보 관리
- 상품 조회
- 상품 구매
- 구매 목록 조회

### 관리자 기능
- 사용자 관리
- 상품 관리 (등록, 수정, 삭제)
- 주문 관리 (상태 변경, 조회)

## 기술 스택

- **Backend**: Spring Boot 2.7.14
- **Database**: H2 Database (In-Memory)
- **Security**: Spring Security
- **ORM**: Spring Data JPA
- **Build Tool**: Maven
- **Java Version**: 11

## 프로젝트 구조

```
src/main/java/com/shop/
├── ShoppingMallApplication.java    # 메인 애플리케이션 클래스
├── config/                         # 설정 클래스들
│   ├── SecurityConfig.java        # Spring Security 설정
│   └── DataInitializer.java      # 초기 데이터 생성
├── controller/                     # REST API 컨트롤러
│   ├── UserController.java        # 사용자 관련 API
│   ├── ProductController.java     # 상품 관련 API
│   └── OrderController.java       # 주문 관련 API
├── service/                        # 비즈니스 로직 서비스
│   ├── UserService.java           # 사용자 서비스
│   ├── ProductService.java        # 상품 서비스
│   └── OrderService.java          # 주문 서비스
├── repository/                     # 데이터 접근 계층
│   ├── UserRepository.java        # 사용자 데이터 접근
│   ├── ProductRepository.java     # 상품 데이터 접근
│   └── OrderRepository.java       # 주문 데이터 접근
├── entity/                         # JPA 엔티티
│   ├── User.java                  # 사용자 엔티티
│   ├── Product.java               # 상품 엔티티
│   ├── Order.java                 # 주문 엔티티
│   └── OrderItem.java             # 주문 상세 엔티티
└── dto/                           # 데이터 전송 객체
    ├── UserDto.java               # 사용자 DTO
    ├── ProductDto.java            # 상품 DTO
    ├── OrderDto.java              # 주문 DTO
    └── OrderItemDto.java          # 주문 상세 DTO
```

## 실행 방법

### 1. 프로젝트 클론
```bash
git clone <repository-url>
cd shop
```

### 2. Maven으로 빌드
```bash
mvn clean install
```

### 3. 애플리케이션 실행
```bash
mvn spring-boot:run
```

### 4. 접속
- 애플리케이션: http://localhost:8080
- H2 데이터베이스 콘솔: http://localhost:8080/h2-console

## 기본 계정 정보

### 관리자 계정
- **사용자명**: admin
- **비밀번호**: admin123
- **권한**: ADMIN

### 일반 사용자 계정
- **사용자명**: user
- **비밀번호**: user123
- **권한**: USER

## API 엔드포인트

### 사용자 관련 API
- `POST /api/users/register` - 회원가입
- `GET /api/users/{id}` - 사용자 정보 조회
- `PUT /api/users/{id}` - 사용자 정보 수정
- `DELETE /api/users/{id}` - 사용자 삭제 (관리자만)

### 상품 관련 API
- `GET /api/products` - 전체 상품 조회
- `GET /api/products/{id}` - 상품 상세 조회
- `GET /api/products/category/{category}` - 카테고리별 상품 조회
- `GET /api/products/search?keyword={keyword}` - 상품 검색
- `POST /api/products` - 상품 등록 (관리자만)
- `PUT /api/products/{id}` - 상품 수정 (관리자만)
- `DELETE /api/products/{id}` - 상품 삭제 (관리자만)

### 주문 관련 API
- `POST /api/orders` - 주문 생성
- `GET /api/orders/{id}` - 주문 상세 조회
- `GET /api/orders/user/{userId}` - 사용자별 주문 목록
- `GET /api/orders` - 전체 주문 목록 (관리자만)
- `PUT /api/orders/{id}/status` - 주문 상태 변경 (관리자만)
- `POST /api/orders/{id}/cancel` - 주문 취소

## 데이터베이스 스키마

### users 테이블
- id (PK)
- username (unique)
- password
- email (unique)
- name
- phone_number
- address
- role
- created_at
- updated_at

### products 테이블
- id (PK)
- name
- description
- price
- stock
- image_url
- category
- created_at
- updated_at

### orders 테이블
- id (PK)
- user_id (FK)
- status
- total_amount
- shipping_address
- order_date
- updated_at

### order_items 테이블
- id (PK)
- order_id (FK)
- product_id (FK)
- quantity
- unit_price
- total_price

## 보안 설정

- Spring Security를 사용한 인증 및 권한 관리
- BCrypt를 사용한 비밀번호 암호화
- 역할 기반 접근 제어 (RBAC)
- JPA를 사용한 데이터베이스 보안

## 개발 환경 설정

### 필수 요구사항
- Java 11 이상
- Maven 3.6 이상

### IDE 설정
- IntelliJ IDEA 또는 Eclipse 권장
- Lombok 플러그인 설치 필요

## 테스트

```bash
mvn test
```

## 배포

```bash
mvn clean package
java -jar target/shopping-mall-1.0.0.jar
```

## 라이선스

이 프로젝트는 MIT 라이선스 하에 배포됩니다.
