/* ***************************
 *  Variables and data types
 * ***************************
 */

// Use let for values that will change
// Use camelCase for variable names
let someNumber = 21.5;
someNumber = 12;

// Use const for values that should not change
// Use uppercase for constants
const myName = 'Walt';
const DAYS_IN_A_WEEK = 7;
// myName = 'Bob'; // this would break

// Variables are not typed, they can hold any value
let value = 10;
console.log('The value started at ' + value + ' and its type is ' + typeof value);
value = 'the value'
console.log('The value is now ' + value + ' and its type is ' + typeof value);
value = true;
console.log('The value is now ' + value + ' and its type is ' + typeof value);

// Variables that don't have a value are undefined
let noValue;
console.log('noValue is ' + noValue + ' and its type is ' + typeof noValue);

// null also represents an empty value, but is explicitly assigned
value = null;
console.log('The value is now ' + value + ' and its type is ' + typeof value);

// Objects literals are simple key-value pairs. Nesting objects is permitted.
// Like Java, the order of properties does not matter.
const person = {
  firstName: 'Walt',
  lastName: 'Impellicceiri',
  favoriteNumbers: [7, 22, 27]
};

// show object properties
console.log(person);
console.table(person);

// Use dot notation to access properties, similar to Java.
console.log('My first name is ' + person.firstName);
// Use can also use an Object as an associative array.
console.log('My first name is ' + person['firstName']);


// Using const with an object only prevents reassignment
// person = {
//   ...
// };
person.firstName = 'Bob';
console.log('My first name is ' + person.firstName);

person.newProperty = 'Hello World'; // You can add new properties after object creation
console.log(person);

delete person.newProperty; // You can delete properties

/* *****************
 *   Type coercion
 * *****************
 */

// JavaScript will use type coercion when the type isn't what is expected
// With + if both values are numbers, it does arithmetic addition
let x = 10;
let y = 5;
console.log(x + y);

// If one of the values is a string, it does string concatenation
x = '10';
console.log(x + y);

x = 'a';
console.log(x + y);

// This can also happen with comparison operators
// == is loose equality, and can be true even if the types are different
let result = '10' == 10;
console.log('Is \'10\' == 10? ' + result);

// === is strict equality, and will only be true if the types are the same
result = '10' === 10;
console.log('Is \'10\' === 10? ' + result);

// Type coercion can lead to some interesting behaviors in JavaScript


// It's best to avoid implicit type coercion and convert types explicitly.
// This is more clear and can help prevent bugs.

// Converting strings to numbers
let myString = '10.5';
console.log(Number.parseInt(myString));
console.log(Number.parseFloat(myString));

// If string can't be converted, it will return NaN
console.log(Number.parseFloat('a'));


/* ********************
 *   String methods
 * ********************
 */
// JavaScript convention prefers single quotes for strings
const myStringLiteral = 'Hello World!';

// template literal syntax
const value1 = 1;
const value100 = 100;
const myStringWithTemplate      = `The value1 is ${value1} and the value100 is ${value100} and the sum of their values is ${value1 + value100}`;
const myStringWithConcatenation = 'The value1 is ' + value1 + ' and the value100 is ' + value100 + ' and the sum of their values is ' + (value1 + value100);
console.log(myStringWithTemplate);
console.log(myStringWithConcatenation);

// Check if a string contains another string?
if (myStringLiteral.includes('Hello')) {
  console.log('Hello is in the string');
} else {
  console.log('Hello is NOT in the string');
}

// Locate position of a string within another string
const indexOfWorld = myStringLiteral.indexOf('World');
console.log('World is at index: ' + indexOfWorld);

const indexOfBob = myStringLiteral.indexOf('Bob');
console.log('Bob is at index: ' + indexOfBob);

// Replace part of a string
const helloUniverse = myStringLiteral.replace('World', 'Universe');
console.log(myStringLiteral);
console.log(helloUniverse);

// Extract part of a string
// The ending index is not included
console.log(helloUniverse.substring(2, 4));

// Convert to all uppercase and all lowercase
console.log(helloUniverse.toUpperCase());
console.log(helloUniverse.toLowerCase());


/* ********************
 *   Arrays and Loops
 * ********************
 */

// Create an array.
const myArray = [1, 2, 'a', 2.5];
console.log(myArray);
console.log(myArray.length);

// Array size is dynamic similar to Lists in Java

// Re-assigning is the same as Java
myArray[2] = 3;


// Add an element to the end of the array using push
myArray.push(5);
console.log(myArray);
console.log(myArray.length);

// for loop to loop through an array, i is a counter for the index
for (let i = 0; i < myArray.length; i++) {
  console.log(myArray[i]);
}

// for...of loop to loop through the array, no access to index
for (let nextNum of myArray) {
  console.log(nextNum);
}

/* 
 * Some other array methods that modify the array instance are:
 *    pop(), unshift(), shift(), splice(), and reverse()
 */
const five = myArray.pop(); // remove and return the last element from the array
myArray.unshift(0); // add an element to the beginning
const zero = myArray.shift(); // remove and return an element from the beginning

console.log(myArray);
myArray.splice(1, 2, 10, 20); // splice in at index 1. delete 2 items at the same time.
console.log(myArray);

// splice to just add
myArray.splice(1, 0, 10, 20); // add 10 and 20 starting at index 1

// splice to just delete
myArray.splice(1, 3); // delete 3 items starting at index 1

myArray.reverse();
console.log(myArray);


/* 
 * Some array methods that don't modify the array instance are:
 *    includes(), indexOf(), lastIndexOf(), slice(), and join()
 */
const myNewArray = [1, 2, 3, 1];
console.log(myNewArray.includes(1));

console.log(myNewArray.indexOf(1));
console.log(myNewArray.lastIndexOf(1));
console.log(myNewArray.indexOf(5));

const myNewArraySlice = myNewArray.slice(); // copy the entire array
const myNewArraySlice2 = myNewArray.slice(2); // copy from index 2
const myNewArraySlice3 = myNewArray.slice(2, 3); // copy from index 2 to 3 (exclusive)
console.log(myNewArraySlice);
console.log(myNewArraySlice2);
console.log(myNewArraySlice3);

console.log(myNewArray.join(', '));


/* ********************
  *   Functions
  * ********************
  */

/**
 * Functions declarations start with the word function.
 * They don't have a return type and the naming convention is camel-case.
 */

// Declare a `helloWorld` function with no parameters
function helloWorld() {
  console.log('Hello World!');
}

// Call the function
helloWorld();


// Declare a `sayHello` function that accepts a name parameter
function sayHello(name) {
  console.log(`Hello ${name}!`);
}


// Call the function passing a name
sayHello('Walt');

// Call the function without passing a name
sayHello();
sayHello('Walt', 'Impellicceiri');


// Update the function to use a default value for the name parameter
function sayHello2(name = 'Default Name') {
  console.log(`Hello ${name}!`);
}
// Call the function passing a name
sayHello2('Walt');

// Call the function without passing a name
sayHello2();
sayHello2('Walt', 'Impellicceiri');



/* Note: Function Overloading is not available in JavaScript. 
 * If you declare multiple functions with the same name, the earlier ones are overridden 
 * and the most recent one will be used.
*/

// Declare an `add` function to add two numbers
function add(one, two) {
  return one + two;
}

// Declare an `add` function to add three numbers
function add(one, two, three = 0) {
  return one + two + three;
}


// Try to call the `add` function with 2 arguments
console.log(add(2, 3));


// Use "rest parameters" to pass an arbitrary number of arguments
function sumAll(...nums) {
  let sum = 0;
  for (let num of nums) {
    sum += num;
  }
  return sum;
}

console.log(sumAll(1,2,3,4))


