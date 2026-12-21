package com.example.eventsystem.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@AllArgsConstructor
@Data
public class Event {

    @NotEmpty(message = "cannot be null")
    @Size(min =3 , message = "lenght must be more than 2")
    private String id;

    @NotEmpty(message = "cannot be null")
    @Size (min = 16, message = "lenght must be more than 16 ")
    private String description;

    @NotNull(message = "cannot be null")
    @Min(value = 26, message = "Capacity must be more than 25")
    private Integer capacity;

    @JsonFormat (pattern = "yyyy-MM-dd")
    private LocalDate stratDate;
    @JsonFormat (pattern = "yyyy-MM-dd")
    private LocalDate endDate;


}
