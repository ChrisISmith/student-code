import axios from 'axios';

export default {

    getAllCartItems() {
        return axios.get('/cartItem');
    },

    addCartItem(cartItemObject) {
        return axios.post('/carts_items', cartItemObject);
    }, 

    getCartItems(id) {
        return axios.get('/cartItem/' + id);
    },

    updateCartItem(cartItemObject) {
        return axios.put('/update-cartItem', cartItemObject);
    },

    removeItem(id) {
        return axios.delete('/remove-item' + productId);
    },

    emptyCart(id) {
        return axios.delete('/empty-cart/' + userId);
    }
}