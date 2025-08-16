package com.eazybytes.eazyschool.controller;

import com.eazybytes.eazyschool.model.Contact;
import com.eazybytes.eazyschool.service.ContactService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;
import static org.springframework.web.bind.annotation.RequestMethod.POST;

@Slf4j
@Controller
public class ContactController {
    private final ContactService contactService;
    @Autowired
    public ContactController(ContactService contactService){
        this.contactService = contactService;
    }
    @RequestMapping("/contact")
    public ModelAndView displayContactPage(@RequestParam(value = "success", required = false) boolean success, ModelAndView modelAndView){
        modelAndView.setViewName("contact");
        modelAndView.addObject("success", success);
        modelAndView.addObject("contact", new Contact());
        return modelAndView;
    }

    @RequestMapping(value = "/saveMsg", method = POST)
    public String saveMessage(@Valid @ModelAttribute("contact") Contact contact, Errors errors){
        if(errors.hasErrors()){
            log.info("Contact form validation failed due to: " + errors.toString());
            return "contact";
        }
        contactService.saveMessageDetails(contact);
        return "redirect:/contact?success=true";
    }

    @RequestMapping(value = "/displayMessages/page/{currentPage}")
    public ModelAndView displayMessages(@PathVariable int currentPage, @RequestParam String sortField, @RequestParam String sortDir, ModelAndView modelAndView){
        Page<Contact> contacts = this.contactService.findMsgsWithOpenStatus(currentPage, sortField, sortDir);
        modelAndView.addObject("reverseSortDir", sortDir.equals("desc") ? "asc" : "desc");
        modelAndView.addObject("sortField", sortField);
        modelAndView.addObject("sortDir", sortDir);
        modelAndView.addObject("currentPage", currentPage);
        modelAndView.addObject("totalPages", contacts.getTotalPages());
        modelAndView.addObject("contactMsgs", contacts.getContent());
        modelAndView.setViewName("messages");
        return modelAndView;
    }

    @RequestMapping(value = "/closeMsg")
    public String displayMessages(@RequestParam int id){
        this.contactService.updateMsgStatus(id);
        return "redirect:/displayMessages/page/1?sortField=name&sortDir=desc";
    }
}
