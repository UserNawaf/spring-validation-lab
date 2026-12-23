package com.example.trackersysten.Controller;

import com.example.trackersysten.Api.ApiResponse;
import com.example.trackersysten.Model.Tracker;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/tracker")
public class TrackerController {

    ArrayList<Tracker> tt = new ArrayList<>();


    @GetMapping("/get")

    public ResponseEntity<?> getTracker() {
        return ResponseEntity.status(200).body(tt);
    }

    @PostMapping("/post")

    public ResponseEntity<?> createTracker(@RequestBody @Valid Tracker tracker, Errors erorrs) {
        if (erorrs.hasErrors()) {
            String message = erorrs.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        tt.add(tracker);

        return ResponseEntity.status(200).body(new ApiResponse("Create Tracker"));
    }

    @PutMapping("/put/{index}")

    public ResponseEntity<?> updateTracker(@PathVariable int index, @RequestBody @Valid Tracker tracker, Errors errors)
    {
        if(errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        tt.set(index,tracker);
        return ResponseEntity.status(200).body(new ApiResponse("updated Tracker"));

        }




// edit

    @DeleteMapping("/delete/{index}")

    public ApiResponse deleteTracker(@PathVariable int index) {
        tt.remove(index);
        return new ApiResponse("Delete Tracker Successfully");
    }



    
    @PutMapping("/change/{id}")

    public ResponseEntity<?> changeStatus(@PathVariable String id) {
        for (Tracker tracker : tt) {
            if (tracker.getId().equals(id)) {
                tracker.setStatus("Completed");
                return ResponseEntity.status(200).body(new ApiResponse("Status changed to Completed"));
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Tracker not found"));
    }


    @GetMapping("/search/{title}")
    public ResponseEntity<?> searchTracker(@PathVariable String title) {
        for (Tracker tracker : tt) {
            if (tracker.getTitle().equalsIgnoreCase(title)) {
                return ResponseEntity.status(200).body(tracker);
            }
        }
        return ResponseEntity.status(404).body(new ApiResponse("Tracker not found"));
    }

    @GetMapping("/company/{companyName}")

    public ArrayList<Tracker> getProjectCompany(@PathVariable String companyName) {
        ArrayList<Tracker> ProjectCompany = new ArrayList<>();

        for (Tracker tracker : tt) {
            if (tracker.getCompanyName().equalsIgnoreCase(companyName)) {
                ProjectCompany.add(tracker);
            }
        }
        return ProjectCompany;
    }
}





