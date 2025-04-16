package com.techelevator;

import com.techelevator.auction.Auction;
import com.techelevator.auction.Bid;
import com.techelevator.auction.ReserveAuction;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

public class Application {

    public static void main(String[] args) {

        // Create a new general auction
        System.out.println("Starting a general auction");
        System.out.println("-----------------");

        Auction generalAuction = new Auction("Tech Elevator t-shirt");

        generalAuction.placeBid(new Bid("Josh", 1));
        generalAuction.placeBid(new Bid("Fonz", 23));
        generalAuction.placeBid(new Bid("Rick Astley", 13));
        //....
        //....
        // This might go on until the auction runs out of time or hits a max # of bids

        System.out.println("The winner is: " + generalAuction.getHighBid().getBidder() + " for " + generalAuction.getHighBid().getBidAmount() + " monies");


        // Reserve Auction
        ReserveAuction reserveAuction = new ReserveAuction("Tech Elevator t-shirt", 10);

        reserveAuction.placeBid(new Bid("Josh", 1));
        reserveAuction.placeBid(new Bid("Fonz", 23));
        reserveAuction.placeBid(new Bid("Rick Astley", 13));


        List<Auction> allAuctions = new ArrayList<>();
        allAuctions.add(generalAuction);
        allAuctions.add(reserveAuction);


        List<Integer> numbers = new LinkedList<>();

        List<Integer> numbersAgain = new LinkedList<>();

        printNumbers(numbers);
    }


    public static void printNumbers(Collection<Integer> numbersToPrint) {
        for (int number : numbersToPrint) {
            System.out.println(number);
        }
    }

    public static void printHighBids(List<Auction> auctions) {
        for (Auction auction : auctions) {
            System.out.println("The winner is: " + auction.getHighBid().getBidder() + " for " + auction.getHighBid().getBidAmount() + " monies");
        }
    }


}
