package com.techelevator.auctions.controller;

import com.techelevator.auctions.dao.AuctionDao;
import com.techelevator.auctions.dao.MemoryAuctionDao;
import com.techelevator.auctions.model.Auction;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RequestMapping("/auctions")
@RestController

public class AuctionController {

    private AuctionDao auctionDao;

    public AuctionController() {
        this.auctionDao = new MemoryAuctionDao();
    }


    @GetMapping()
    public List<Auction> getAuctions(@RequestParam(required = false, name = "title_like") String searchTerm,
                                     @RequestParam(defaultValue = "0", value = "currentBid_lte") double maxBid) {
        if (searchTerm != null && maxBid > 0) {
            return auctionDao.getAuctionsByTitleAndMaxBid(searchTerm, maxBid);
        }
        if (searchTerm != null && maxBid == 0) {
            return auctionDao.getAuctionsByTitle(searchTerm);
        }
        if (searchTerm == null && maxBid > 0) {
            return auctionDao.getAuctionsByMaxBid(maxBid);
        }
        return auctionDao.getAuctions();
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public Auction createAuction(@RequestBody Auction auction) {
        return auctionDao.createAuction(auction);
    }

    @GetMapping("/{id}")
    public Auction getAuctionById(@PathVariable int id) {
        return auctionDao.getAuctionById(id);
    }

//    @GetMapping()
//    public List<Auction> getAuctionsByTitle(@RequestParam(required = false) String searchTerm) {
//        return auctionDao.getAuctionsByTitle(searchTerm);
//    }
//
//    @GetMapping()
//    public List<Auction> getAuctionsByMaxBid(@RequestParam(required = false) double maxBid) {
//        return auctionDao.getAuctionsByMaxBid(maxBid);
//    }
//
//    @GetMapping()
//
//        return auctionDao.getAuctionsByTitleAndMaxBid(searchTerm, maxBid);
//    }
}
