package com.trunghieu.demo.Exception;

import lombok.Getter;

@Getter

public enum ErrorCode {
    USERNAME_VALIDATION(101, "username phải trên 8 kí tự"),
    EMAIL_VALIDATION(103, "Không đúng định dạng email"),
    UNDEFINED_EXCEPTION(999, "Lỗi không xác định"),
    EXXEEDS_THE_QUANTITY_EXCEPTION(500, "Vượt quá số lượng được mua"),
    NOT_EXIT_EXCEPTION(404, "Không tìm thấy")
    ;
    int code;
    String messagge;

    ErrorCode(int code, String messagge) {
        this.code = code;
        this.messagge = messagge;
    }
}
