import ProductService from '../services/ProductService';
import { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import styles from './Shop.module.css';
import { useNavigate } from "react-router-dom";

export default function Shop() {

    const [products, setProducts] = useState([]);
    const [product, setProduct] = useState({});
    const navigate = useNavigate();

    function submitForm(evt) {
        evt.preventDefault();
        ProductService.getProduct(product).then(
            (response) => {
                if(response.status === 200) {
                    alert('Product Found');
                    navigate('/');
                }
            }
        )
    }

    useEffect(
        () => getProducts(),
        []
    )

    function getProducts() {

        ProductService.getAllProducts().then(
            (response) => {
                setProducts(response.data);
            }
        )
    }

    return (
        <>
        <div className={styles.background}>
            <h1>Geeky Products For Sale</h1>
            <main className={styles.cards}>
            {
                products.map(
                    (product) => (
                        <article key={product.productId} className={styles.productInfo}>
                            <div className={styles.sku}>{product.productSku}</div>
                            <div className={styles.name}>{product.name}</div>
                            <div className={styles.description}>{product.description}</div>
                            <div className={styles.price}>{product.price}</div>
                            <div className={styles.image}>{ (product.imageName) }</div>
                            <img src={'img/' + product.imageName}/>
                            <form className={styles.quantity}>Qty:<input type='number' onChange={ (e) => setCartItem( {...cartItem, quantity: e.target.value} ) }/> </form>
                        </article>
                    )
                )
            }
            </main>
            <Link to={'/shopingCart/'}>Go to Cart</Link>
        </div>    
        </>
    )
}