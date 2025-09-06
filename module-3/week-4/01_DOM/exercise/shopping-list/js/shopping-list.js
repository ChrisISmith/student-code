/**
 * This function gets the first shopping list from the server via Axios and
 * then calls the setShoppingListTitle() and displayGroceries() to perform the actual
 * display of the title and groceries.
 */
function displayShoppingList() {
  try {
    const response = axios.get('http://localhost:3000/shoppinglists');
    const shoppingList = response.data;

    setShoppingListTitle(shoppingList);
    displayGroceries(shoppingList);
    
  } catch (error) {
    console.error('Error fetching the shopping list:', error);
  }
}

/**
 * This function will get a reference to the title and set its text to the value
 * of the pageTitle variable that was set above.
 */
function setShoppingListTitle(shoppingList) {
  let theTitle = document.getElementById('title');
  theTitle.textContent = shoppingList.title;
}


/**
 * This function will loop over the array of groceries that was set above and add them to the DOM.
 */
function displayGroceries(shoppingList) {
  let groceryList = document.getElementById('groceries');
  shoppingList.forEach((item) => {
    let newLi = document.createElement('li');
    newLi.textContent = item.value;
    groceryList.appendChild(newLi);
  });
}

/**
 * This function will be called when the button is clicked. You will need to get a reference
 * to every list item and add the class completed to each one
 */
function markCompleted() {
  const items = document.querySelectorAll('#groceries li');
  items.forEach(item => {
    item.classList.add('completed');
  });
}

document.addEventListener('DOMContentLoaded', () => {
  // Attach a click listener to the button
  const button = document.querySelector('#mark-all-complete');
  button.addEventListener('click', markCompleted);

  // Get the first shopping list from the server and display
  displayShoppingList();
});
