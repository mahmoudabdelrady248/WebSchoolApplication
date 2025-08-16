package com.eazybytes.eazyschool.controller;

import com.eazybytes.eazyschool.model.*;
import com.eazybytes.eazyschool.service.PersonService;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Slf4j
@Controller
public class DashboardController {
    private PersonService personService;
    @Value("${eazyschool.pageSize}")
    private int defaultPageSize;
    @Value("${eazyschool.contact.successMsg}")
    private String message;

    private final Environment environment;
    @Autowired
    public DashboardController(PersonService personService, Environment environment){
        this.personService = personService;
        this.environment = environment;
    }
    @RequestMapping("/dashboard")
    public ModelAndView displayDashboard(Authentication authentication, ModelAndView modelAndView, HttpSession httpSession){
        Person person = this.personService.getPersonDetails(authentication.getName());
        httpSession.setAttribute("LoggedInPerson", person);
        EazyClass eazyClass = person.getEazyClass();
        if(eazyClass != null)
            modelAndView.addObject("enrolledClass", eazyClass.getName());
        modelAndView.addObject("username",person.getName());
        modelAndView.addObject("roles",authentication.getAuthorities().toString());
        modelAndView.setViewName("dashboard");
        logMessages();
        return modelAndView;
    }

    public void logMessages(){
        //By default info, error, warn are enabled to be logged
        log.error("Error message from the dashboard page");
        log.warn("Warn message from the dashboard page");
        log.info("Info message from the dashboard page");
        log.debug("Debug message from the dashboard page");
        log.trace("Trace message from the dashboard page");

        log.error("Default Page Size with @Value annotation is " + defaultPageSize);
        log.error("Success Message with @Value annotation is " + message);

        log.error("Default Page Size with Environment is " + environment.getProperty("eazyschool.pageSize"));
        log.error("Success Message with Environment is " + environment.getProperty("eazyschool.contact.successMsg"));
        log.error("Java Home Environment variable using Environment is " + environment.getProperty("JAVA_HOME"));
    }
}
