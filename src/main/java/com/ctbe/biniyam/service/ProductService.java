package com.ctbe.biniyam.service;

import com.ctbe.biniyam.exception.ResourceNotFoundException;
import com.ctbe.biniyam.dto.request.CreateProductRequest;
import com.ctbe.biniyam.dto.response.ProductDTO;
import com.ctbe.biniyam.mapper.ProductMapper;
import com.ctbe.biniyam.model.Category;
import com.ctbe.biniyam.model.Product;
import com.ctbe.biniyam.repository.CategoryRepository;
import com.ctbe.biniyam.repository.ProductRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository productRepo;
    private final CategoryRepository categoryRepo;
    private final ProductMapper mapper;

    // ---------- CREATE ----------
    @Transactional
    public ProductDTO create(CreateProductRequest req) {

        Category cat = categoryRepo.findById(req.categoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Category not found: " + req.categoryId()
                ));

        Product p = Product.builder()
                .name(req.name())
                .description(req.description())
                .price(req.price())
                .stock(req.stock())
                .slug(slugify(req.name()))
                .category(cat)
                .build();

        Product saved = productRepo.save(p);

        log.info("Created product id={} name={}", saved.getId(), saved.getName());

        return mapper.toDTO(saved);
    }

    // ---------- READ ALL (PAGINATED) ----------
    @Transactional(readOnly = true)
    public Page<ProductDTO> findAll(Pageable pageable) {
        return productRepo.findAllWithCategory(pageable)
                .map(mapper::toDTO);
    }

    // ---------- READ BY ID ----------
    @Transactional(readOnly = true)
    public ProductDTO findById(Long id) {
        return productRepo.findById(id)
                .map(mapper::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found: " + id
                ));
    }

    // ---------- SEARCH ----------
    @Transactional(readOnly = true)
    public List<ProductDTO> search(String keyword, BigDecimal maxPrice) {

        List<Product> results = (keyword != null && !keyword.isBlank())
                ? productRepo.searchByKeyword(keyword)
                : productRepo.findAll();

        return results.stream()
                .filter(p -> maxPrice == null
                        || p.getPrice().compareTo(maxPrice) <= 0)
                .map(mapper::toDTO)
                .toList();
    }

    // ---------- DELETE (SOFT DELETE via @SQLDelete) ----------
    @Transactional
    public void delete(Long id) {

        Product p = productRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found: " + id
                ));

        productRepo.delete(p);

        log.info("Soft-deleted product id={} name={}", p.getId(), p.getName());
    }

    // ---------- SLUG ----------
    private String slugify(String name) {
        return name.toLowerCase()
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("(^-|-$)", "");
    }

    public ProductDTO findBySlug(String slug) {
        return null;
    }
}