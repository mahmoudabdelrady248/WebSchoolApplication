package com.eazybytes.eazyschool.controller;

import com.eazybytes.eazyschool.model.Address;
import com.eazybytes.eazyschool.model.Person;
import com.eazybytes.eazyschool.model.Profile;
import com.eazybytes.eazyschool.repository.PersonRepository;
import com.eazybytes.eazyschool.service.PersonService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller("profileControllerBean")
public class ProfileController {
    private final PersonService personService;
    @Autowired
    public ProfileController(PersonService personRepository){
        this.personService = personRepository;
    }
    @RequestMapping(value = "/displayProfile", method = RequestMethod.GET)
    public String displayProfilePage(Model model, HttpSession httpSession){
        Profile profile = this.personService.populatePersonData(httpSession);
        model.addAttribute("profile", profile);
        return "profile";
    }

    @RequestMapping(value = "/updateProfile", method = RequestMethod.POST)
    public ModelAndView updateProfile(@Valid @ModelAttribute("profile") Profile profile, Errors errors, ModelAndView modelAndView, HttpSession httpSession, RedirectAttributes redirectAttributes){
        if(errors.hasErrors())
            modelAndView.setViewName("profile");
        else{
            if(this.personService.updateUserProfile(profile, httpSession)){
                redirectAttributes.addFlashAttribute("success", true);
                modelAndView.setViewName("redirect:/displayProfile");
            }
        }
        return modelAndView;
    }
}
