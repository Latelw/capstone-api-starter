package org.yearup.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import org.yearup.models.Profile;
import org.yearup.models.User;
import org.yearup.service.ProfileService;
import org.yearup.service.UserService;

@RestController
@RequestMapping("profile")
@CrossOrigin
public class ProfileController {

    private final ProfileService profileService;
    private final UserService userService;

    public ProfileController(ProfileService profileService, UserService userService) {
        this.profileService = profileService;
        this.userService = userService;
    }


 @GetMapping("")
 @PreAuthorize("isAuthenticated()")
    public Profile getProfileById(Authentication authentication) {
        String username = authentication.getName();

        User user = userService.getByUserName(username);
        Profile profile = profileService.getProfileById(user.getId());
        if (profile == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile not found");
        }
        return profile ;
 }

 @PutMapping("")
 @PreAuthorize("isAuthenticated()")
    public Profile update(Authentication authentication,@RequestBody Profile profile) {
        String username = authentication.getName();

        User user = userService.getByUserName(username);
        Profile existing = profileService.getProfileById(user.getId());
     if (existing == null){
         throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Profile not found");
     }
     return profileService.update(user.getId(), profile);

 }
}
