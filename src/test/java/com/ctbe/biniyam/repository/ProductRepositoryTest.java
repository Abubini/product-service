package com.ctbe.biniyam.repository;

import com.ctbe.biniyam.model.Category;
import com.ctbe.biniyam.model.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("dev") // uses H2 from application-dev.properties
class ProductRepositoryTest {
    @Autowired
    TestEntityManager em;
    @Autowired
    ProductRepository productRepo;
    private Category electronics;
    private String laptopSlug;
    private String keyboardSlug;

    @BeforeEach
    void setUp() {
        String suffix = String.valueOf(System.nanoTime());
        electronics = em.persist(Category.builder().name("Electronics-" + suffix).build());
        laptopSlug = "laptop-" + suffix;
        keyboardSlug = "keyboard-" + suffix;
        em.persist(Product.builder().name("Laptop").price(new BigDecimal("999.00"))
                .stock(10).slug(laptopSlug).category(electronics).build());
        em.persist(Product.builder().name("Keyboard").price(new BigDecimal("49.99"))
                .stock(25).slug(keyboardSlug).category(electronics).build());
        em.flush();
    }

    @Test
    void findAllWithCategory_returnsPageWithCategoryEagerlyLoaded() {
        Page<Product> page = productRepo.findAllWithCategory(Pageable.ofSize(10));
        assertThat(page.getTotalElements()).isGreaterThanOrEqualTo(2);
        page.getContent().forEach(p ->
                assertThat(p.getCategory()).isNotNull());
    }

    @Test
    void searchByKeyword_matchesNameCaseInsensitive() {
        List<Product> results = productRepo.searchByKeyword("lap");
        assertThat(results).hasSizeGreaterThanOrEqualTo(1)
                .extracting(Product::getName).contains("Laptop");
    }

    @Test
    void delete_softDeletesProduct_doesNotAppearInSubsequentQueries() {
        Product laptop = productRepo.findBySlug(laptopSlug).orElseThrow();
        productRepo.delete(laptop);
        em.flush(); em.clear();
        assertThat(productRepo.findBySlug(laptopSlug)).isEmpty();
    } }