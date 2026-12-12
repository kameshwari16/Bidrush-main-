package com.bidrush.auction;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RequestMapping("/api/auctions")
@RestController
public class AuctionController {
    private final AuctionService auctionService;
    public AuctionController(AuctionService auctionService){
        this.auctionService = auctionService;
    }
    @PostMapping
    public ResponseEntity<Auction> createAuction(@RequestBody CreateAuctionRequest createAuctionRequest){
        Auction auction=auctionService.createAuction(createAuctionRequest);
        if(auction==null){
            return ResponseEntity.notFound().build();
        }
        URI location = URI.create(
                "/api/auctions/" + auction.id()
        );
        return ResponseEntity.created(location).body(auction);
    }
    @GetMapping
    public List<Auction> getAllAuctions(@RequestParam(required = false) AuctionStatus status){
        List<Auction> auctions=auctionService.findAll(status);
        return auctions;
    }
    @GetMapping("/{id}")
    public ResponseEntity<Auction> getAuctionById(@PathVariable Long id){
        Auction auction=auctionService.getAuctionById(id);
        if(auction==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(auction);
    }
    @PostMapping("/{id}/cancel")
    public ResponseEntity<Void> cancelAuction(@PathVariable Long id){
        AuctionService.CancelRequest request=auctionService.cancel(id);
        if(request== AuctionService.CancelRequest.NOT_FOUND){
            return ResponseEntity.notFound().build();
        }
        if(request== AuctionService.CancelRequest.CONFLICT){
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }
        return ResponseEntity.noContent().build();
    }
}
