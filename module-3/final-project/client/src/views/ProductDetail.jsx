import { useParams, useNavigate } from "react-router-dom";
import {useEffect, useState} from 'react';
import ProductService from "../services/ProductService";

export default function ProductDetail() {

    const {productId} = useParams();
    const [product, setProduct] = useState({});
    const navigate = useNavigate();

    useEffect( () => getProduct(),
    []
    )

    function getProduct() {
        ProductService.getProduct(productId).then(
            (response) => {
                setProduct(response.data);
            }
        )
    }

    function updateProduct(evt) {
        evt.preventDefault();
        ProductService.updateProduct(product).then(
            (response) => {
                if(response.status === 200) {
                    alert('Product updated')
                    navigate('/');
                }
            }
        )
    }

    return (
        <>
            <h1>Product Details for {productId}</h1>
            { JSON.stringify(product) }
            <form onSubmit={updateProduct}>
                
                Description:
                <input 
                value={ product?.description?? ''}
                onChange= { (e) => setPet( {...product, description: e.target.value} ) }
                type='text'/><br/><br/>

                Price:
                <input 
                value={ product?.price?? ''}
                onChange= { (e) => setPet( {...product, price: e.target.value} ) }
                type='number'/><br/><br/>
                
                Image Name:
                <input 
                value={ product?.imageName?? ''}
                onChange= { (e) => setPet( {...product, imageName: e.target.value} ) }
                type='text'/><br/><br/>

                <button type='submit'>Save</button>

            </form>
        </>
    )
}