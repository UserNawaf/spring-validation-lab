package com.example.trackersysten.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Tracker {


    @NotEmpty(message = "cannot be null ")
    @Size(min = 3, message = "Length must be more than 2")
    private String id;

    @NotEmpty(message = " cannot be null ")
    @Size(min = 9, message = "lenght must be more than 8")
    private String title;

    @NotEmpty(message = "cannot be null ")
    @Size(min = 16, message = "lenght must be more ")
    private String description;

    @NotEmpty(message = "Status cannot be empty")
    @Pattern(regexp = "^(Not Started|in Progress|Completed)$", message = "Status must be Not Started, in Progress or Completed only")
    private String status;


    @NotEmpty(message = "cannot be null or empty")
    @Size(min=7, message = "lenght must be more than 6")
    private String companyName;





}


