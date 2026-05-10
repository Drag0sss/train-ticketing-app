package com.example.demo.controller;

import com.example.demo.model.Route;
import com.example.demo.model.Train;
import com.example.demo.repository.IBookingRepository;
import com.example.demo.repository.IRouteRepository;
import com.example.demo.repository.ITrainRepository;
import com.example.demo.service.IAdminService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
public class AdminWebController {

    private final IAdminService adminService;
    private final ITrainRepository trainRepo;
    private final IRouteRepository routeRepo;
    private final IBookingRepository  bookingRepo;

    public AdminWebController(IAdminService adminService, ITrainRepository trainRepo, IRouteRepository routeRepo, IBookingRepository bookingRepo) {
        this.adminService = adminService;
        this.trainRepo = trainRepo;
        this.routeRepo = routeRepo;
        this.bookingRepo = bookingRepo;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("trains", trainRepo.findAll());
        return "admin/dashboard";
    }

    @GetMapping("/train/add")
    public String showAddTrainForm(Model model) {
        model.addAttribute("routes", routeRepo.findAll());
        return "admin/add-train";
    }

    @PostMapping("/train/save")
    public String saveTrain(@RequestParam String trainId,
                            @RequestParam String routeId,
                            @RequestParam int totalSeats) {
        try {
            System.out.println(">>> Saving train: " + trainId + " for route: " + routeId);

            Route route = routeRepo.findById(routeId)
                    .orElseThrow(() -> new RuntimeException("Route ID " + routeId + " not found!"));

            adminService.addTrain(new Train(trainId, route, totalSeats));

            return "redirect:/admin/dashboard";
        } catch (Exception e) {
            System.err.println(">>> Error saving train: " + e.getMessage());
            e.printStackTrace();
            return "redirect:/admin/train/add?error=true";
        }
    }
    @PostMapping("/delay")
    public String toggleDelay(@RequestParam String trainId, @RequestParam boolean delayed) {
        System.out.println(">>> Controller received: ID=" + trainId + " , delayed=" + delayed);
        adminService.markTrainDelay(trainId, delayed);
        return "redirect:/admin/dashboard";
    }

    @GetMapping("/train/bookings/{trainId}")
    public String viewTrainBookings(@PathVariable String trainId, Model model) {
        model.addAttribute("trainId", trainId);
        model.addAttribute("bookings", bookingRepo.findByTrainId(trainId));
        return "admin/train-bookings";
    }

    @PostMapping("/train/delete")
    public String deleteTrain(@RequestParam String trainId) {
        bookingRepo.deleteAllInBatch(bookingRepo.findByTrainId(trainId));
        trainRepo.deleteById(trainId);
        return "redirect:/admin/dashboard";
    }
}