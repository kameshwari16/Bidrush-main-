package com.bidrush.auction;

import java.math.BigDecimal;
import java.time.Instant;

public record Auction(
        Long id,
        Long productId,
        BigDecimal startingPrice,
        Instant endsAt,
        AuctionStatus status,
        int bidCount
) {
}
