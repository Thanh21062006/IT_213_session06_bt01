package com.rikkeipay.dto;

/**
 * DTO đại diện cho kết quả giao dịch chuyển khoản từ Core Banking.
 */
public record TransferResponse(
    String transactionId,   // Mã giao dịch duy nhất (UUID)
    String status,          // SUCCESS hoặc FAILED
    String message          // Thông báo chi tiết
) {}
