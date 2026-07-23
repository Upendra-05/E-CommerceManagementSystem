package mypackage.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import mypackage.entity.Admin;

public interface AdminRepo extends JpaRepository<Admin, Long> 
{
	Admin findByEmail(String email);
}
