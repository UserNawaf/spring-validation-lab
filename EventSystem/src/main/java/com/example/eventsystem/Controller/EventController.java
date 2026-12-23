package com.example.eventsystem.Controller;

import com.example.eventsystem.Api.ApiResponse;
import com.example.eventsystem.Model.Event;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController
{

    ArrayList<Event> ee = new ArrayList<>();


    @GetMapping("/get")

    public ResponseEntity<?> getEvent()
    {
        return ResponseEntity.status(200).body(ee);
    }


    @PostMapping("/post")

    public ResponseEntity<?> createEvent(@RequestBody @Valid Event event, Errors errors)
    {
        if (errors.hasErrors())
        {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        ee.add(event);

        return ResponseEntity.status(200).body(new ApiResponse("Event created successfully"));
    }


    @PutMapping("/put/{index}")

    public ResponseEntity<?> updateEvent(@PathVariable int index, @RequestBody @Valid Event event, Errors errors)
    {
        if (errors.hasErrors())
        {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        ee.set(index, event);

        return ResponseEntity.status(200).body(new ApiResponse("Event updated successfully"));
    }

// edir
    @DeleteMapping("/delete/{index}")

    public ApiResponse deleteEvent(@PathVariable int index)
    {
        ee.remove(index);
        return new ApiResponse("Event deleted successfully");
    }
// edir

    @PutMapping("/capacity/{id}/{capacity}")

    public ApiResponse changeCapacity(@PathVariable String id, @PathVariable Integer capacity)
    {
        for (Event event : ee)
        {
            if (event.getId().equals(id))
            {
                event.setCapacity(capacity);
                return new ApiResponse("Event changed successfully");
            }
        }
        return new ApiResponse("not found");
    }
    // edit

    @GetMapping("/search/{id}")

    public ApiResponse searchEvent(@PathVariable String id)
    {
        for (Event event : ee)
        {
            if (event.getId().equals(id))
            {
                return new ApiResponse("found");
            }
        }
        return new ApiResponse("not found");
    }

}
