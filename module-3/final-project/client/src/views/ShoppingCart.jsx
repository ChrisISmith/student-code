import { useEffect, useState, useContext } from 'react';
import styles from './ShoppingCart.module.css';
import CartItemService from '../services/CartItemService';


export default function ShoppingCart() {

    const [cartItems, setCartItems] = useState([]);

    const [subTotal, setSubTotal] = useState(0);
    const [total, setTotal] = useState(0);
    
    useEffect(() => {
        // fetch all cartItems for current user
        const fetchCartItems = async () => {
            const response = await CartItemService.getCartItems(userId);
            setCartItems(response.data);
            calculateTotals(response.data);
        };

        fetchCartItems();
    }, [userId]);

    const calculateTotals = (items) => {
        let subtotal = 0;
        items.foreach((item) => {
            subtotal += item.price * item.quantity;
        });
        setSubTotal(subtotal);
        setTotal(subtotal);
    };

    const removeItem = async (cartItemId) => {
        // Remove the row with the given cartItemId from the cartItems array
        await CartItemService.removeItem(cartItemId);
        setCartItems(cartItems.filter((item) => item.cartItemId !== cartItemId));
        // update the total after a removal 
        calculateTotals(cartItems.filter((item) => item.cartItemId !== cartItemId));
    };

    

    const { user } = useContext(UserContext);

    const emptyCart = async () => {
        await CartItemService.emptyCart(userId);
        setCartItems([]);
        setSubTotal(0);
        setTotal(0);

      };


    return (
        <>
            <div className={styles.background}>
            <h1>Shopping Cart</h1>
            <main className={styles.cards}>
                <table>
                    <thead>
                        <tr>
                            <th>User Id</th>
                            <th>Product</th>
                            <th>Price</th>
                            <th>Quantity</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        {cartItems.map((item) => (
                            <tr key={item.cartItemId}>
                                <td className={styles.user}>{item.userId}</td>
                                <td className={styles.name}>{item.name}</td>
                                <td className={styles.price}>{item.price}</td>
                                <td className={styles.qty}>{item.quantity}</td>
                                <td>
                                    <button onClick={() => handleRemoveRow(item.cartItemId)}>Remove</button>
                                </td>
                            </tr>
                        ))}
                    </tbody>
                </table>  
                <div>
                <p>Total: {total.toFixed(2)}</p>
                <button onClick={() => emptyCart(cartItems[0].userId)}>Empty Cart</button>
                </div>          
            </main>                
            </div>
        </>   
    )            












}