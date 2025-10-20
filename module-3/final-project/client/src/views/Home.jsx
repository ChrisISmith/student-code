import ProductService from '../services/ProductService';
import { useEffect, useState, useContext } from 'react';
import { Link } from 'react-router-dom';
import styles from './Home.module.css';
import { UserContext } from '../context/UserContext';
import CartItemService from '../services/CartItemService';


export default function Home() {

    const [products, setProducts] = useState([]);
    const [searchTerm, setSearchTerm] = useState('');
    const { user } = useContext(UserContext);

    useEffect(
        () => getProducts(),
        [])

    function getProducts() {

        ProductService.getAllProducts().then(
            (response) => {
                setProducts(response.data);
            }
        )
    }

    function addCartItems( cartItem) {
        
        console.log(cartItem)

        const cartItemObject = {
            userId : user.id,
            productId : cartItem.productId,
            productPrice : cartItem.price,
            quantity : parseInt(cartItem.quantity)
        }

        console.log(cartItemObject)



        // evt.preventDefault();
        CartItemService.addCartItem(cartItemObject).then(
            (response) => {
                if(response.status === 200) {
                    alert('Item Added');
                }
            }
        )
    }

    function handleSearch(e) {
        setSearchTerm(e.target.value);
    }

    function filterProducts() {
        return products.filter((product) =>
            product.name.toLowerCase().includes(searchTerm.toLowerCase()) ||
            product.sku.toLowerCase().includes(searchTerm.toLowerCase())
        );
    }


    // {"id":2,"username":"admin","name":"Jill O'Lantern","address":null,"city":"Beverly Hills","stateCode":"CA","authorities":[{"name":"ROLE_ADMIN"}],"zip":"90210","authoritiesString":"ROLE_ADMIN"}

    return (
        <>
        
        <div className={styles.background}>
            <h1>Geeky Products For Sale</h1>
            <div className={styles.searchContainer}>
                <input
                    type="text"
                    placeholder="Search by Name or SKU"
                    value={searchTerm}
                    onChange={handleSearch}
                />
            </div>
            <main className={styles.cards}>
            {
                products.map(
                    (product) => (
                        <article key={product.productId} className={styles.productInfo}>
                            <div className={styles.name}>{product.name}</div>
                            <div className={styles.description}>{product.description}</div>
                            {/* // Description.style.display = 'none'; // Hide the description initially// */}
                            <div className={styles.image}>{ (product.imageName) }</div>
                            <img src={'img/' + product.imageName} className={styles.image}/>
                            {
                                user && user.authorities[0].name === 'ROLE_ADMIN' ?
                                <><Link to={'/product/' + product.productId}>Edit or View Details</Link></>
                                :
                                <></>
                            }
                            { 
                                user && user.authorities[0].name === 'ROLE_USER' ?
                                <><form className={styles.quantity}>Qty:<input type='number' onChange={  (e) => product.quantity = e.target.value }/> </form><button onClick={ () => addCartItems(product ) }>Save</button></>
                                :
                                <></>
                            }
                        </article>
                    )
                )
            
            }
                
                <Link to={'/shopingCart/'}>Go to Cart</Link>
            </main>
        </div>    
        </>
    )
}