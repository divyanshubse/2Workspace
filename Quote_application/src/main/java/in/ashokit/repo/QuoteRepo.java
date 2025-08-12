package in.ashokit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ashokit.entity.Quote;

public interface QuoteRepo extends JpaRepository<Quote, Long> {

}
