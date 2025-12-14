package com.example.acodesin.lab7;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

@Service
@AllArgsConstructor
public class ProductService {

    private static final List<Product> products = new ArrayList<>();
    private static long productCount = 0;

    static {
        products.add(new Product(++productCount, "paper", 20.00));
        products.add(new Product(++productCount, "pencil", 11.50));
        products.add(new Product(++productCount, "eraser", 25.99));
    }

    public List<Product> getProducts() {
        return products;
    }

    public Product getProductById(long id) {
        Predicate<Product> predicate = product -> product.getId() == id;
        return products.stream()
                .filter(predicate)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Resource not found"));
    }

    public Product addProduct(String name, double price) {
        Product product = new Product(++productCount, name, price);
        products.add(product);
        return product;
    }

    public void deleteProductById(long id) {
        products.removeIf(product -> product.getId() == id);
    }

    public void updateProductById(long id, String name, double price) {
        products.stream()
                .filter(product -> product.getId() == id)
                .findFirst()
                .ifPresent(product -> {
                    if (!name.isEmpty()) product.setName(name);
                    product.setPrice(price);
                });
    }
}
