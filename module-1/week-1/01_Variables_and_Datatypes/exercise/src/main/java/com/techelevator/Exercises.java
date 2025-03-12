package com.techelevator;

public class Exercises {

    /*
     * For the purposes of this exercise, the following naming rules are tested:
     *
     * Variable names:
     *  - must start with a lowercase character a-z.
     *  - underscore ('_') characters are not allowed.
     *  - dollar sign ('$') characters are not allowed.
     *  - must be at least two characters in length.
     *  - You are encouraged to create descriptive names and are required to camel case them as appropriate.
     *
     * Constant names:
     *  - must start with an uppercase character A-Z.
     *  - dollar sign ('$') characters are not allowed.
     *  - must be at least two characters in length.
     *  - You are encouraged to create descriptive names and are required to upper case them as appropriate.
     *
     * Due to practical limitations, camel case and pascal case are not tested other than checking the first
     * character of the name is lower case for variables and upper case for constants. Your instructor will
     * manually review your solution checking for the correct casing.
     */

	public static void main(String[] args) {

        /* Exercise 1
        1. 4 birds are sitting on a branch. 1 flies away. How many birds are left on
        the branch?
        */
		// ### EXAMPLE:
		int birdsOnABranch = 4;
		int birdsThatFlyAway = 1;
		int birdsRemaining = birdsOnABranch - birdsThatFlyAway;

        /* Exercise 2
        2. There are 6 birds and 3 nests. How many more birds are there than
        nests?
        */
		// ### EXAMPLE:
		int numberOfBirds = 6;
		int numberOfNests = 3;
		int numberOfExtraBirds = numberOfBirds - numberOfNests;

        /* Exercise 3
        3. 3 raccoons are playing in the woods. 2 go home to eat dinner. How
        many raccoons are left in the woods?
        */
        int raccoonsInTheWoods = 3;
        int raccoonsWentHome = 2;
        int raccoonsRemaining = raccoonsInTheWoods - raccoonsWentHome; //expected result 1


        /* Exercise 4
        4. There are 5 flowers and 3 bees. How many less bees than flowers?
        */
        int numberOfFlowers = 5;
        int numberOfBees = 3;
        int lessBees = numberOfFlowers - numberOfBees; // expected result 2


        /* Exercise 5
        5. 1 lonely pigeon was eating breadcrumbs. Another pigeon came to eat
        breadcrumbs, too. How many pigeons are eating breadcrumbs now?
        */
        int startingPigeons = 1;
        int newPigeons = 1;
        int totalPigeons = startingPigeons + newPigeons; // expected result 2


        /* Exercise 6
        6. 3 owls were sitting on the fence. 2 more owls joined them. How many
        owls are on the fence now?
        */
        int startingOwlsOnFence = 3;
        int newOwlsOnFence = 2;
        int totalOwlsOnFence = startingOwlsOnFence + newOwlsOnFence; // expected result 5


        /* Exercise 7
        7. 2 beavers were working on their home. 1 went for a swim. How many
        beavers are still working on their home?
        */
        int beaversWorkingOnHome = 2;
        int beaversWentSwimming = 1;
        int beaversStillWorking = beaversWorkingOnHome - beaversWentSwimming; // expected result 1


        /* Exercise 8
        8. 2 toucans are sitting on a tree limb. 1 more toucan joins them. How
        many toucans in all?
        */
        int toucansOnTreeLimb = 2;
        int newToucansToTreeLimb = 1;
        int totalToucansOnTreeLimb = toucansOnTreeLimb + newToucansToTreeLimb; //expected result 3


        /* Exercise 9
        9. There are 4 squirrels in a tree with 2 nuts. How many more squirrels
        are there than nuts?
        */
        int squirrelsInTree = 4;
        int nutsToShare = 2;
        int moreSquirrelsThanNuts = squirrelsInTree - nutsToShare; //expected result 2


        /* Exercise 10
        10. Mrs. Hilt found a quarter, 1 dime, and 2 nickels. How much money did
        she find?
        */
        final double QUARTER = 0.25;
        final double DIME = 0.10;
        final double NICKEL = 0.05;
        double totalMoney = QUARTER + DIME + (2 * NICKEL); // expected result 0.45


        /* Exercise 11
        11. Mrs. Hilt's favorite first grade classes are baking muffins. Mrs. Brier's
        class bakes 18 muffins, Mrs. MacAdams's class bakes 20 muffins, and
        Mrs. Flannery's class bakes 17 muffins. How many muffins does first
        grade bake in all?
        */
        int brierClassMuffins = 18;
        int macademsClassMuffins = 20;
        int flanneryClassMuffins = 17;
        int totalMuffins = brierClassMuffins + macademsClassMuffins + flanneryClassMuffins; // Expected results 55


        /* Exercise 12
        12. Mrs. Hilt bought a yoyo for 24 cents and a whistle for 14 cents. How
        much did she spend in all for the two toys?
        */
        double yoyoCost = 0.24;
        double whistleCost = 0.14;
        double totalToyCost = yoyoCost + whistleCost; // expected result 0.38



        /* Exercise 13
        13. Mrs. Hilt made 5 Rice Krispies Treats. She used 8 large marshmallows
        and 10 mini marshmallows.How many marshmallows did she use
        altogether?
        */
        int largeMarshmallowsPerTreat = 8;
        int miniMarshmallowsPerTreat = 10;
        int totalMarshmallowsUsed = largeMarshmallowsPerTreat + miniMarshmallowsPerTreat; //expected result 18


        /* Exercise 14
        14. At Mrs. Hilt's house, there was 29 inches of snow, and Brecknock
        Elementary School received 17 inches of snow. How much more snow
        did Mrs. Hilt's house have?
        */
        int hiltHouseSnowInInches = 29;
        int brecknockElementarySnowInInches = 17;
        int differenceOfSnowInInches = hiltHouseSnowInInches - brecknockElementarySnowInInches; //expected result 12


        /* Exercise 15
        15. Mrs. Hilt has $10. She spends $3 on a toy truck and $2.50 on a pencil
        case. How much money does she have left?
        */
        double startingMoney = 10.00;
        double toyTruckCost = 3.00;
        double pencilCaseCost = 2.50;
        double remainingMoney = startingMoney - toyTruckCost - pencilCaseCost; // expected result 4.50


        /* Exercise 16
        16. Josh had 16 marbles in his collection. He lost 7 marbles. How many
        marbles does he have now?
        */
        int startingMarblesInCollection = 16;
        int lostMarbles = 7;
        int remainingMarbles = startingMarblesInCollection - lostMarbles; // expected result 9


        /* Exercise 17
        17. Megan has 19 seashells. How many more seashells does she need to
        find to have 25 seashells in her collection?
        */
        int shellsInCollection = 19;
        int targetNumberOfShells = 25;
        int shellsNeededToReachTarget = targetNumberOfShells - shellsInCollection; // expected result 6


        /* Exercise 18
        18. Brad has 17 balloons. 8 balloons are red and the rest are green. How
        many green balloons does Brad have?
        */
        int totalBalloons = 17;
        int redBalloons = 8;
        int greenBalloons = totalBalloons - redBalloons; // expected result 9


        /* Exercise 19
        19. There are 38 books on the shelf. Marta put 10 more books on the shelf.
        How many books are on the shelf now?
        */
        int booksOnTheShelf = 38;
        int booksAddedByMarta = 10;
        int newTotalBooksOnShelf = booksOnTheShelf + booksAddedByMarta; // expected result 48


        /* Exercise 20
        20. A bee has 6 legs. How many legs do 8 bees have?
        */
        final int LEGS_ON_BEE = 6;
        int totalOfBees = 8;
        int totalLegsForAllBees = LEGS_ON_BEE * totalOfBees; // expected result 48


        /* Exercise 21
        21. Mrs. Hilt bought an ice cream cone for 99 cents. How much would 2 ice
        cream cones cost?
        */
        final double COST_OF_ICECREAM = 0.99;
        int numberOfConesBought = 2;
        double totalCostOfCones = COST_OF_ICECREAM * numberOfConesBought; //expected result 1.98


        /* Exercise 22
        22. Mrs. Hilt wants to make a border around her garden. She needs 125
        rocks to complete the border. She has 64 rocks. How many more rocks
        does she need to complete the border?
        */
        int targetNumberOfRocks = 125;
        int rocksOnHand = 64;
        int neededRocks = targetNumberOfRocks - rocksOnHand; //expected result 61


        /* Exercise 23
        23. Mrs. Hilt had 38 marbles. She lost 15 of them. How many marbles does
        she have left?
        */
        int originalMarblesTotal = 38;
        int lostMarblesTotal = 15;
        int newMarbleTotal = originalMarblesTotal - lostMarblesTotal; //expected result 23


        /* Exercise 24
        24. Mrs. Hilt and her sister drove to a concert 78 miles away. They drove 32
        miles and then stopped for gas. How many miles did they have left to drive?
        */
        int totalDistanceToDrive = 78;
        int firstLegOfTrip = 32;
        int remainingDistance = totalDistanceToDrive - firstLegOfTrip; // expected result 46


        /* Exercise 25
        25. Mrs. Hilt spent 1 hour and 30 minutes shoveling snow on Saturday
        morning and 45 minutes shoveling snow on Saturday afternoon. How
        much total time (in minutes) did she spend shoveling snow?
        */
        final int HOUR = 60;
        int dayOneShovelingSnow = HOUR + 30;
        int dayTwoShovelingSnow = 45;
        int totalMinutesShovelingSnow = dayOneShovelingSnow + dayTwoShovelingSnow; // expexted result 135


        /* Exercise 26
        26. Mrs. Hilt bought 6 hot dogs. Each hot dog cost 50 cents. How much
        money did she pay for all of the hot dogs?
        */
        int totalHotDogs = 6;
        final double HOT_DOG_COST = 0.50;
        double totalCostOfHotDogs = totalHotDogs * HOT_DOG_COST; // expected result 3.00


        /* Exercise 27
        27. Mrs. Hilt has 50 cents. A pencil costs 7 cents. How many pencils can
        she buy with the money she has?
        */
        int moneyOnHand = 50;
        int costOfPencil = 7;
        int totalPencilsWeCanAfford = moneyOnHand / costOfPencil; // expected result 7


        /* Exercise 28
        28. Mrs. Hilt saw 33 butterflies. Some of the butterflies were red and others
        were orange. If 20 of the butterflies were orange, how many of them
        were red?
        */
        int totalButterfliesSeen = 33;
        int orangeButterfliesSeen = 20;
        int redButterfliesSeen = totalButterfliesSeen - orangeButterfliesSeen; // expected result 13



        /* Exercise 29
        29. Kate gave the clerk $1.00. Her candy cost 54 cents. How much change
        should Kate get back?
        */
        double moneyGivenToClerk = 1.00;
        double candyCost = 0.54;
        double changeDueBack = moneyGivenToClerk - candyCost; // expected result 0.46


        /* Exercise 30
        30. Mark has 13 trees in his backyard. If he plants 12 more, how many trees
        will he have?
        */
        int currentTreesInBackYard = 13;
        int newTreesPlanted = 12;
        int totalTreesInYard = currentTreesInBackYard + newTreesPlanted; //expected result 25


        /* Exercise 31
        31. Joy will see her grandma in two days. How many hours until she sees
        her?
        */
        final int HOURS_IN_DAY = 24;
        int numberOfDays = 2;
        int totalNumberOfHours = HOURS_IN_DAY * numberOfDays; // expected result 48


        /* Exercise 32
        32. Kim has 4 cousins. She wants to give each one 5 pieces of gum. How
        much gum will she need?
        */
        int numberOfCousins = 4;
        int gumPerPerson = 5;
        int totalGumNeeded = numberOfCousins * gumPerPerson; // expected result 20


        /* Exercise 33
        33. Dan has $3.00. He bought a candy bar for $1.00. How much money is
        left?
        */
        double dansStartingMoney = 3.00;
        double costOfCandyBar = 1.00;
        double moneyThatIsLeft = dansStartingMoney - costOfCandyBar; // expected result 2.00


        /* Exercise 34
        34. 5 boats are in the lake. Each boat has 3 people. How many people are
        on boats in the lake?
        */
        int boatsOnTheLake = 5;
        int peopleOnEachBoat = 3;
        int totalPeopleOnBoats = boatsOnTheLake * peopleOnEachBoat; // expected result 15


        /* Exercise 35
        35. Ellen had 380 legos, but she lost 57 of them. How many legos does she
        have now?
        */
        int startingLegos = 380;
        int lostLegos = 57;
        int remainingLegos = startingLegos - lostLegos; //expected result 323


        /* Exercise 36
        36. Arthur baked 35 muffins. How many more muffins does Arthur have to
        bake to have 83 muffins?
        */
        int currentMuffinsBaked = 35;
        int targetMuffinGoal = 83;
        int remainingMuffinsToBake = targetMuffinGoal - currentMuffinsBaked; // expected result 48


        /* Exercise 37
        37. Willy has 1400 crayons. Lucy has 290 crayons. How many more
        crayons does Willy have then Lucy?
        */
        int willysCrayons = 1400;
        int lucysCrayons = 290;
        int willyHasMoreCrayons = willysCrayons - lucysCrayons; // expected result 1110


        /* Exercise 38
        38. There are 10 stickers on a page. If you have 22 pages of stickers, how
        many stickers do you have?
        */
        int stickersPerPage = 10;
        int pagesOfStickers = 22;
        int totalStickers = stickersPerPage * pagesOfStickers; // expected result 220


        /* Exercise 39
        39. There are 100 cupcakes for 8 children to share. How much will each
        person get if they share the cupcakes equally?
        */
        double totalCupcakes = 100.0;
        int numberOfChildren = 8;
        double equallySharedCupcakes = totalCupcakes / numberOfChildren; // expected result 12.5


        /* Exercise 40
        40. She made 47 gingerbread cookies which she will distribute equally in
        tiny glass jars. If each jar is to contain six cookies, how many
        cookies will not be placed in a jar?
        */
        int totalNumberOfCookies = 47;
        int cookiesPerJar = 6;
        int cookiesNotInJars = totalNumberOfCookies % cookiesPerJar; // expected result 5


        /* Exercise 41
        41. She also prepared 59 croissants which she plans to give to her 8
        neighbors. If each neighbor received an equal number of croissants,
        how many will be left with Marian?
        */
        int totalBakedCroissants = 59;
        int numberOfNeighbors = 8;
        int leftOverCroissants = totalBakedCroissants % numberOfNeighbors; // expected result 3


        /* Exercise 42
        42. Marian also baked oatmeal cookies for her classmates. If she can
        place 12 cookies on a tray at a time, how many trays will she need to
        prepare 276 oatmeal cookies at a time?
        */
        int totalOatmealCookies = 276;
        int cookiesPerTray = 12;
        int numberOfTraysToMeetTotal = totalOatmealCookies / cookiesPerTray; // expected result 23


        /* Exercise 43
        43. Marian’s friends were coming over that afternoon so she made 480
        bite-sized pretzels. If one serving is equal to 12 pretzels, how many
        servings of bite-sized pretzels was Marian able to prepare?
        */
        int totalPretzelsMade = 480;
        int pretzelsPerServing = 12;
        int numberOfPretzelServings = totalPretzelsMade / pretzelsPerServing; // expected result 40


        /* Exercise 44
        44. Lastly, she baked 53 lemon cupcakes for the children living in the city
        orphanage. If two lemon cupcakes were left at home, how many
        boxes with 3 lemon cupcakes each were given away?
        */
        int lemonCupcakesForOrphanage = 53;
        int cupcakesLeftAtHome = 2;
        int cupcakesPerBox = 3;
        int numberOfCupcakeBoxesGivenAway = (lemonCupcakesForOrphanage - cupcakesLeftAtHome) / cupcakesPerBox; //expected result 17


        /* Exercise 45
        45. Susie's mom prepared 74 carrot sticks for breakfast. If the carrots
        were served equally to 12 people, how many carrot sticks were left
        uneaten?
        */
        int carrotSticksForBreakfast = 74;
        int numberOfPeopleEatingCarrotSticks = 12;
        int leftOverCarrotSticks = carrotSticksForBreakfast % numberOfPeopleEatingCarrotSticks; // expected result 2


        /* Exercise 46
        46. Susie and her sister gathered all 98 of their teddy bears and placed
        them on the shelves in their bedroom. If every shelf can carry a
        maximum of 7 teddy bears, how many shelves will be filled?
        */
        int gatheredTeddyBearsOnShelves = 98;
        int numberOfTeddyBearsPerShelf = 7;
        int numberOfShelvesNeeded = gatheredTeddyBearsOnShelves / numberOfTeddyBearsPerShelf; // expected result 14


        /* Exercise 47
        47. Susie’s mother collected all family pictures and wanted to place all of
        them in an album. If an album can contain 20 pictures, how many
        albums will she need if there are 480 pictures?
        */
        int totalPicturesCollected = 480;
        int totalPicturesPerAlbum = 20;
        int totalAlbumsNeededForAllPictures = totalPicturesCollected / totalPicturesPerAlbum; //expected result 24


        /* Exercise 48
        48. Joe, Susie’s brother, collected all 94 trading cards scattered in his
        room and placed them in boxes. If a full box can hold a maximum of 8
        cards, how many boxes were filled and how many cards are there in
        the unfilled box?
        */
        int totalTradingCards = 94;
        int cardsThatFillBox = 8;
        int cardsInUnfilledBox = totalTradingCards % cardsThatFillBox; // expected result 6


        /* Exercise 49
        49. The Milky Way galaxy contains 300 billion stars. The Andromeda galaxy
        contains 1 trillion stars. How many stars do the two galaxies contain combined?
        */
        long starsInMilkyWay = 300000000000L;
        long starsInAndromedaGalaxy = 1000000000000L;
        long totalNumberOfStars = starsInMilkyWay + starsInAndromedaGalaxy; // expected result 1300000000000


        /* Exercise 50
        50. Cristina baked 17 croissants. If she planned to serve this equally to
        her seven guests, how many will each have?
        */
        double totalCroissantsBaked = 17.0;
        int guestOfCristina = 7;
        double amountOfCroissantsEaten = totalCroissantsBaked / guestOfCristina; // expected result 2.42



	    /* Exercise 51
	    51. Bill and Jill are house painters. Bill can paint a standard room in 2.15 hours, while Jill averages
	    1.90 hours. How long will it take the two painters working together to paint 5 standard rooms?
	    Hint: Calculate the rate at which each painter can complete a room (rooms / hour), combine those rates, 
	    and then divide the total number of rooms to be painted by the combined rate.
	    */
        double roomPaintedByBill = 2.15;
        double roomPaintedByJill = 1.90;
        double billWorkRate = 1 / roomPaintedByBill; // 0.46
        double jillWorkRate = 1 / roomPaintedByJill; // 0.53
        int numberOfRooms = 5;
        double combinedWorkRate = billWorkRate + jillWorkRate; // 0.991
        double totalTimeWorkingTogether = numberOfRooms / combinedWorkRate; //expected result 5.043


	    /* Exercise 52
	    52. Create and assign variables to hold a first name, last name, and middle initial. Using concatenation,
		build an additional variable to hold the full name in the order of last name, first name, middle initial. The
		last and first names should be separated by a comma followed by a space, and the middle initial must end
		with a period. Use "Grace", "Hopper, and "B" for the first name, last name, and middle initial.
		Example: "John", "Smith, "D" —> "Smith, John D."
	    */
        String firstName = "Grace";
        String lastname = "Hopper";
        String middleInitial = "B";
        String fullName = lastname + ", " + firstName + " " + middleInitial + "."; // expected result Hopper, Grace B.


	    /* Exercise 53
	    53. The distance between New York and Chicago is 800 miles, and the train has already travelled 537 miles.
	    What percentage of the trip as a whole number has been completed?
	    */
        int totalTripDistance = 800;
        int currentTraveledDistance = 538;
        final int PERCENTAGE = 100;
        int percentageOfDistanceTraveled = currentTraveledDistance * PERCENTAGE / totalTripDistance; //expected result 67

	}

}
