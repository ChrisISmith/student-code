package com.techelevator.draw;

public class App {

    public static void main(String[] args) {

        Card myCard = new Card("Ace", "Spades");
        System.out.println(myCard.getSuit());;

        Card kingOfHearts = new Card("King", "Hearts", true);

        System.out.println(kingOfHearts.display());
        kingOfHearts.flip();
        System.out.println(kingOfHearts.display());

        Deck deck = new Deck();
        deck.shuffle();
        Card firstCard = deck.dealOne();
        System.out.println(firstCard.display());


        WoodenPencil myPencil = new WoodenPencil();
        WoodenPencil mySecondPencil = new WoodenPencil();

//        if (myPencil.write()) {
//            System.out.println("Writing...");
//        } else {
//            System.out.println("Writing failed. Pencil needs sharpening!");
//        }
//        if (myPencil.write()) {
//            System.out.println("Writing...");
//        } else {
//            System.out.println("Writing failed. Pencil needs sharpening!");
//        }
//        if (myPencil.write()) {
//            System.out.println("Writing...");
//        } else {
//            System.out.println("Writing failed. Pencil needs sharpening!");
//        }
//
//        if (myPencil.sharpen()) {
//            System.out.println("Sharpening...");
//        } else {
//            System.out.println("Could not sharpen! Throw it out!");
//        }
//

        while (true) {
            while (myPencil.write()) {
                System.out.println("Writing...");
            }
            System.out.println("Writing failed. Pencil needs sharpening!");

            if (myPencil.sharpen()) {
                System.out.println("Sharpening...");
            } else {
                System.out.println("Could not sharpen! Throw it out!");
                break;
            }
        }
    }


}
