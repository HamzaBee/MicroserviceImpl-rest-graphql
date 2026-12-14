package ma.enset.bankaccountservice.repositories;

import ma.enset.bankaccountservice.entities.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;

@RepositoryRestResource
@Repository

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
}
