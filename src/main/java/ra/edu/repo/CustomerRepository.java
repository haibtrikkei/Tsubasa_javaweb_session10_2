package ra.edu.repo;

import ra.edu.model.dto.LoginDTO;
import ra.edu.model.entity.Customer;

import java.util.List;

public interface CustomerRepository {
    boolean registerCustomer(Customer customer);
    Customer loginCustomer(LoginDTO loginDTO);
    List<Customer> getAllCustomers();
    boolean emailExist(String email);
}
