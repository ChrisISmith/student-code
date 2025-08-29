import { getProducts } from './product.js';
import { Product } from './product.js';
import { addSale } from './sale.js';
let allProducts = [];
let currentOrder = [];


function CashRegister() {
    this.currentOrder = currentOrder;
    this.allProducts = getProducts();
};

    CashRegister.prototype.addProductToOrder = function(productId, quantity){
        const foundProduct = this.allProducts.find(item => item.id === productId);

        // check if the product exists and if ther is enough inventory
        if (!foundProduct || foundProduct.inventory < quantity) {
            return false;  // product not found or insufficient inventory 
        }

        // check if the item already in the current order 
        const existingProduct = this.currentOrder.find(item => item.id === productId);

        if(existingProduct) {
            existingProduct.quantity += quantity; // add the new quantity to the existing quantity 
        } else {
            this.currentOrder.push({  //add new product to the current order
                id: foundProduct.id,
                name: foundProduct.name,
                price: foundProduct.price,
                quantity: quantity
            });
        }

        // subtract from the inventory
        foundProduct.inventory -= quantity;

        return true;  //successfully add item to order 
    };

CashRegister.prototype.removeProductFromOrder = function(productId){
    const itemIndex = this.currentOrder.findindex(product => product.id === productId);  // find the item in the current order 
    if (itemIndex !== -1) {  // if found
        allProducts.inventory(productId) += this.currentOrder[itemIndex].quntity; // return the quantity to the inventory 
        this.currentOrder.splice(itemIndex, 1);  // remove the item from the order 
        return true;  // confirm was remoed
    } else {
        return false;  // was not removed 
    }
};

CashRegister.prototype.calculateTotal = function() {
    let orderTotal = this.currentOrder.reduce((subTotal, item) => {  //work through the order one item at a time 
        let itemTotal = item.price * item.quantity;
        return subTotal + itemTotal;
    }, 0);

    if ( this.currentOrder.length === 0) {  // if current order empty retun 0
        return orderTotal = 0;
    }

    return orderTotal;
    
    
  /*  for (let i = 1; i < currentOrder.length; i++) {
        itemTotal = currentOrder.price(i) * currentOrder.quantity(i);
        orderTotal =+ itemTotal;
    }
    return orderTotal; */
};

CashRegister.prototype.getOrderSummary = function() {
    return {
        products: this.currentOrder,
        total: this.calculateTotal()
    };
}

CashRegister.prototype.ringUpSale = function(paymentType) {
    const items = this.currentOrder.map(item => ({
        productId: item.name,
        quantity: item.quantity,
        subTotal: item.price * item.quantity
    }));

    const total = this.calculateTotal();
    addSale(items, total, paymentType);
    this.currentOrder = [];
};





export { CashRegister };