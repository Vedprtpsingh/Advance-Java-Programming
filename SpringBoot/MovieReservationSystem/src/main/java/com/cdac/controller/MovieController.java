package com.cdac.controller;

import com.cdac.entity.*;
import com.cdac.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class MovieController {

    @Autowired
    MovieRepository movieRepo;

    @Autowired
    BookingRepository bookingRepo;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("movies", movieRepo.findAll());
        return "home";
    }

    @GetMapping("/book")
    public String book(Model model) {
        model.addAttribute("booking", new Booking());
        model.addAttribute("movies", movieRepo.findAll());
        return "booking";
    }

    @PostMapping("/saveBooking")
    public String save(@ModelAttribute Booking b, Model model) {
        Movie m = movieRepo.findById(b.getMovieId()).orElse(null);
        if (m != null) {
            b.setTotalAmount(b.getNoOfTickets() * m.getTicketPrice());
        }
        bookingRepo.save(b);
        model.addAttribute("msg", "Booking Successful");
        return "success";
    }

    @GetMapping("/booked")
    public String booked(Model model) {
        model.addAttribute("bookings", bookingRepo.findAll());
        return "bookedtickets";
    }

    @GetMapping("/cancel/{id}")
    public String cancel(@PathVariable int id) {
        bookingRepo.deleteById(id);
        return "redirect:/booked";
    }
}
