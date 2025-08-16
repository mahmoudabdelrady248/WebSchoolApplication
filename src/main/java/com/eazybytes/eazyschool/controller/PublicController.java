package com.eazybytes.eazyschool.controller;

import com.eazybytes.eazyschool.model.Person;
import com.eazybytes.eazyschool.service.PersonService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/public")
public class PublicController {
    private PersonService personService;
    @Autowired
    public PublicController(PersonService personService){
        this.personService = personService;
    }
    @RequestMapping(value = "/register", method = {RequestMethod.GET})
    public ModelAndView displayRegisterPage(ModelAndView modelAndView){
        modelAndView.addObject("person", new Person());
        modelAndView.setViewName("register");
        return modelAndView;
    }

    @RequestMapping(value = "/createUser", method = {RequestMethod.POST})
    public String createUser(@Valid @ModelAttribute("person") Person person, Errors errors){
        if(errors.hasErrors())
            return "register";
        boolean isSaved = this.personService.createUser(person);
        if(isSaved)
            return "redirect:/login?register=true";
        else
            return "register";
    }

}
