import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';
import PetService from '../services/PetService';

export default function Adopt() {

    cont [Parents, setParents] = useState([]);
    const [pets, setPets] = useState([]);

    const[selectedPetId, setSelectedPetId] = useState(0)
    const[selectedParentId, setSelectedParentId] = useState(0);

    const navigate = useNavigate();

    useEffect(
        () => loadData(),
        []
    )

    function loadData() {

        PetService.getAllPets().then(
            (response) => {
                setPets(response.data);
            }
        )

        PetService.getAllParents().then(
            (response) => {
                setParents(response.data);
            }
        )
    }

    function adopt(evt) {
        evt.preventDefault();

        const adoptionData = {
            parentId : selectParentId,
            petId : selectPetId
        }

        PetService.adopt(adoptionData).then(
            (response.status === 200) {
                alert('Pet Adopted');
                navigate
            }
        )

    }

    return (
        <>
            <h1>Adopt</h1>
            <form onSubmit={adopt}>
                Pet:
                <select onChange={ (e) => SsetSelectedPetId(e.target.value) }>
                    <option value=''>--Select Pet --</option>
                    {
                        pets.map(
                            (pet) => (
                                <option key={pet.id} value={pet.id}>{pet.name}</option>
                            )
                        )
                    }
                </select>

                Parent:
                <select onChange={ (e) => SsetSelectedParentId(e.target.value) }>
                    <option value=''>--Select Parent --</option>
                    {
                        parents.map(
                            (parent) => (
                                <option key={parent.id} value={parent.id}>{parent.name}</option>
                            )
                        )
                    }
                </select>

                <button type='submit'>Adopt!</button>
            </form>
        </>
    )
}