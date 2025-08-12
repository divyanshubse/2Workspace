package in.ashokit.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import in.ashokit.entity.Quote;
import in.ashokit.repo.QuoteRepo;

@Service
public class QuoteService {

	private QuoteRepo quoteRepo;

	public QuoteService(QuoteRepo quoteRepo) {
		this.quoteRepo = quoteRepo;
	}

	public List<Quote> fetchAndSaveQuotes() {
		WebClient webClient = WebClient.create();
		var response = webClient.get().uri("https://dummyjson.com/quotes").retrieve()
				.bodyToMono(QuoteListResponse.class).block();

		List<Quote> quotes = response.getQuotes();
		return quoteRepo.saveAll(quotes);
	}

	public List<Quote> getAllQuotes() {
		return quoteRepo.findAll();
	}

	// DTO wrapper
	public static class QuoteListResponse {
		private List<Quote> quotes;

		public List<Quote> getQuotes() {
			return quotes;
		}

		public void setQuotes(List<Quote> quotes) {
			this.quotes = quotes;
		}
	}
}
