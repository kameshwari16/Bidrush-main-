package com.bidrush.auction;

import com.bidrush.catalog.Product;
import com.bidrush.catalog.ProductService;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class AuctionService {
    private final ProductService productService;
    private final Map<Long, Auction> auctions=new ConcurrentHashMap<>() ;
    private final AtomicLong nextId = new AtomicLong(500);
    public AuctionService(ProductService productService) {
        this.productService = productService;
    }
    public Auction createAuction(CreateAuctionRequest request){
        if(request.productId()==null||
                productService.getProductById(request.productId()) == null){
            return null;
        }
        Long id=nextId.getAndIncrement();
        Auction auction=new Auction(
                id,
                request.productId(),
                request.startingPrice(),
                request.endsAt(),
                AuctionStatus.ACTIVE,
                0
        );
        auctions.put(id, auction);
        return auction;
    }
    public Auction getAuctionById(Long id){
        return auctions.get(id);
    }

    public List<Auction> findAll(AuctionStatus status){
        return auctions.values().stream()
                .filter(auction->status==null || auction.status()==status)
                .sorted(Comparator.comparing(Auction::id))
                .toList();
    }
    public enum CancelRequest{
        CANCELLED,
        NOT_FOUND,
        CONFLICT
    }

    public synchronized CancelRequest cancel(Long id){
        Auction auction=auctions.get(id);
        if(auction==null){
            return CancelRequest.NOT_FOUND;
        }
        if(auction.status()!=AuctionStatus.ACTIVE || auction.bidCount()>0){
            return CancelRequest.CONFLICT;
        }
        Auction cancelled= new Auction(
                id,
                auction.productId(),
                auction.startingPrice(),
                auction.endsAt(),
                AuctionStatus.CANCELLED,
                auction.bidCount()
        );
        auctions.put(id, cancelled);
        return CancelRequest.CANCELLED;
    }
}
