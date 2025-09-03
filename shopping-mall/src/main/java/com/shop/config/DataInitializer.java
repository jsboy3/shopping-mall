package com.shop.config;

import com.shop.entity.Product;
import com.shop.entity.User;
import com.shop.repository.ProductRepository;
import com.shop.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final PasswordEncoder passwordEncoder;
    
    @Override
    public void run(String... args) throws Exception {
        // 관리자 계정 생성
        if (!userRepository.existsByUsername("admin")) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@shop.com");
            admin.setName("관리자");
            admin.setRole(User.UserRole.ADMIN);
            userRepository.save(admin);
        }
        
        // 테스트 사용자 계정 생성
        if (!userRepository.existsByUsername("user")) {
            User user = new User();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("user123"));
            user.setEmail("user@shop.com");
            user.setName("일반사용자");
            user.setRole(User.UserRole.USER);
            userRepository.save(user);
        }
        
        // 샘플 상품 데이터 생성
        if (productRepository.count() == 0) {
            createSampleProducts();
        }
    }
    
    private void createSampleProducts() {
        // 전자제품
        Product product1 = new Product();
        product1.setName("스마트폰");
        product1.setDescription("최신 스마트폰입니다");
        product1.setPrice(800000);
        product1.setStock(50);
        product1.setCategory(Product.ProductCategory.ELECTRONICS);
        productRepository.save(product1);
        
        Product product2 = new Product();
        product2.setName("노트북");
        product2.setDescription("고성능 노트북입니다");
        product2.setPrice(1500000);
        product2.setStock(30);
        product2.setCategory(Product.ProductCategory.ELECTRONICS);
        productRepository.save(product2);
        
        // 의류
        Product product3 = new Product();
        product3.setName("티셔츠");
        product3.setDescription("편안한 면 티셔츠입니다");
        product3.setPrice(25000);
        product3.setStock(100);
        product3.setCategory(Product.ProductCategory.CLOTHING);
        productRepository.save(product3);
        
        Product product4 = new Product();
        product4.setName("청바지");
        product4.setDescription("스타일리시한 청바지입니다");
        product4.setPrice(45000);
        product4.setStock(80);
        product4.setCategory(Product.ProductCategory.CLOTHING);
        productRepository.save(product4);
        
        // 도서
        Product product5 = new Product();
        product5.setName("프로그래밍 책");
        product5.setDescription("Java 프로그래밍 입문서입니다");
        product5.setPrice(35000);
        product5.setStock(60);
        product5.setCategory(Product.ProductCategory.BOOKS);
        productRepository.save(product5);
    }
}
