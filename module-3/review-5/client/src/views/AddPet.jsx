import PetService from '../services/PetService';
import { useState } from 'react';
import { useNavigate } from 'react-router-dom';

export default function AddPet() {

    const [pet, setPet] = useState({});
    const navigate = useNavigate();

    function submitForm(evt) {
        evt.preventDefault();
        PetService.addPet(pet).then(
            (response) => {
                if(response.status === 200) {
                    alert('Pet Added');
                    navigate('/');
                }
            }
        )
    }

    return (
        <>
            {JSON.stringify(pet)}
            <h1>Register Pet Form</h1>

            <form onSubmit={submitForm}>
                Name: <input type='text' onChange={ (e) => setPet( {...pet, name: e.target.value} ) }/><br/><br/>

                Weight: <input type='number' onChange={ (e) => setPet( {...pet, weight: e.target.value} ) }/><br/><br/>

                Species:
                <select onChange={ (e) => setPet( {...pet, species: e.target.value} ) }>
                    <option value='dog'>Dog</option>
                    <option value='cat'>Cat</option>
                    <option value='lizard'>Lizards</option>
                </select>
                <br/><br/>
                Trained?
                <input type='radio' name='paperTrained' value='true' onChange={ (e) => setPet( {...pet, paperTrained: e.target.value} ) }/>Yes
                <input type='radio' name='paperTrained' value='false' onChange={ (e) => setPet( {...pet, paperTrained: e.target.value} ) }/>No
                <br/><br/>
                <button type='submit'>Save Pet</button>
            </form>
        </>
    )
}