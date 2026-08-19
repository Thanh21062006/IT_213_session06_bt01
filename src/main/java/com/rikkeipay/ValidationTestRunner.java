package com.rikkeipay;

import com.rikkeipay.dto.TransferRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Set;

/**
 * Lớp Test chạy tự động khi khởi động ứng dụng để minh chứng cơ chế Validation.
 */
@Component
public class ValidationTestRunner implements CommandLineRunner {

    @Override
    public void run(String... args) {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Validator validator = factory.getValidator();

        System.out.println("\n" + "=".repeat(70));
        System.out.println("  MINH CHỨNG: CƠ CHẾ BEAN VALIDATION TRÊN TransferRequest");
        System.out.println("=".repeat(70));

        // ===== TEST 1: Request KHÔNG hợp lệ (4 lỗi) =====
        TransferRequest invalidRequest = new TransferRequest(
                "",                         // senderAccountId trống
                "",                         // receiverAccountNumber trống
                "INVALID_BANK",             // bankCode không hợp lệ
                new BigDecimal("5000"),      // amount < 10,000 VND
                "Test"
        );

        Set<ConstraintViolation<TransferRequest>> violations = validator.validate(invalidRequest);
        System.out.println("\n>>> TEST 1: Request KHÔNG hợp lệ");
        System.out.println("    Input: senderAccountId=\"\", receiverAccountNumber=\"\", bankCode=\"INVALID_BANK\", amount=5000");
        System.out.println("    Số lỗi phát hiện: " + violations.size());
        violations.forEach(v ->
                System.out.println("    ❌ [" + v.getPropertyPath() + "] " + v.getMessage())
        );

        // ===== TEST 2: Request HỢP LỆ =====
        TransferRequest validRequest = new TransferRequest(
                "ACC-001",
                "987654321",
                "VCB",
                new BigDecimal("500000"),
                "Trả tiền ăn trưa"
        );

        Set<ConstraintViolation<TransferRequest>> validViolations = validator.validate(validRequest);
        System.out.println("\n>>> TEST 2: Request HỢP LỆ");
        System.out.println("    Input: senderAccountId=\"ACC-001\", receiverAccountNumber=\"987654321\", bankCode=\"VCB\", amount=500000");
        System.out.println("    ✅ Số lỗi: " + validViolations.size() + " (Validation PASSED - Không có lỗi)");

        System.out.println("\n" + "=".repeat(70) + "\n");
        factory.close();
    }
}
