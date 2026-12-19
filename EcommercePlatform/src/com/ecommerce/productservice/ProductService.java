
package com.ecommerce.productservice;

import java.util.List;
import java.util.ArrayList;

import com.ecommerce.model.Product;
import com.ecommerce.productrepository.ProductRepository;
import com.ecommerce.exception.DuplicateProductException;
import com.ecommerce.exception.ProductNotFoundException;
import com.ecommerce.exception.InvalidInputException;

public class ProductService {

    private ProductRepository productRepository;

    // Constructor injection
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // 1. Add Product
    public void addProduct(Product product) {

        if (product == null) {
            throw new InvalidInputException("Product cannot be null");
        }

        if (product.getProductId() <= 0) {
            throw new InvalidInputException("Invalid product ID");
        }

        if (productRepository.existsById(product.getProductId())) {
            throw new DuplicateProductException(
                    "Product already exists with ID: "
                    + product.getProductId());
        }

        if (product.getProductName() == null ||
                product.getProductName().trim().isEmpty()) {
            throw new InvalidInputException("Product name cannot be empty");
        }

        if (product.getPrice() <= 0) {
            throw new InvalidInputException("Price must be greater than zero");
        }

        if (product.getQuantity() < 0) {
            throw new InvalidInputException("Quantity cannot be negative");
        }

        productRepository.addProduct(product);

        System.out.println("Product added successfully!");
    }

    // 2. View All Products
    public void viewAllProducts() {

        List<Product> products = productRepository.getAllProducts();

        if (products.isEmpty()) {
            System.out.println("No products available.");
            return;
        }

        for (Product product : products) {
            System.out.println(product);
        }
    }

    // 3. Search Product By ID
    public Product searchProductById(int productId) {

        Product product =
                productRepository.findProductById(productId);

        if (product == null) {
            throw new ProductNotFoundException(
                    "Product not found with ID: " + productId);
        }

        return product;
    }

    // 4. Search Product By Name
    public List<Product> searchProductByName(String name) {

        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Product name cannot be empty");
        }

        List<Product> result = new ArrayList<>();

        for (Product product : productRepository.getAllProducts()) {

            if (product.getProductName().equalsIgnoreCase(name)) {
                result.add(product);
            }
        }

        return result;
    }

    // 5. Search Product By Category
    public List<Product> searchProductByCategory(String category) {

        if (category == null || category.trim().isEmpty()) {
            throw new InvalidInputException("Category cannot be empty");
        }

        List<Product> result = new ArrayList<>();

        for (Product product : productRepository.getAllProducts()) {

            if (product.getCategory().equalsIgnoreCase(category)) {
                result.add(product);
            }
        }

        return result;
    }

    // 6. Search Product By Brand
    public List<Product> searchProductByBrand(String brand) {

        if (brand == null || brand.trim().isEmpty()) {
            throw new InvalidInputException("Brand cannot be empty");
        }

        List<Product> result = new ArrayList<>();

        for (Product product : productRepository.getAllProducts()) {

            if (product.getBrand().equalsIgnoreCase(brand)) {
                result.add(product);
            }
        }

        return result;
    }

    // 7. Update Product Price
    public void updateProductPrice(int productId, double newPrice) {

        if (newPrice <= 0) {
            throw new InvalidInputException(
                    "Price must be greater than zero");
        }

        Product product =
                productRepository.findProductById(productId);

        if (product == null) {
            throw new ProductNotFoundException(
                    "Product not found with ID: " + productId);
        }

        product.setPrice(newPrice);

        System.out.println("Product price updated successfully!");
    }

    // 8. Update Product Quantity
    public void updateProductQuantity(int productId, int newQuantity) {

        if (newQuantity < 0) {
            throw new InvalidInputException(
                    "Quantity cannot be negative");
        }

        Product product =
                productRepository.findProductById(productId);

        if (product == null) {
            throw new ProductNotFoundException(
                    "Product not found with ID: " + productId);
        }

        product.setQuantity(newQuantity);

        System.out.println("Product quantity updated successfully!");
    }

    // 9. Delete Product
    public void deleteProduct(int productId) {

        boolean deleted =
                productRepository.deleteProduct(productId);

        if (!deleted) {
            throw new ProductNotFoundException(
                    "Product not found with ID: " + productId);
        }

        System.out.println("Product deleted successfully!");
    }
}
