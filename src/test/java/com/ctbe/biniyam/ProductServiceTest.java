package com.ctbe.biniyam;

import com.ctbe.biniyam.exception.ResourceNotFoundException;
import com.ctbe.biniyam.mapper.ProductMapper;
import com.ctbe.biniyam.model.Category;
import com.ctbe.biniyam.model.Product;
import com.ctbe.biniyam.repository.CategoryRepository;
import com.ctbe.biniyam.repository.ProductRepository;
import com.ctbe.biniyam.service.ProductService;
import com.ctbe.biniyam.dto.response.ProductDTO;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository productRepo;

    @Mock
    private CategoryRepository categoryRepo;

    @Mock
    private ProductMapper mapper;

    @InjectMocks
    private ProductService productService;

    @Test
    void findById_returnsProductDTO_whenProductExists() {

        // Arrange
        Category category = Category.builder()
                .id(1L)
                .name("Electronics")
                .description("desc")
                .build();

        Product laptop = Product.builder()
                .id(1L)
                .name("Laptop")
                .description("Gaming laptop")
                .price(BigDecimal.valueOf(1200.0))
                .stock(10)
                .slug("laptop")
                .category(category)
                .build();

        ProductDTO expectedDTO = new ProductDTO(
                1L,
                "Laptop",
                "Gaming laptop",
                BigDecimal.valueOf(1200.0),
                10,
                "laptop",
                "Electronics",
                1L,
                LocalDateTime.now()
        );

        when(productRepo.findById(1L)).thenReturn(Optional.of(laptop));
        when(mapper.toDTO(laptop)).thenReturn(expectedDTO);

        // Act
        ProductDTO result = productService.findById(1L);

        // Assert
        assertThat(result).isNotNull();
        assertThat(result.name()).isEqualTo("Laptop");
        assertThat(result.price()).isEqualByComparingTo("1200.0");
        assertThat(result.categoryName()).isEqualTo("Electronics");
    }

    @Test
    void findById_throwsException_whenProductNotFound() {

        when(productRepo.findById(99L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> productService.findById(99L));
    }
}