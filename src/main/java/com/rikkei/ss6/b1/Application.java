package com.rikkei.ss6.b1;

import com.rikkei.ss6.b1.dto.TransferRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;
import java.util.Set;

@SpringBootApplication
public class Application implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=================================================");
        System.out.println("   DEMO JAKARTA BEAN VALIDATION - BÀI 1 (b1)");
        System.out.println("=================================================");

        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();

        // 1. Valid Request Test
        TransferRequest validRequest = new TransferRequest(
                "ACC-1001",
                "987654321",
                "VCB",
                new BigDecimal("500000"),
                "Chuyen tien mua hang"
        );
        Set<ConstraintViolation<TransferRequest>> violationsValid = validator.validate(validRequest);
        System.out.println("1. Testing VALID TransferRequest:");
        if (violationsValid.isEmpty()) {
            System.out.println("   -> SUCCESS: TransferRequest is completely VALID!");
        } else {
            violationsValid.forEach(v -> System.out.println("   - Error: " + v.getMessage()));
        }

        // 2. Invalid Request Test (Blank Sender, Blank Receiver, Bank code invalid, Amount < 10000)
        System.out.println("\n2. Testing INVALID TransferRequest (Amount < 10,000 VND, blank fields):");
        TransferRequest invalidRequest = new TransferRequest(
                "",
                "",
                "#INVALID#",
                new BigDecimal("5000"),
                "Thanh toan"
        );
        Set<ConstraintViolation<TransferRequest>> violationsInvalid = validator.validate(invalidRequest);
        System.out.println("   -> STOPPED BY BEAN VALIDATION! Found " + violationsInvalid.size() + " validation errors:");
        for (ConstraintViolation<TransferRequest> violation : violationsInvalid) {
            System.out.println("      * Field [" + violation.getPropertyPath() + "]: " + violation.getMessage());
        }
        System.out.println("=================================================");
    }
}
