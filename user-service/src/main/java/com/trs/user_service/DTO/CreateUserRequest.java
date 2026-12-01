package com.trs.user_service.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateUserRequest {

    @NotBlank(message = "Name is Required")
    private String name;
    @NotBlank(message = "email is Required")
    @Email(message = "Invalid Email Formate")
    private String email;
    @NotBlank(message = "phone is Required")
    private String phone;
    @NotBlank(message = "password is Required")
    @Size(min = 6,message = "Password must be atleast 6 character")
    private String password;

}
