package com.bookstore.ex07_ss03.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalStateException.class)
    public String handleIllegalStateException(IllegalStateException ex, Model model) {
        if (ex.getMessage() != null && ex.getMessage().contains("exceeds maximum size")) {
            model.addAttribute("errorMessage", "File quá lớn. Kích thước file vượt quá giới hạn 10MB cho phép.");
            return "combo_error";
        }

        // Nếu không phải lỗi vượt quá kích thước, in ra lỗi mặc định hoặc ném lại
        model.addAttribute("errorMessage", "Đã xảy ra lỗi: " + ex.getMessage());
        return "combo_error";
    }
}
