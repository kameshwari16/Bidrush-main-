package com.bidrush.catalog;

import java.math.BigDecimal;

public record CreateProductRequest(
        String name,
        String category,
        BigDecimal price,
        int quantity
) {
}
