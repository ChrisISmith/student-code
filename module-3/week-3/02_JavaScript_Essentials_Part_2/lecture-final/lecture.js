import axios from 'axios';

/***********************************************
 * Objects, constructor functions, and methods
 ***********************************************
 */
// Playing card objects using object literals
const queenOfHearts = {
  suit: 'Hearts',
  rank: 'Queen'
};

const kingOfSpades = {
  suit: 'Spades',
  rank: 'King'
};

// Card object constructor function
function Card(suit, rank) {
  this.suit = suit;
  this.rank = rank;
  Object.freeze(this);  // freezing the object prevents changes to its property values
}

const aceOfSpades = new Card('Spades', 'Ace');
const sevenOfClubs = new Card('Clubs', '7');
const tenOfSpades = new Card('Spades', '10');

// adding a toString method onto the Card prototype so that each object above has access to it
Card.prototype.toString = function () {
  return `${this.rank} of ${this.suit}`
};

console.log(aceOfSpades.toString());
console.log(sevenOfClubs.toString());
console.log(tenOfSpades.toString());


// if you want every object to contain a property with the same value, you can put it onto the prototype
Card.prototype.backOfCardImage = 'back_of_card.png';

function Deck() {
  this.hello = 'Hello';
  // Array to hold the cards in the deck
  this.cards = [];

  // Define the suits and ranks for the cards
  const suits = ['Hearts', 'Diamonds', 'Clubs', 'Spades'];
  const ranks = ['Ace', '2', '3', '4', '5', '6', '7', '8', '9', '10', 'Jack', 'Queen', 'King'];

  // Initialize the deck with all 52 cards
  for (const suit of suits) {
    for (const rank of ranks) {
      this.cards.push(new Card(suit, rank));
    }
  }
  Object.freeze(this);
}

Deck.prototype.drawTopCard = function () {
  return this.cards.pop();
}

const deck = new Deck(); // create a deck using the constructor above

console.log(deck.drawTopCard().toString());


/**********************************************
 * Destructuring assignment and spread syntax
 **********************************************
 */
let { cards, hello } = deck;
// above is a shorter way of writing this
// let cards = deck.cards;
// let hello = deck.hello;

function drawCard( { cards } ) {
  console.log(cards.pop().toString());
}

drawCard(deck);

// destructure an array can be done to extract the elements you want
const [firstCard] = cards; // rather than firstCard = cards[0]
const [, secondCard, thirdCard] = cards; // this saves 2 lines e.g. secondCard = cards[1]; thirdCard = cards[2];

// Spread syntax can create new arrays from existing arrays
const canastaDeck = [
  ...cards, 
  ...cards, 
  { suit: "Joker", rank: "Joker" }, 
  { suit: "Joker", rank: "Joker" },
  { suit: "Joker", rank: "Joker" }, 
  { suit: "Joker", rank: "Joker" }
];
 
// Spread syntax can create new objects from existing objects
const cardWithColor = { 
  ...firstCard, 
  color: this.suit === 'Hearts' || this.suit === 'Diamonds' ? 'Red' : 'Black'
};



/*****************************************************
 * Functions, function expressions, and arrow syntax
 *****************************************************
 */

 // Declared function to log the cards in an array
function logCards(cardArray) {
  for (const card of cardArray) {
    console.log(card);
  }
}

// Log the cards in the deck
console.log('\nCards in deck:');
logCards(deck.cards);
console.log(); // Add a blank line


// you can assign functions to a variable
const displayCards = logCards;
displayCards(deck.cards);

// you can change functions
displayCards = function(cardArray) {
  for (let i = 0; i < cardArray.length; i++) {
    console.log(`Card ${i + 1}: ${cardArray[i].toString()}`);
  }
}

// Display the cards again
displayCards(deck.cards);
console.log();

// Arrow functions are functions with slightly different syntax
displayCards = (cardArray) => {
  for (let i = 0; i < cardArray.length; i++) {
    console.log(`Card ${i + 1}: ${cardArray[i].toString()}`);
  }
}


/**********************
 * Callback functions
 **********************
 */

 // Function to display some cards, uses a callback function to format the output
function displayObjects(objectArray, objectFormatFn) {
  for (const object of objectArray) {
    if (objectFormatFn) {
      console.log(objectFormatFn(object));
    } else {
      console.log(object.toString());
    }
  }
}

const hand = deck.cards.splice(0, 5);
displayObjects(hand, card => `Card: ${card.rank} of ${card.suit}`);
console.log();

// Display some pet objects
const pets = [
  { name: 'Fluffy', species: 'cat', age: 3 },
  { name: 'Fido', species: 'dog', age: 5 },
  { name: 'Goldie', species: 'fish', age: 1 }
];
displayObjects(pets, pet => `${pet.name} is a ${pet.age} year old ${pet.species}.`);
console.log();


/*******************************************
 * Array methods with synchronous callbacks
 * 
 * every() --- return true or false .. returns true if every element returns true from callback function
 * some() --- return true or false .. returns true if any element returns true from callback function
 * find() -- return the first element matching the function, null if it doesn't find it
 * findIndex() --- same as above but returns the index of it or -1
 * filter() --- returns a new array using filter callback fn
 * map() -- returns a new array using the map callback fn
 * reduce() -- reducing an array into a single value
 * 
 ***************
 ****************************
 */

const isEveryCardHearts = deck.cards.every(card => card.suit === 'Hearts'); // is every card Hearts?
const areSomeCardsHearts = deck.cards.some(card => card.suit === 'Hearts'); // is any card Hearts?
const aceOfSpades2 = deck.cards.find(card => card.suit === 'Spades' && card.rank === 'Ace'); // find the Ace of Spades
const cardsThatAreHearts = deck.cards.filter(card => card.suit === 'Hearts'); 
const cardStrings = deck.cards.map(card => card.toString()); // ['Ace of Spades', 'Two of Spades' ...]



/********************************************
 * Asynchronous callbacks and API requests
 ********************************************
 */

 const http = axios.create();

 // Request a game deck from the API
 function getGameDeck(game) {
   http.get(`http://127.0.0.1:3000/deck?game=${game}`)
   .then((response) => {
     console.log(`Game: ${response.data.game}`);
     console.log(`Number of cards: ${response.data.deck.cards.length}`);
     for (const card of response.data.deck.cards) {
       console.log(card);
     }
     if (response.data.deck.cardRemoved) {
       const card = response.data.deck.cardRemoved;
       console.log(`Card removed: {suit: \'${card.suit}\', rank: \'${card.rank}\'}`);
     }
   })
   .catch((error) => {
     if (error.response) {
       console.log('Non-200 error.');
     } else if (error.request) {
       console.log('Request made, but no response.');
     } else {
       console.log('Request could not be made.');
     }
   });
   console.log("Axios get deck has been called.");
 }
 
 // Request a deck for pinochle
 getGameDeck('pinochle');
 
 // Request a deck for euchre
 // getGameDeck('euchre');
 
 // Request a deck for canasta
 // getGameDeck('canasta');
 
 // Request a deck for last card
 // getGameDeck('lastcard');
 