package com.techelevator.auction;

import com.techelevator.MyInterface;

public class ReserveAuction extends Auction implements MyInterface, AutoCloseable {
    private final int reservePrice;

    public ReserveAuction(String itemForSale, int reservePrice) {
        super(itemForSale);
        this.reservePrice = reservePrice;
    }


    @Override
    public boolean placeBid(Bid offeredBid) {
        if (offeredBid.getBidAmount() >= reservePrice) {
            return super.placeBid(offeredBid);
        }

        return false;
    }

    public int getReservePrice() {
        return reservePrice;
    }

    @Override
    public String returnMyName() {
        return "Walt";
    }

    @Override
    public int sumTwoNumbers(int a, int b) {
        return a + b;
    }

    @Override
    public void close() throws Exception {

    }
}
