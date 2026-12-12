package com.bidrush.auction;

import java.math.BigDecimal;
import java.time.Instant;

public record CreateAuctionRequest(
        Long productId,
        BigDecimal startingPrice,
        Instant endsAt
) {
}
