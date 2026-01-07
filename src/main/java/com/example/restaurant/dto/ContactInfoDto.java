package com.example.restaurant.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ContactInfoDto {

    private Long id;

    @NotBlank(message = "contact.name.required")
    private String name;

    @NotBlank(message = "contact.email.required")
    @Email(message = "contact.email.invalid")
    private String email;

    @NotBlank(message = "contact.subject.required")
    private String subject;

    @NotBlank(message = "contact.message.required")
    private String message;

    private Long userId; // optional
}
