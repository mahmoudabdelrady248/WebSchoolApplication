package com.eazybytes.eazyschool.rest;

import com.eazybytes.eazyschool.constants.EazySchoolConstants;
import com.eazybytes.eazyschool.model.Contact;
import com.eazybytes.eazyschool.model.Response;
import com.eazybytes.eazyschool.repository.ContactRepository;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@RestController
//@Controller
@RequestMapping(value = "/api/contact", produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
@CrossOrigin(origins = "*")
public class ContactRestController {
    private final ContactRepository contactRepository;
    @Autowired
    public ContactRestController(ContactRepository contactRepository){
        this.contactRepository = contactRepository;
    }
    @GetMapping("/getMessagesByStatus")
    //@ResponseBody
    public List<Contact> getMessagesByStatus(@RequestParam("status") String state){
        return this.contactRepository.findByStatus(state);
    }

    @GetMapping("/getAllMsgsByStatus")
    //@ResponseBody
    public List<Contact> getAllMsgsByStatus(@RequestBody Contact contact){
        return this.contactRepository.findByStatus(contact.getStatus());
    }

    @PostMapping("/saveMsg")
    public ResponseEntity<Response> saveMsg(@Valid @RequestBody Contact contact, @RequestHeader String invocationFrom){
        log.info(String.format("Header invocationFrom = %s", invocationFrom));
        this.contactRepository.save(contact);
        Response response = new Response();
        response.setStatusCode(200);
        response.setStatusMsg("Message saved successfully");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("isMsgSaved", "true")
                .body(response);
    }

    @DeleteMapping("/deleteMsg")
    public ResponseEntity<Response> deleteMsg(RequestEntity<Contact> requestEntity){
        HttpHeaders httpHeaders = requestEntity.getHeaders();
        httpHeaders.forEach((key, value) -> {
            log.info(String.format("Header %s = %s", key, value.stream().collect(Collectors.joining("|"))));
        });
        Contact contact = requestEntity.getBody();
        Response response = new Response();
        if(this.contactRepository.findById(contact.getContactId()).isPresent()){
            this.contactRepository.deleteById(contact.getContactId());
            response.setStatusCode(200);
            response.setStatusMsg("Message deleted successfully");
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(response);
        }else{
            response.setStatusCode(400);
            response.setStatusMsg("Invalid Contact ID received");
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(response);
        }
    }

    @PatchMapping("/closeMsg")
    public ResponseEntity<Response> closeMsg(RequestEntity<Contact> requestEntity){
        HttpHeaders httpHeaders = requestEntity.getHeaders();
        httpHeaders.forEach((key, value) -> {
            log.info(String.format("Header %s = %s", key, value.stream().collect(Collectors.joining("|"))));
        });
        Contact contact = requestEntity.getBody();
        Response response = new Response();
        Optional<Contact> contact1 = this.contactRepository.findById(contact.getContactId());
        if(contact1.isPresent()){
            contact1.get().setStatus(EazySchoolConstants.CLOSE);
            this.contactRepository.save(contact1.get());
            response.setStatusCode(200);
            response.setStatusMsg("Message closed successfully");
            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(response);
        }else{
            response.setStatusCode(400);
            response.setStatusMsg("Invalid Contact ID received");
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(response);
        }
    }
}
