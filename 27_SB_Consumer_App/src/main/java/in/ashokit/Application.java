package in.ashokit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import in.ashokit.bindings.Quote;
import reactor.core.publisher.Mono;

@SpringBootApplication
public class Application {

	private static String block;

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);

		// getQuote();
		//getRandomQuote1();
		//getRandomQuote2();
		//getRandomQuote3();
	}

	public static void getRandomQuote1() {
		String url = "https://dummyjson.com/quotes/random";
		WebClient webClient = WebClient.create();
		Mono<String> bodyToMono = webClient.get()
										   .uri(url)
										   .retrieve()
										   .bodyToMono(String.class);
		String block = bodyToMono.block();
		System.out.println(block);

	}

	public static void getRandomQuote2() {
		String url = "https://dummyjson.com/quotes/random";
		WebClient webClient = WebClient.create();
		Mono<Quote> bodyToMono = webClient.get()
										   .uri(url)
										   .retrieve()
										   .bodyToMono(Quote.class);
		Quote block = bodyToMono.block();
		System.out.println(block);

	}
	
	public static void getRandomQuote3() {
		String url = "https://dummyjson.com/quotes/random";
		System.out.println("============= Request Sending ==============");
		WebClient webClient = WebClient.create();
								  webClient.get()
										   .uri(url)
										   .retrieve()
										   .bodyToMono(Quote.class)
										   .subscribe(response -> {
											   handleResponse(response);
										   });
		System.out.println("===============Request sending completed=========");
	}
	
	
	private static void handleResponse(Quote response) {
		System.out.println(response);
		
	}

	public static void getWelcomeMsg() {
		String url = "https://api.restful-api.dev/objects/";
		RestTemplate rt = new RestTemplate();
		ResponseEntity<String> forEntity = rt.getForEntity(url, String.class);
		System.out.println(forEntity.getStatusCode().value());
		System.out.println(forEntity.getBody());
	}

	public static void getQuote() {
		String url = "https://dummyjson.com/quotes/random";
		RestTemplate rt = new RestTemplate();
		ResponseEntity<Quote> forEntity = rt.getForEntity(url, Quote.class);
		System.out.println(forEntity.getStatusCode().value());
		System.out.println(forEntity.getBody());
	}

}
