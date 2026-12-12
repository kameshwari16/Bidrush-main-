package com.bidrush.catalog;

import java.math.BigDecimal;

public record ReplaceProductRequest(
        String name,
        String category,
        BigDecimal price,
        int quantity
) {
}
