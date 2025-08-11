package com.secor.cwa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1")
// This class is a placeholder for future REST API endpoints.
public class MainRestController
{
    @Autowired
    CredentialRepository credentialRepository;

    @Autowired
    ProfileRepository profileRepository;

    @PostMapping("signup")
    public ResponseEntity<String> signup(@ModelAttribute Credential credential)
    {
        credentialRepository.save(credential);
        return ResponseEntity.ok("Credential saved successfully!");
    }

    @PostMapping("save/profile")
    public ResponseEntity<String> saveProfile(@ModelAttribute  Profile profile)
    {
        profileRepository.save(profile);
        return ResponseEntity.ok("Profile saved successfully!");
        // This method is a placeholder for saving a profile.
        // Implementation will be added later.
    }
}
