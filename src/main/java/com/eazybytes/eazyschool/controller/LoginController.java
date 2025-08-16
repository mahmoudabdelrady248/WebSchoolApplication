package com.eazybytes.eazyschool.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;

@Slf4j
@Controller

public class LoginController {
    @RequestMapping(value = "/login", method = { RequestMethod.GET, RequestMethod.POST })
    public ModelAndView displayLoginPage(
            @RequestParam(value = "error", required = false) boolean error,
            @RequestParam(value = "logout", required = false) boolean logout,
            @RequestParam(value = "register", required = false) boolean register,
            ModelAndView modelAndView){
        String message = null;
        if (error || logout || register){
            modelAndView.addObject("register", false);
            if(error)
                message = "Username or Password is incorrect !!";
            else{
                if(logout)
                    message = "You have been successfully logged out !!";
                else
                    message = "Your registration successful. login with registered credentials !!";
                modelAndView.addObject("register", true);
            }
            modelAndView.addObject("message", message);
        }
        modelAndView.setViewName("login");
        return modelAndView;
    }

    @GetMapping(value = "/logout")
    public String logoutPage(HttpServletRequest request, HttpServletResponse response) throws IOException {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if(auth != null)
            new SecurityContextLogoutHandler().logout(request, response, auth);//invalidate session,clear cookie,clear authentication details,commit
        return "redirect:/login?logout=true";
    }
}
