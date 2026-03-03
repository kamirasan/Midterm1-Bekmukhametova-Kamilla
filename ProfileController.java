package com.example.midterm.controller;
import com.example.midterm.entity.Profile;
import com.example.midterm.service.ProfileService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/profiles")
public class ProfileController {

    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping
    public List<Profile> getAll() {return profileService.getAll();
    }

    @GetMapping("/{id}")
    public Profile getById(@PathVariable Long id) {return profileService.getById(id);}

    @PostMapping
    public ResponseEntity<Profile> create(@RequestParam Long userId,
                                          @Valid @RequestBody Profile profile) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(profileService.create(userId, profile));
    }


    @PutMapping("/{id}")
    public Profile update(@PathVariable Long id, @Valid @RequestBody Profile profile) {
        return profileService.update(id,profile);
    }


   @DeleteMapping("/{id}")
   public ResponseEntity<Void> delete(@PathVariable Long id) {
    profileService.delete(id);
    return ResponseEntity.noContent().build();
    }
}