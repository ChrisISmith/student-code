const bookName = 'Cigar Parties for Dummies';
let description = 'Host and plan the perfect cigar party for all of your squirrelly friends.';
let reviews = [
  {
    reviewer: 'Malcolm Madwell',
    title: 'What a book!',
    review:
      "It certainly is a book. I mean, I can see that. Pages kept together with glue and there's writing on it, in some language. Yes indeed, it is a book!",
    rating: 3
  }
];

/**
 * Add product name to the page title.
 */
function setPageTitle() {
  const pageTitleElem = document.getElementById('page-title');
  pageTitleElem.querySelector('span.name').textContent = bookName;
  // document.getElementById('page-title').textContent = bookName;
}

/**
 * Add product description to the page.
 */
function setPageDescription() {
  document.querySelector('p.description').textContent = description;
}

/**
 * Display all of the reviews in the reviews array.
 */
function displayReviews() {
  reviews.forEach((review) => {
    displayReview(review);
  });
}

/**
 * Add single review to the page.
 *
 * @param {Object} review The review to display
 */
function displayReview(review) {

  const reviewDiv = document.createElement('div'); // <div></div>
  reviewDiv.classList.add('review'); // <div class="review"></div>

  const reviewerElem = document.createElement('h4'); // <h4></h4>
  reviewerElem.textContent = review.reviewer; // <h4>Malcolm Madwell</h4>
  reviewDiv.appendChild(reviewerElem); // <div class="review"><h4>Malcolm Madwell</h4></div>

  const ratingDiv = document.createElement('div');
  ratingDiv.classList.add('rating');

  const ratingImage = document.createElement('img');
  ratingImage.classList.add('ratingStar');
  ratingImage.src = 'img/star.png';

  for (let i = 1; i <= review.rating; i++) {
    const imgClone = ratingImage.cloneNode(true);
    ratingDiv.appendChild(imgClone);
  }

  reviewDiv.appendChild(ratingDiv);
  /* progress so far
  <div class="review">
    <h4>Malcolm Madwell</h4>
    <div class="rating">
        <img src="img/star.png" class="ratingStar" />
        <img src="img/star.png" class="ratingStar" />
        <img src="img/star.png" class="ratingStar" />
    </div>
  </div>
  */

  const titleElem = document.createElement('h3');
  titleElem.textContent = review.title;
  reviewDiv.appendChild(titleElem);

  const reviewContentElem = document.createElement('p');
  reviewContentElem.textContent = review.review;
  reviewDiv.appendChild(reviewContentElem);


  document.getElementById('main').appendChild(reviewDiv);

}


document.addEventListener('DOMContentLoaded', () => {
  // Set the product reviews page title.
  setPageTitle();
  // Set the product reviews page description.
  setPageDescription();
  // Display all of the product reviews on our page.
  displayReviews();

  // ATTACH EVENT HANDLERS HERE
  const descElem = document.querySelector('p.description')
  descElem.addEventListener('click', (event) => {
    toggleDescriptionEdit(event.target);
  });

  document.getElementById('inputDesc').addEventListener('keyup', (event) => {
    if (event.key === 'Enter') {
      exitDescriptionEdit(event.target, true);
    } else if (event.key === 'Escape') {
      exitDescriptionEdit(event.target, false);
    }
  });

  document.getElementById('btnToggleForm').addEventListener('click', () => {
    showHideForm();
  });


  document.querySelector('form').addEventListener('submit', (event) => {
    event.preventDefault(); // stop the form from submitting (stop page from reloading)
    saveReview();
  });

});


/**
 * Hide the description and show the text box.
 *
 * @param {Element} desc the element containing the description
 */
function toggleDescriptionEdit(desc) {
  const textBox = desc.nextElementSibling;
  textBox.value = desc.textContent;
  textBox.classList.remove('d-none');
  desc.classList.add('d-none');
  textBox.focus();
}

/**
 * Hide the text box and show the description.
 * If save is true, also set the description to the contents of the text box.
 *
 * @param {Element} textBox the input element containing the edited description
 * @param {Boolean} save should we save the description text
 */
function exitDescriptionEdit(textBox, save) {
  let desc = textBox.previousElementSibling;
  if (save) {
    desc.textContent = textBox.value;
  }
  textBox.classList.add('d-none');
  desc.classList.remove('d-none');
}

/**
 * Toggle visibility of the add review form.
 */
function showHideForm() {
  const form = document.querySelector('form');
  const btn = document.getElementById('btnToggleForm');

  if (form.classList.contains('d-none')) {
    form.classList.remove('d-none');
    btn.textContent = 'Hide Form';
    document.getElementById('name').focus();
  } else {
    resetFormValues();
    form.classList.add('d-none');
    btn.textContent = 'Add Review';
  }
}

/**
 * Reset all of the values in the form.
 */
function resetFormValues() {
  const form = document.querySelector('form');
  const inputs = form.querySelectorAll('input');
  inputs.forEach((input) => {
    input.value = '';
  });
  document.getElementById('rating').value = 1;
  document.getElementById('review').value = '';
}

/**
 * Save the review that was added using the add review form.
 */
function saveReview() { 
  // build a review object
  const reviewToSave = {
    reviewer: document.getElementById('name').value,
    title: document.getElementById('title').value,
    rating: Number.parseInt(document.getElementById('rating').value),
    review: document.getElementById('review').value
  };

  // append the review object to the reviews array
  reviews.push(reviewToSave);
  
  // update the DOM to display the review
  displayReview(reviewToSave);

  // hide the form + reset the form
  showHideForm();
}


