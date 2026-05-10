package com.example.demo.controller;

import com.example.demo.model.Train;
import com.example.demo.service.IBookingService;
import com.example.demo.service.ISearchService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class UserWebController {
    private final ISearchService searchService;
    private final IBookingService bookingService;

    public UserWebController(ISearchService searchService, IBookingService bookingService) {
        this.searchService = searchService;
        this.bookingService = bookingService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("message", "Siemens Rail Ticketing System");
        return "user/index";
    }

    @GetMapping("/search")
    public String search(@RequestParam String from, @RequestParam String to, Model model) {
        List<Train> directTrains = searchService.findDirectTrains(from, to);

        if (directTrains.isEmpty()) {
            String connectionInfo = searchService.findConnectingTrains(from, to);
            if (connectionInfo != null && connectionInfo.contains("|")) {
                String[] parts = connectionInfo.split("\\|");
                model.addAttribute("transferCity", parts[0]);
                model.addAttribute("firstTrain", parts[1]);
                model.addAttribute("secondTrain", parts[2]);
                model.addAttribute("hasTransfer", true);
            }
        }

        model.addAttribute("trains", directTrains);
        model.addAttribute("from", from);
        model.addAttribute("to", to);
        return "user/search-results";
    }

    @GetMapping("/book/{trainId}")
    public String showBookingForm(@PathVariable String trainId,
                                  @RequestParam String from,
                                  @RequestParam String to, Model model) {
        model.addAttribute("trainId", trainId);
        model.addAttribute("from", from);
        model.addAttribute("to", to);
        return "user/booking-form";
    }

    @PostMapping("/book/confirm")
    public String confirmBooking(@RequestParam String email,
                                 @RequestParam String trainId,
                                 @RequestParam int seats,
                                 @RequestParam String from,
                                 @RequestParam String to) {
        try {
            bookingService.reserveTickets(email, trainId, seats, from, to);
            return "redirect:/user/success";
        } catch (Exception e) {
            return "redirect:/user/error?msg=" + e.getMessage();
        }
    }

    @GetMapping("/user/success")
    public String successPage() { return "user/book-success"; }

    @GetMapping("/user/error")
    public String errorPage(@RequestParam(required = false) String msg, Model model) {
        model.addAttribute("errorMessage", msg != null ? msg : "An unknown error occurred.");
        return "user/book-error";
    }
}