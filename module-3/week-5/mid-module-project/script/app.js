/*
    app.js

*/
let products = [];
let itemNumber = 0;

runApp();

function runApp () {
    document.addEventListener("DOMContentLoaded", () => {
    // we can remove the articals or change the data
    //document.querySelectorAll('artical.product-card').remove();


    products = productService.getProducts();
    for (let card of products) {
        // reads throughthe array and created a new card 
        const newArticle = document.createElement('article');
        newArticle.setAttribute('id', card.productId);
        newArticle.classList.add('container');
            const newSku = document.createElement('div');
            newSku.setAttribute('class', 'sku');
            newSku.textContent = card.productSku;
            newArticle.appendChild(newSku);

            const newPrice = document.createElement('div');
            newPrice.setAttribute('class', 'price');
            newPrice.textContent = formatPriceAsUSCurrency(card.price);
            newArticle.appendChild(newPrice);

            const newName = document.createElement('div');
            newName.setAttribute('class', 'name action');
            newName.textContent = card.name;
            newArticle.appendChild(newName);

            const newDescription = document.createElement('div');
            newDescription.setAttribute('class', 'description');
            newDescription.textContent = card.description;
            newDescription.style.display = 'none'; // Hide the description initially
            newArticle.appendChild(newDescription);

            const newImage = document.createElement('div');
            newImage.setAttribute('class', 'image');
            newArticle.appendChild(newImage);

            const displayImage = document.createElement('img');
            displayImage.setAttribute('src', card.imageName);
            newImage.appendChild(displayImage);

            const newCart = document.createElement('div');
            newCart.setAttribute('class', 'cart');
            newArticle.appendChild(newCart);
        
            const newIcon = document.createElement('i');
            newIcon.setAttribute('class', 'fa-solid fa-cart-plus icon action');
            newIcon.setAttribute('title', 'Add item to cart');
            newCart.appendChild(newIcon);

        const sectionElement = document.querySelector('section#product-cards');
        sectionElement.appendChild(newArticle);
    }

    // lister for cart icon click
    newIcon.addEventListener('click', function() {
        addToCart(card.productId);
    });

    // listen for click on product name 
    // display description 
    function toggleDescription(descriptionElement) {
        if (descriptionElement.style.display === 'none') {
            descriptionElement.style.display = 'block'; // Show the description
            alert(descriptionElement.textContent); // Alert with the description text
        } else {
            descriptionElement.style.display = 'none'; // Hide the description
        }
    }

     // Adding event listener to the search input
     const searchInput = document.getElementById('search-product');
     searchInput.addEventListener('keyup', function() {
         const searchTerm = searchInput.value.toLowerCase();
         const filteredProducts = searchTerm ? products.filter(product => 
             product.name.toLowerCase().includes(searchTerm) || 
             product.description.toLowerCase().includes(searchTerm)
         ) : products;
         
         displayProducts(filteredProducts);
     });
};

function addToCart(productId) {
    // listen for click on cart icon 
    //display a message with the id of the item added to the cart 
    let addedItemLong = document.getElementById('new-cart-long');
    addedItemLong.textContent = 'Item ' + productId + ' added to the cart!';
    letaddedItemShort = document.getElementById('new-cart-short');
    addedItemShort.textContent = 'Item ' + productId + ' added!';
};

function toggleDescription(desc) {
    alert(desc.textContent);
}


function formatPriceAsUSCurrency(price) {
    return price.toLocaleString('en-US', { style: 'currency', currency: 'USD' });
}

