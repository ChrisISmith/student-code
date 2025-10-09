package com.techelevator.controller;

import com.techelevator.dao.PetDAO;
import com.techelevator.model.Pet;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class AppController {

    @Autowired
    private PetDAO petDAO;
    // same as using a constructor

    @RequestMapping(path="/pets", method= RequestMethod.GET)
    public List<Pet> getAllPets() {
        return petDAO.getPets();
    }

    @RequestMapping(path="/pet/{id}", method=RequestMethod.GET)
    public Pet getPet(@PathVariable int id) {
        return petDAO.getPet(id);
    }

    @RequestMapping(path="/add-pet", method=RequestMethod.POST)
    public Pet addPet(@RequestBody Pet pet) {
        return petDAO.savePet(pet);
    }

    @RequestMapping(path="/update-pet", method=RequestMethod.PUT)
    public Pet updatePet(@RequestBody Pet pet) {
        return petDAO.updatePet(pet);
    }

}
