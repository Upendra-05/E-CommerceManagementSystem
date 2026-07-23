package mypackage.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import mypackage.entity.Category;

public interface CategoryRepo extends JpaRepository<Category, Long> 
{

}
