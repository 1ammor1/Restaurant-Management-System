package com.example.restaurant.service.impl;
import com.example.restaurant.model.Order;
import org.springframework.data.domain.*;
import com.example.restaurant.dto.ProductDto;
import com.example.restaurant.exception.BusinessException;
import com.example.restaurant.mapper.ProductMapper;
import com.example.restaurant.model.Category;
import com.example.restaurant.model.Product;
import com.example.restaurant.repo.CategoryRepo;
import com.example.restaurant.repo.ProductRepo;
import com.example.restaurant.service.ProductService;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private CategoryRepo categoryRepo;

    @Override
    public Page<ProductDto> findAll(int page, int size) {
        if(page < 1) throw new BusinessException("invalid.page.number");
        Pageable pageable = PageRequest.of(page - 1, size, Sort.by("id").ascending());
        Page<Product> products = productRepo.findAll(pageable);
        if(products.isEmpty()) throw new BusinessException("no.products.found");
        return products.map(productMapper::toDto);
    }

    @Override
    public ProductDto findById(Long id) {
        Product product = productRepo.findById(id).orElse(null);
        if (product == null) { throw new BusinessException("product.not.found"); }
        return productMapper.toDto(product);
    }

    @Override
    public List<ProductDto> findByCategoryId(Long categoryId) {
        Category category = categoryRepo.findById(categoryId)
                .orElseThrow(() -> new BusinessException("category.not.found"));
        List<Product> products = productRepo.findByCategoryId(categoryId);
        if (products.isEmpty()) { throw new BusinessException("products.not.found.for.category"); }
        return productMapper.toDtoList(products);
    }

    @Override
    public ProductDto save(ProductDto dto) {
        Category category = categoryRepo.findById(dto.getCategoryId())
                .orElseThrow(() -> new BusinessException("category.not.found"));

        Product product = productMapper.toEntity(dto);
        product.setCategory(category);

        product = productRepo.save(product);
        return productMapper.toDto(product);
    }

    @Override
    public ProductDto update(ProductDto dto) {
        if (dto.getId() == null) throw new BusinessException("category.required");

        Category category = categoryRepo.findById(dto.getCategoryId())
                .orElseThrow(() -> new BusinessException("category.not.found"));

        Product existing = productRepo.findById(dto.getId())
                .orElseThrow(() -> new BusinessException("product.not.found"));

        Product product = productMapper.toEntity(dto);
        product.setCategory(category);
        product.setId(existing.getId());

        product = productRepo.save(product);
        return productMapper.toDto(product);
    }

    @Override
    public void delete(Long id) {
        Product existing = productRepo.findById(id)
                .orElseThrow(() -> new BusinessException("product.not.found"));
        productRepo.delete(existing);
    }

    @Override
    public List<ProductDto> bulkSave(List<ProductDto> dtos) {
        List<Product> products = productMapper.toEntityList(dtos);

        for (int i = 0; i < products.size(); i++) {
            Product p = products.get(i);
            Long categoryId = dtos.get(i).getCategoryId();
            Category category = categoryRepo.findById(categoryId)
                    .orElseThrow(() -> new BusinessException("category.not.found.for.product", p.getName()));
            p.setCategory(category);
        }

        List<Product> saved = productRepo.saveAll(products);
        return productMapper.toDtoList(saved);
    }

    @Override
    public void bulkDelete(List<Long> ids) {
        List<Product> products = productRepo.findAllById(ids);

        if (products.size() != ids.size()) {
            List<Long> foundIds = products.stream().map(Product::getId).toList();
            List<Long> missingIds = ids.stream().filter(id -> !foundIds.contains(id)).toList();
            throw new BusinessException("product.not.found.bulk", missingIds.toString());
        }

        productRepo.deleteAll(products);
    }

    @Override
    public List<ProductDto> searchByNameOrDesc(String keyword) {
        List<Product> products = productRepo.findByNameStartingWith(keyword);
        if (products.isEmpty()) {
            throw new BusinessException("product.not.found");
        }
        return productMapper.toDtoList(products);
    }

}
