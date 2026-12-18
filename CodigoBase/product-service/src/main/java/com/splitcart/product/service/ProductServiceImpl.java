
package com.splitcart.product.service;

import com.splitcart.product.api.model.Availability;
import com.splitcart.product.api.model.Product;
import com.splitcart.product.exception.ProductNotFoundException;
import com.splitcart.product.repo.ProductRepository;
import java.math.BigDecimal;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/*
    implementar los metodos list, getById y availability usando el repositorio ProductRepository
 */
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public Mono<Product> getById(String id) {
        return productRepository.findById(id)
                .map(this::toApiProduct)
                .switchIfEmpty(Mono.error(new ProductNotFoundException(id)));
    }

    private Product toApiProduct(com.splitcart.product.model.Product entity) {
        return new Product()
                .id(entity.getId())
                .name(entity.getName())
                .category(entity.getCategory())
                .price(entity.getPrice() == null ? null : BigDecimal.valueOf(entity.getPrice()));
    }

    @Override
    public Flux<Product> list(String category, BigDecimal maxPrice, int page, int size) {
        return Flux.empty();
    }

    @Override
    public Flux<Availability> availability(List<String> skus) {
        return Flux.empty();
    }
}
