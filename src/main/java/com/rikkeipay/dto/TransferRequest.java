package com.rikkeipay.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/**
 * DTO đại diện cho yêu cầu chuyển khoản ngân hàng.
 * Sử dụng BigDecimal cho trường amount để tránh mất mát độ chính xác tiền tệ.
 * Các annotation Validation đảm bảo dữ liệu hợp lệ trước khi xử lý giao dịch.
 */
public record TransferRequest(

    @NotBlank(message = "ID tài khoản nguồn (senderAccountId) không được để trống")
    String senderAccountId,

    @NotBlank(message = "Số tài khoản người nhận (receiverAccountNumber) không được để trống")
    String receiverAccountNumber,

    @NotBlank(message = "Mã ngân hàng nhận (bankCode) không được để trống")
    @Pattern(
        regexp = "^(VCB|TCB|MB|ACB|BIDV|VPB|TPB|SHB|STB|MSB)$",
        message = "Mã ngân hàng phải nằm trong danh sách hợp lệ: VCB, TCB, MB, ACB, BIDV, VPB, TPB, SHB, STB, MSB"
    )
    String bankCode,

    @NotNull(message = "Số tiền chuyển khoản (amount) không được null")
    @DecimalMin(value = "10000", message = "Số tiền chuyển khoản phải lớn hơn hoặc bằng 10,000 VND")
    BigDecimal amount,

    @Size(max = 200, message = "Nội dung chuyển khoản tối đa 200 ký tự")
    String description

) {}
