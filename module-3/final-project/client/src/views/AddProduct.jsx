import ProductService from "../services/ProductService";
import { useState } from 'react';
import { useNavigate } from "react-router-dom";

export default function AddProduct() {

    const [product, setProduct] = useState({});
    const navigate = useNavigate();

    function submitForm(evt) {
        evt.preventDefault();
        ProductService.addProduct(product).then(
            (response) => {
                if(response.status === 200) {
                    alert('Product Added');
                    navigate('/');
                }
            }
        )
    }

    return (
        <>
            {JSON.stringify(product)}
            <h1>New Product Form</h1>

            <form onSubmit={submitForm}>
                Sku: <input type='text' onChange={ (e) => setProduct( {...product, product_sku: e.target.value} ) }/><br/><br/>

                Name: <input type='text' onChange={ (e) => setProduct( {...product, ame: e.target.value} ) }/><br/><br/>

                Description: <input type='text' onChange={ (e) => setProduct( {...product, description: e.target.value} ) }/><br/><br/>

                Price: <input type='number' onChange={ (e) => setProduct( {...product, price: e.target.value} ) }/><br/><br/>

                Image: <input type='text' onChange={ (e) => setProduct( {...product, image_name: e.target.value} ) }/><br/><br/>

                <button type='submit'>Save Product</button>
            </form>
        </>
    )
}