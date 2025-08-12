package ra.edu.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import ra.edu.repo.CustomerRepository;

public class EmailValidator implements ConstraintValidator<EmailNotExist,String> {
    @Autowired
    private CustomerRepository customerRepository;

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return customerRepository.emailExist(value);
    }
}
