# Module 3 Final Project


## Design Requirements

Aapplication must include project design documents, charts, and/or diagrams.
 * Place the database ERD in the `database` folder.
 * Submit all other required design documents in the `design` folder at the root of this project.


## Solar Systems Geek REST API

In this project, you'll build a REST API to support an e-commerce shopping cart.

The [Requirements](#requirements) section later in this document describes the endpoints needed.

## Requirements

The requirements are for a database and RESTful web API only. There are no requirements for a user interface. Perform testing of the required endpoints by using Postman.

### Database design

The database for Solar System Geeks e-commerce store needs to keep track of products and each user's shopping cart.

#### Products

Each Product has the following attributes:
* product_sku
* name
* description
* price
* image_name

You must add the following products:

| product_sku |           name           |         description        | price  |     image_name      |
|:-----------:|:------------------------:|:--------------------------:|:------:|:-------------------:|
| MUG-023     |  Solar Geeks coffee mug  |  Start your day off right! | $14.99 | Product-MUG-023.jpg |
| YET-001     |    Solar Geeks Yeti      |   Keep cool all day long.  | $21.99 | Product-YET-001.jpg |
| ART-256     |     Galactic poster      | Beautiful view of a galaxy | $9.59  | Product-ART-256.jpg |
| TOY-978     |        Toy rocket        |   To infinite imagination  | $39.99 | Product-TOY-978.jpg |
| EAT-235     |   Astronaut ice cream    |      As cold as space      | $5.79  | Product-EAT-215.jpg |
| HAT-928     | Solar Geeks baseball cap | Look stylish with our logo | $16.89 | Product-HAT-908.jpg |
| LIT-612     |  Intro to Astrophysics   |  Learn about astrophysics  | $7.99  | Product-LIT-612.jpg |

#### Shopping cart

Each authenticated user has a shopping cart that can hold many products.
Each product can appear in more than one shopping cart.
An authenticated user can only have a single shopping cart.

The shopping cart has the following attributes:
* The user associated with the shopping cart
* The product to purchase
* The product quantity to purchase

If an authenticated user has a product in their cart and then adds the same item to their cart again,
the shopping cart must contain only a single entry for that product with a quantity of 2.

The shopping cart must have a *primary key* for each entry into the shopping cart.
This key differentiates items added to the same user's shopping cart at different times. This supports clearing the cart and adding some of the same items again.

### REST API

There are two groupings of requirements:

- **Provided**: documents the provided features in the starter code
- **Required**: features required to complete the project

### Provided

Use cases:
1. As an unauthenticated user, I need to be able to register myself with a username, address information, and password.
1. As an unauthenticated user, I need to be able to log in using my registered username and password.

API endpoints:
1. POST `/register` (Provided Use Case 1)
1. POST `/login` (Provided Use Case 2)

### Required

Use cases:
1. As an unauthenticated user, I can review a list of products for sale.
1. As an unauthenticated user, I can search for a list of products by name or SKU.
1. As an unauthenticated user, I can view additional information about a specific product (product detail).
1. As an authenticated user, I can view my shopping cart and see the following details:
    * The list of products, quantities, and prices in my cart
    * The subtotal of all products in my cart
    
1. As an authenticated user, I can add a product to my shopping cart.
    * If the product is already in my cart, increase the quantity appropriately.
    * The quantity added must be positive.
1. As an authenticated user, I can remove an item from my shopping cart. This action removes this product from the cart entirely, regardless of the quantity in the cart.
1. As an authenticated user, I can clear my cart, removing all items from the cart.

Create API endpoints to perform the following:
1. Get the list of products (Required Use Case 1)
1. Search for products by product name or SKU (Required Use Case 2)
1. Get a single product (Required Use Case 3)
1. Get the user's cart (Required Use Case 4)
1. Add an item to the user's cart (Required Use Case 5)
1. Remove a single item from the user's cart (Required Use Case 6)
1. Clear the user's cart (Required Use Case 7)