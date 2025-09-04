package com.nithin.blog_application.Payloads;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class ApiResponse1 {
    private String message;
    private boolean success;
    public ApiResponse1(String message, boolean success) {
        this.message = message;
        this.success = success;

}
}
