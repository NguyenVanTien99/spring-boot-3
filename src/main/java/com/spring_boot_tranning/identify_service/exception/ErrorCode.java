package com.spring_boot_tranning.identify_service.exception;

public enum ErrorCode {
    UNCATEGORIZED_EXCEPTION(9999, "Uncategorized exception"),
    INVALID_KEY(1000, "Invalid key"),
    USER_EXISTED(1001, "User existed"),
    USER_NAME_INVALID(1002, "Username must be at least 3 character"),
    PASSWORD_INVALID(1003, "Password must be at least 8 character"),
    ;

    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    private int code;
    private String message;

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }


}
