package in.ashokit.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import in.ashokit.entity.Quote;
import in.ashokit.service.QuoteService;

@Controller
public class QuoteController {

    private QuoteService quoteService;

    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    @GetMapping("/load")
    public String loadQuotes() {
        quoteService.fetchAndSaveQuotes();
        return "redirect:/quotes";
    }

    @GetMapping("/quotes")
    public String viewQuotes(Model model) {
        List<Quote> quotes = quoteService.getAllQuotes();
        model.addAttribute("quotes", quotes);
        return "quotes";
    }
}

