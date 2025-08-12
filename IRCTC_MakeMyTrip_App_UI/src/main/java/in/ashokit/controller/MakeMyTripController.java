package in.ashokit.controller;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.client.RestTemplate;

import in.ashokit.model.Passenger;
import in.ashokit.model.Ticket;

@Controller
public class MakeMyTripController {

    @Autowired
    private RestTemplate restTemplate;

    private static final String API_URL = "http://localhost:8081/api/irctc";

    @GetMapping("/")
    public String showPassengerForm(Model model) {
        model.addAttribute("passenger", new Passenger());
        return "passenger";
    }

    @PostMapping("/submitPassenger")
    public String submitPassenger(@ModelAttribute Passenger passenger, Model model) {
        Ticket ticket = restTemplate.postForObject(API_URL + "/book", passenger, Ticket.class);
        model.addAttribute("ticket", ticket);
        return "ticketDetails";
    }

    @GetMapping("/tickets")
    public String showTickets(Model model) {
        ResponseEntity<Ticket[]> response = restTemplate.getForEntity(API_URL + "/tickets", Ticket[].class);
        model.addAttribute("tickets", Arrays.asList(response.getBody()));
        return "ticketDetails";
    }
}
