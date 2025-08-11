package com.secor.cwa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
import java.util.Optional;

@Controller
public class MainController // Controller for Page Redirections
{
    @Autowired
    CredentialRepository credentialRepository;

    @Autowired
    ProfileRepository profileRepository;

    @GetMapping("/loginredirect")
    public String redirectToLogin()
    {
        return "redirect:/login.html"; // Redirects to the static login.html file
    }

    @PostMapping("/login")
    public String login(@ModelAttribute CredentialAuthView credentialAuthView,
                        Model model)
    {
        Optional<Credential> credential =  credentialRepository.findById(credentialAuthView.getPhone());
        if(credential.get().getPassword().equals(credentialAuthView.getPassword()))
        {
            // Check if the user has a profile
            Optional<Profile> profile = profileRepository.findById(credentialAuthView.getPhone());
            model.addAttribute("phone", credentialAuthView.getPhone());
            if (profile.isEmpty())
            {
                // set a flag to indicate that the user needs to create a profile
                model.addAttribute("hasProfile", false);
            }
            else
            {
                // set a flag to indicate that the user has a profile
                model.addAttribute("hasProfile", true);
            }
            return "dashboard"; // Redirect to dashboard
        }
        else
        {
            return "redirect:/login.html?error=Invalid credentials";
        }
    }

    @GetMapping("/adminredirect")
    public String redirectToAdmin(Model model)
    {
        List<Profile> profiles = profileRepository.findAll();
        model.addAttribute("profiles", profiles);
        return "admin"; // Redirects to the static login.html file
    }



}
