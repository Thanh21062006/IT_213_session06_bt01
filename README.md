# Bài 1: Thiết Kế DTO & Ràng Buộc Dữ Liệu Giao Dịch Chuyển Khoản

**Sinh viên thực hiện:** Đào Trọng Trí (Mã SV: PTIT062)

## 1. Mã Nguồn Java

### `TransferRequest.java` (Record + Bean Validation)
```java
public record TransferRequest(
    @NotBlank(message = "ID tài khoản nguồn không được để trống")
    String senderAccountId,

    @NotBlank(message = "Số tài khoản người nhận không được để trống")
    String receiverAccountNumber,

    @NotBlank(message = "Mã ngân hàng nhận không được để trống")
    @Pattern(regexp = "^(VCB|TCB|MB|ACB|BIDV|VPB|TPB|SHB|STB|MSB)$",
             message = "Mã ngân hàng phải nằm trong danh sách hợp lệ")
    String bankCode,

    @NotNull(message = "Số tiền chuyển khoản không được null")
    @DecimalMin(value = "10000", message = "Số tiền phải >= 10,000 VND")
    BigDecimal amount,

    @Size(max = 200, message = "Nội dung chuyển khoản tối đa 200 ký tự")
    String description
) {}
```

### `TransferResponse.java` (Record)
```java
public record TransferResponse(
    String transactionId,   // Mã giao dịch UUID
    String status,          // SUCCESS hoặc FAILED
    String message          // Thông báo chi tiết
) {}
```

*(Mã nguồn đầy đủ trong thư mục `src/main/java/com/rikkeipay/dto/`)*

## 2. Minh Chứng Chạy Thực Tế (Console Log)

```
======================================================================
  MINH CHỨNG: CƠ CHẾ BEAN VALIDATION TRÊN TransferRequest
======================================================================

>>> TEST 1: Request KHÔNG hợp lệ
    Input: senderAccountId="", receiverAccountNumber="", bankCode="INVALID_BANK", amount=5000
    Số lỗi phát hiện: 4
    ❌ [senderAccountId] ID tài khoản nguồn (senderAccountId) không được để trống
    ❌ [receiverAccountNumber] Số tài khoản người nhận (receiverAccountNumber) không được để trống
    ❌ [bankCode] Mã ngân hàng phải nằm trong danh sách hợp lệ: VCB, TCB, MB, ACB, BIDV, VPB, TPB, SHB, STB, MSB
    ❌ [amount] Số tiền chuyển khoản phải lớn hơn hoặc bằng 10,000 VND

>>> TEST 2: Request HỢP LỆ
    Input: senderAccountId="ACC-001", receiverAccountNumber="987654321", bankCode="VCB", amount=500000
    ✅ Số lỗi: 0 (Validation PASSED - Không có lỗi)

======================================================================
```
