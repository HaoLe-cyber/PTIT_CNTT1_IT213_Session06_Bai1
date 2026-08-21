package com.rikkei.ss6.b1;

import com.rikkei.ss6.b1.dto.TransferRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class TransferValidationTest {

    private static Validator validator;

    @BeforeAll
    static void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    @DisplayName("Valid TransferRequest passes all validations")
    void testValidTransferRequest() {
        TransferRequest request = new TransferRequest(
                "ACC-001",
                "123456789",
                "VCB",
                new BigDecimal("100000"),
                "Chuyen tien hoc phi"
        );
        Set<ConstraintViolation<TransferRequest>> violations = validator.validate(request);
        assertTrue(violations.isEmpty(), "Should have no validation violations");
    }

    @Test
    @DisplayName("TransferRequest with amount less than 10,000 VND fails validation")
    void testAmountLessThanMinimum() {
        TransferRequest request = new TransferRequest(
                "ACC-001",
                "123456789",
                "VCB",
                new BigDecimal("5000"),
                "Chuyen tien"
        );
        Set<ConstraintViolation<TransferRequest>> violations = validator.validate(request);
        assertFalse(violations.isEmpty(), "Should trigger validation error for small amount");
        assertTrue(violations.stream().anyMatch(v -> v.getPropertyPath().toString().equals("amount")));
    }

    @Test
    @DisplayName("TransferRequest with blank fields fails validation")
    void testBlankFieldsValidation() {
        TransferRequest request = new TransferRequest(
                "",
                " ",
                "VCB",
                new BigDecimal("20000"),
                "Chuyen tien"
        );
        Set<ConstraintViolation<TransferRequest>> violations = validator.validate(request);
        assertEquals(2, violations.size(), "Should have 2 blank field violations");
    }
}
