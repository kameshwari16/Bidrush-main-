package com.bidrush.catalog;

import java.math.BigDecimal;

public record UpdatePriceRequest(
        BigDecimal price
) {
}
