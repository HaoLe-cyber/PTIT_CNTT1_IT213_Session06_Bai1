package com.rikkei.ss6.b1.dto;

/**
 * Record DTO biểu diễn Kết quả phản hồi của giao dịch chuyển khoản
 */
public record TransferResponse(
    String transactionId,
    String status,
    String message
) {}
