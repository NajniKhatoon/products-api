package uk.ac.westminster.products_api;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/products")
    @Operation(summary = "Get all the products",
            description = "Returns every product in the catalogue.")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // GET /products/summaries
    @GetMapping("/products/summaries")
    @Operation(summary = "Get product summary")
    public List<String> getSummaries() {
        return productService.getAllSummaries();
    }

    // GET /products/{id}
    @GetMapping("/products/{id}")
    @Operation(
            summary = "Get products by Id",
            description = "Returns one product by its ID. Responds with 404 Not Found if no product exists with the given ID."
    )
    public Product getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    // POST /products
    @PostMapping("/products")
    @Operation(
            summary = "Create a new product",
            description = "Creates a new product and returns the created product. Responds with 201 Created on success and 400 Bad Request if the provided data is invalid."
    )
    public Product addProduct(@RequestBody DigitalProduct product) {
        return productService.addProduct(product);
    }

    // DELETE /products/{id}
    @DeleteMapping("/products/{id}")
    @Operation(
            summary = "Delete a product by Id",
            description = "Deletes a product using its ID. Responds with 204 No Content on success and 404 Not Found if no product exists with the given ID."
    )
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

    // GET /products/search?name=Lap
    @GetMapping("/products/search")
    @Operation(summary = "Search a product by its name")
    public List<Product> search(@RequestParam String name) {
        return productService.findByName(name);
    }
}
//passed