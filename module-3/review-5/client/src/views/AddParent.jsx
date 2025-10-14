import { useState } from 'react';
import {useNavigate} from 'react-router-dom';
import PetService from '../services/PetService';

export default function AddParent() {

    const [parent, setParent] = useState({});
    const navigate = useNavigate();

    function submitForm(evt) {
        evt.preventDefault();
        PetService.addParent(parent).then(
            (response) => {
                if(response.status === 200) {
                    alert('pawrent added');
                    navigate('/');
                }
            }
        )
    }

    return (
        <>
            <h1>Add Pawrent</h1>
            <form onSubmit={submitForm}>
                Name: <input type='text' onChange={ (e) => setParent( {...parent, name: e.target.value}) }/>
                <button type='submit'>Save Pawrent</button>
            </form>
        </>
    )
}