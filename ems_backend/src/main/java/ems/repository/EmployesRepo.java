package ems.repository;

import ems.entities.Employees;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployesRepo extends JpaRepository<Employees ,Long> {
}
