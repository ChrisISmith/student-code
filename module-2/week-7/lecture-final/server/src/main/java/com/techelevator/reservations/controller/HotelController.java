package com.techelevator.reservations.controller;

import com.techelevator.reservations.dao.HotelDao;
import com.techelevator.reservations.dao.MemoryHotelDao;
import com.techelevator.reservations.dao.MemoryReservationDao;
import com.techelevator.reservations.dao.ReservationDao;
import com.techelevator.reservations.exception.DaoException;
import com.techelevator.reservations.model.Hotel;
import com.techelevator.reservations.model.Reservation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class HotelController {
    private final HotelDao hotelDao;
    private final ReservationDao reservationDao;

    public HotelController(HotelDao hotelDao, ReservationDao reservationDao) {
        this.hotelDao = hotelDao;
        this.reservationDao = reservationDao;
    }

    // GET http://localhost:8080/hotels
    // GET http://localhost:8080/hotels?state=PA
    // GET http://localhost:8080/hotels?city=Pittsburgh
    // GET http://localhost:8080/hotels?state=PA&city=Pittsburgh
//    @RequestMapping(path = "/hotels", method = RequestMethod.GET)
    @GetMapping("/hotels")
    public List<Hotel> getHotels(@RequestParam(required = false) String state,
                                 @RequestParam(required = false) String city) {
        return hotelDao.getHotelsByStateAndCity(state, city);
    }


    // GET http://localhost:8080/hotels/5
    @GetMapping("/hotels/{hotelId}")
    public Hotel getHotelById(@PathVariable int hotelId) {
        Hotel hotel = hotelDao.getHotelById(hotelId);

        if (hotel == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Hotel with id, " + hotelId + ", does not exist");
        }

        return hotel;
    }


    // POST http://localhost:8080/hotels
    @RequestMapping(path = "/hotels", method = RequestMethod.POST)
    public Hotel createHotel(Hotel hotelToCreate) {
        return null;
    }

    @GetMapping("/reservations")
    public List<Reservation> getAllReservations() {
        return reservationDao.getReservations();
    }

    @GetMapping("/reservations/{reservationId}")
    public Reservation getReservationById(@PathVariable int reservationId) {
        return reservationDao.getReservationById(reservationId);
    }

    @GetMapping("/hotels/{hotelId}/reservations")
    public List<Reservation> getReservationsForHotel(@PathVariable int hotelId) {
        return reservationDao.getReservationsByHotel(hotelId);
    }

    @PostMapping("/reservations")
    @ResponseStatus(HttpStatus.CREATED)
    public Reservation createReservation(@Valid @RequestBody Reservation reservationToCreate) {
        return reservationDao.createReservation(reservationToCreate);
    }

    @PutMapping("/reservations/{reservationId}")
    public Reservation updateReservation(@PathVariable int reservationId, @Valid @RequestBody Reservation reservationToUpdate) {
        reservationToUpdate.setId(reservationId);

        try {
            return reservationDao.updateReservation(reservationToUpdate);
        } catch (DaoException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Reservation with id, " + reservationId + ", was not found");
        }
    }

    @DeleteMapping("/reservations/{reservationId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteReservation(@PathVariable int reservationId) {
        reservationDao.deleteReservationById(reservationId);
    }

}
