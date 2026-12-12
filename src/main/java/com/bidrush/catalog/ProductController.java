package com.bidrush.catalog;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private ProductService productService;
    public ProductController(ProductService productService) {
        this.productService = productService;
    }
    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody CreateProductRequest productRequest){
        Product product=productService.createProduct(productRequest);
        URI location=URI.create("/api/products"+product.id());
        return ResponseEntity.created(location).body(product);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id){
        Product product=productService.getProductById(id);
        if(product==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(product);
    }
    @GetMapping
    public List<Product> getAllProducts(
            @RequestParam(required = false) String category
    ){
        return productService.getAllProducts(category);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Product> replaceProduct(@PathVariable Long id,@RequestBody ReplaceProductRequest replaceProductRequest){
        Product product=productService.replaceProduct(id, replaceProductRequest);
        if(product==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(product);
    }
    @PatchMapping("/{id}")
    public ResponseEntity<Product> updatePrice(@PathVariable Long id,@RequestBody UpdatePriceRequest updatePriceRequest){
        BigDecimal price=updatePriceRequest.price();
        if(price==null){
            return ResponseEntity.badRequest().build();
        }
        Product product=productService.updatePrice(id, price);
        if(product==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(product);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id){
        boolean delete=productService.deleteProduct(id);
        if(!delete){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }
}
