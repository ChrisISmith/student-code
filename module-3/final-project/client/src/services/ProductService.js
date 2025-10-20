import axios from 'axios';

export default {

    getAllProducts() {
        return axios.get('/product');
    },

    addProduct(productObject) {
        return axios.post('/add-product', productObject);
    }, 

    getProduct(id) {
        return axios.get('/product/' + id);
    },

    getProduct(name) {
        return axios.get('product/' + namd);
    },

    getProduct(sku) {
        return axios.get('product/' + sku);
    },

    updateProduct(productObject) {
        return axios.put('product/update-product', productObject);
    }
}