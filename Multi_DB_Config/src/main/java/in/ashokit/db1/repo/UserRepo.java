package in.ashokit.db1.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ashokit.db1.entity.User;

public interface UserRepo extends JpaRepository<User,Integer>{

}
