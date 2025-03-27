package com.techelevator;

import java.util.*;

public class Lecture {

    public static void main(String[] args) {
        System.out.println("####################");
        System.out.println("       LISTS");
        System.out.println("####################");


//		Scanner scanner = new Scanner(System.in);

        List<Integer> numbersList = new ArrayList<>();
        List<String> namesList = new ArrayList<>();

        int[] numbersArray = new int[5];

        // with lists, we add (append)
        numbersList.add(5);
        numbersList.add(10);
        numbersList.add(15);

        // with arrays, we assign at an index
        numbersArray[0] = 5;
        numbersArray[1] = 10;
        numbersArray[2] = 15;


        System.out.println("####################");
        System.out.println("Lists are ordered");
        System.out.println("####################");

        System.out.println("List:");
        for (int currNum : numbersList) {
            System.out.println(currNum);
        }

        System.out.println("Array:");
        for (int currNum : numbersArray) {
            System.out.println(currNum);
        }


        System.out.println("####################");
        System.out.println("Lists allow duplicates");
        System.out.println("####################");

        numbersList.add(5); // can add 5 a second time


        System.out.println("####################");
        System.out.println("Lists allow elements to be inserted in the middle");
        System.out.println("####################");

        // numbersArray -> [25, 5, 10, 15, 0]

        // [ 25, 5, 10, 15, 5 ]
        numbersList.add(0, 25);

        System.out.println("####################");
        System.out.println("How to retrieve from a list");
        System.out.println("####################");

        int thirdElement = numbersList.get(2);


        System.out.println("####################");
        System.out.println("Lists allow elements to be removed by index");
        System.out.println("####################");

        // start with: [5, 10, 15, 5, 0]
        //                         ^
        numbersList.remove(0); // left with: [5, 10, 15, 5]


        System.out.println("####################");
        System.out.println("Find out if something is already in the List");
        System.out.println("####################");

        if (numbersList.contains(25)) {
            System.out.println("numbersList contains 25");
        } else {
            System.out.println("numbersList does NOT contain 25");
        }

        // manual approach
        for (int currNum : numbersList) {
            if (currNum == 25) {
                // true
            }
        }
        // false


        System.out.println("####################");
        System.out.println("Find index of item in List");
        System.out.println("####################");

        // indexOf returns the first index of the matching element
        // lastIndexOf return the last index of the matching element
        // if there is no match, it returns - 1

        int indexOf25 = numbersList.indexOf(25); // -1
        int indexOf5 = numbersList.indexOf(5); // 0
        int lastIndexOf5 = numbersList.lastIndexOf(5); // 3


        System.out.println("####################");
        System.out.println("Lists can be turned into an array");
        System.out.println("####################");

        // populate namesList
        namesList.add("Walt");
        namesList.add("Meredith");
        namesList.add("Amanda");
        namesList.add("Ben");

        // turn it into an array
        String[] namesArray = new String[namesList.size()];
        for (int i = 0; i < namesArray.length; i++) {
            namesArray[i] = namesList.get(i);
        }

        // turn it into an array with utility method
        // two lines
        String[] namesArray2 = new String[namesList.size()];
        namesList.toArray(namesArray2);

        // one line
        String[] namesArray3 = namesList.toArray(new String[0]);

        // What about Array into a List?
        String[] placesArray = { "Pittsburgh", "Columbus", "Cleveland", "Detroit" };
        List<String> placesList = new ArrayList<>();
        for (int i = 0; i < placesArray.length; i++) {
            placesList.add(placesArray[i]);
        }

        // one line of code
        List<String> placesList2 = Arrays.asList(placesArray);


        System.out.println("####################");
        System.out.println("Lists can be sorted");
        System.out.println("####################");

        Collections.sort(placesList); // [ "Cleveland", "Columbus", "Detroit", "Pittsburgh" ]


        System.out.println("####################");
        System.out.println("Lists can be reversed too");
        System.out.println("####################");

        Collections.reverse(placesList); // [ "Pittsburgh", "Detroit", "Columbus", "Cleveland" ]

        System.out.println("####################");
        System.out.println("       FOREACH");
        System.out.println("####################");
        System.out.println();

        for (String currPlace : placesList) {

        }

        for (int currNum : numbersList) {

        }


        System.out.println("####################");
        System.out.println("Primitive Wrapper Classes");
        System.out.println("####################");
        System.out.println();

        /*
            boolean     Boolean
            char        Character

            byte        Byte
            short       Short
            int         Integer
            long        Long

            float       Float
            double      Double
         */

        // [5, 10, 15, null, 6]

        int sum = 0;
        for (Integer currNum : numbersList) {
            if (currNum != null) {
                sum += currNum;
            }
        }


        System.out.println("####################");
        System.out.println("       Stacks");
        System.out.println("####################");
        System.out.println();

        // Are also ordered, but not indexed
        // Are last-in, first-out

        doStuff();

        Stack<String> urls = new Stack<>();

        urls.push("https://google.com");
        urls.push("https://techelevator.com");
        urls.push("https://espn.com");

        /*
        https://google.com

        https://techelevator.com
        https://espn.com
         */

        // look at the top item
        String currentUrl = urls.peek();
        String currentUrlAgain = urls.pop(); // removes the top item off of the stack and returns it

        // process the entire stack
        while (!urls.isEmpty()) {
            currentUrl = urls.pop();
            System.out.println("url: " + currentUrl);
        }

        System.out.println("####################");
        System.out.println("       Queues");
        System.out.println("####################");
        System.out.println();

        // Are also ordered, but not indexed
        // Are first-in, first-out

        Queue<String> whoIsNextForCoffee = new LinkedList<>();

        whoIsNextForCoffee.offer("Walt");
        whoIsNextForCoffee.offer("Ben");
        whoIsNextForCoffee.offer("Andy");
        whoIsNextForCoffee.offer("Tom");

        String whoIsNext = whoIsNextForCoffee.peek(); // return what is in the front of the line
        whoIsNext = whoIsNextForCoffee.poll(); // return what is in the front of the line and remove it

        while (!whoIsNextForCoffee.isEmpty()) {
            whoIsNext = whoIsNextForCoffee.poll();

            System.out.println("Your coffee is ready, " + whoIsNext);
        }

    }


    public static void doStuff() {
        System.out.println("Do stuff!");
    }
}
