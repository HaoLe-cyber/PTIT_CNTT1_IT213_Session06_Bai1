package com.rikkei.ss6.b1.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;

/**
 * Record DTO biểu diễn Yêu cầu chuyển khoản ngân hàng
 * Chứa các ràng buộc dữ liệu đầu vào sử dụng Jakarta Bean Validation
 */
public record TransferRequest(
    @NotBlank(message = "Tài khoản gửi không được để trống (senderAccountId mandatory)")
    String senderAccountId,

    @NotBlank(message = "Tài khoản nhận không được để trống (receiverAccountNumber mandatory)")
    String receiverAccountNumber,

    @NotBlank(message = "Mã ngân hàng không được để trống (bankCode mandatory)")
    @Pattern(regexp = "^[A-Za-z0-9]{2,10}$", message = "Mã ngân hàng không hợp lệ (ví dụ: VCB, TCB, MB, VPB)")
    String bankCode,

    @NotNull(message = "Số tiền chuyển không được để trống")
    @DecimalMin(value = "10000.00", message = "Số tiền chuyển tối thiểu phải từ 10,000 VND trở lên")
    BigDecimal amount,

    String description
) {}
