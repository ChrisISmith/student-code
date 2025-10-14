import { useParams } from "react-router-dom"

export default function PetDetail() {

    const {id} = useParams();

    return (
        <>
            <h1>Pet detail for {id}</h1>
        </>
    )
}