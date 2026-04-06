package com.smartcontacts.smartcontacts.controllers.forms;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

// @Getter
// @Setter
// @NoArgsConstructor
// @AllArgsConstructor
// @Builder
// @ToString
// public class UserForm {

//     @NotBlank(message = "Username is required")
//     @Size(min = 3, message = "Minimum 3 characters required")
//     private String name;

//     @Email(message = "Invalid Email Address")
//     @NotBlank(message = "Email is required")
//     private String email;

//     @NotBlank(message = "Password is required")
//     @Size(min = 6, message = "Minimum 6 characters required")
//     private String password;

//     @NotBlank(message = "About is required")
//     private String about;

//     @Pattern(
//         regexp = "^[0-9]{10}$",
//         message = "Phone number must be 10 digits"
//     )
//     private String phoneNumber;
// }

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class UserForm {

    @NotBlank(message = "Username is required")
    @Size(min = 3, message = "Minimum 3 characters required")
    private String name;

    @Email(message = "Invalid Email Address")
    @NotBlank(message = "Email is required")
    @Size(max = 100)
    private String email;

    @NotBlank(message = "Password is required")
    @Pattern(
        regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d@#$%^&+=]{6,}$",
        message = "Password must contain at least 6 characters, including letters and numbers"
    )
    private String password;

    @NotBlank(message = "About is required")
    @Size(max = 500, message = "About cannot exceed 500 characters")
    private String about;

    @NotBlank(message = "Phone number is required")
    @Pattern(
        regexp = "^[0-9]{10}$",
        message = "Phone number must be 10 digits"
    )
    private String phoneNumber;
}