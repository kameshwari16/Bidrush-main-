package com.bidrush.catalog;

//import com.bidrush.auction.AuctionService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {
//    private final ProductRepository productRepository;
//    public ProductService(ProductRepository productRepository) {
//        this.productRepository = productRepository;
//    }
    private final Map<Long, Product> products=new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(100);
    public Product createProduct(CreateProductRequest request){
        Long id = nextId.getAndIncrement();
        Product product=new Product(
                id,
                request.name(),
                request.category(),
                request.price(),
                request.quantity()
        );
        products.put(id,product);
        return product;
    }
    public Product getProductById(Long id){
        return products.get(id);
    }
    public List<Product> getAllProducts(String category){
        return products.values().stream()
                .filter(product->
                        category==null||
                                product.category().equalsIgnoreCase(category)
                        )
                .sorted(Comparator.comparing(Product::id))
                .toList();
    }
    public Product replaceProduct(Long id,ReplaceProductRequest request){

        return products.computeIfPresent(id,(key,oldProduct)->
            new Product(
                    key,
                    request.name(),
                    request.category(),
                    request.price(),
                    request.quantity()
            )
        );
    }
    public Product updatePrice(Long id, BigDecimal price){
        return products.computeIfPresent(id,(key,oldProduct)->
                new Product(
                        key,
                        oldProduct.name(),
                        oldProduct.category(),
                        price,
                        oldProduct.quantity()
                )
        );
    }
    public boolean deleteProduct(Long id){
        return products.remove(id) != null;
    }
}
