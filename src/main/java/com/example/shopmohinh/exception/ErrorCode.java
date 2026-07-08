package com.example.shopmohinh.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;

@Getter
@AllArgsConstructor
public enum ErrorCode {
    // HỆ THỐNG / LỖI CHUNG
    UNCATEGORIZED_EXCEPTION(9999, "Uncategorized error", HttpStatus.INTERNAL_SERVER_ERROR),
    INVALID_KEY(1001, "Invalid message key", HttpStatus.UNAUTHORIZED),

    // 11xx: XÁC THỰC & PHÂN QUYỀN (AUTH & PERMISSION)
    UNAUTHENTICATED(1101, "Authentication failed", HttpStatus.UNAUTHORIZED), // Đổi sang 401 UNAUTHORIZED chuẩn hơn BAD_REQUEST
    UNAUTHORIZED(1102, "You do not have permission to access this resource", HttpStatus.FORBIDDEN),
    TOKEN_INVALID(1103, "Invalid or expired token", HttpStatus.BAD_REQUEST),
    INVALID_VERIFICATION_CODE(1104, "Invalid verification code", HttpStatus.BAD_REQUEST),
    VERIFICATION_TOKEN_NOT_FOUND(1105, "Verification token not found", HttpStatus.NOT_FOUND),

    // 12xx: TÀI KHOẢN NGƯỜI DÙNG (USER)
    USER_EXISTED(1201, "Username is already taken", HttpStatus.BAD_REQUEST),
    USER_NOT_EXISTED(1202, "User not found", HttpStatus.NOT_FOUND),
    USERNAME_INVALID(1203, "Username must be at least 3 characters", HttpStatus.BAD_REQUEST),
    PASSWORD_INVALID(1204, "Password must be at least 5 characters", HttpStatus.BAD_REQUEST),
    MAIL_UNIQUE(1205, "Email is already in use", HttpStatus.BAD_REQUEST),
    USERNAME_OR_EMAIL_INVALID(1206, "Invalid username or email", HttpStatus.BAD_REQUEST),
    ROLE_NOT_FOUND(1207, "Role not found", HttpStatus.NOT_FOUND),

    // 13xx: VAI TRÒ & QUYỀN (ROLE & PERMISSION)

    // 14xx: DANH MỤC (CATEGORY)
    CATEGORY_NOT_EXISTED(1401, "Category not found", HttpStatus.NOT_FOUND),
    CATEGORY_CODE_REQUIRED(1402, "Category code is required", HttpStatus.BAD_REQUEST),
    CATEGORY_CODE_EXISTED(1403, "Category code is already in use", HttpStatus.BAD_REQUEST),

    // 15xx: SẢN PHẨM (PRODUCT)
    PRODUCT_NOT_FOUND(1501, "Product not found", HttpStatus.NOT_FOUND),
    PRODUCT_CANNOT_BE_EMPTY(1502, "Product details cannot be empty", HttpStatus.BAD_REQUEST),

    // 16xx: GIỎ HÀNG & ĐƠN HÀNG (CART & ORDER)
    CART_NOT_FOUND(1601, "Cart not found", HttpStatus.NOT_FOUND),
    PRODUCT_ALREADY_IN_CART(1602, "This product is already in your shopping cart", HttpStatus.BAD_REQUEST),
    BILL_NOT_FOUND(1603, "Bill not found", HttpStatus.NOT_FOUND),
    INVALID_BILL_STATUS(1604, "Invalid bill status", HttpStatus.BAD_REQUEST),
    BILL_STATUS_TRANSITION_NOT_ALLOWED(1605, "Bill status transition is not allowed", HttpStatus.BAD_REQUEST),
    BILL_NOT_OWNER(1606, "You are not the owner of this bill", HttpStatus.FORBIDDEN),
    OUT_OF_STOCK(1607, "Product is out of stock", HttpStatus.BAD_REQUEST),
    PAYMENT_METHOD_CANNOT_BE_EMPTY(1608, "Payment method cannot be empty", HttpStatus.BAD_REQUEST),
    INVALID_PAYMENT_METHOD(1609, "Invalid payment method", HttpStatus.BAD_REQUEST),

    // 17xx: FILE & TIỆN ÍCH (FILES & UTILS)
    INVALID_FILE_TYPE(1702, "Invalid file type", HttpStatus.BAD_REQUEST),
    FILE_UPLOAD_FAILED(1703, "File upload failed", HttpStatus.INTERNAL_SERVER_ERROR),
    EMAIL_SENDING_FAILED(1704, "Failed to send email", HttpStatus.INTERNAL_SERVER_ERROR),

    // OTHER
    MATERIAL_NOT_EXISTED(1599, "Material not found", HttpStatus.NOT_FOUND),
    SIZE_NOT_EXISTED(1598, "Size not found", HttpStatus.NOT_FOUND)
    ;

    private final int code;
    private final String message;
    private final HttpStatusCode statusCode;
}
