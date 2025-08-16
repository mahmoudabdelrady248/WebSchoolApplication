package com.eazybytes.eazyschool.service;

import com.eazybytes.eazyschool.constants.EazySchoolConstants;
import com.eazybytes.eazyschool.model.Address;
import com.eazybytes.eazyschool.model.Person;
import com.eazybytes.eazyschool.model.Profile;
import com.eazybytes.eazyschool.repository.PersonRepository;
import com.eazybytes.eazyschool.repository.RolesRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class PersonService {
    private final PersonRepository personRepository;
    private final RolesRepository rolesRepository;
    private final PasswordEncoder passwordEncoder;
    @Autowired
    public PersonService(PersonRepository personRepository, RolesRepository rolesRepository, PasswordEncoder passwordEncoder){
        this.personRepository = personRepository;
        this.rolesRepository = rolesRepository;
        this.passwordEncoder = passwordEncoder;
    }
    public boolean createUser(Person person){
        boolean isSaved = false;
        person.setRole(this.rolesRepository.getRoleByRoleName(EazySchoolConstants.STUDENT_ROLE));
        person.setPwd(this.passwordEncoder.encode(person.getPwd()));
        Person result = this.personRepository.save(person);
       if(result.getPersonId() > 0)
           isSaved = true;
       return isSaved;
    }

    public Person getPersonDetails(String email){
        return this.personRepository.findByEmail(email);
    }

    public Profile populatePersonData(HttpSession httpSession){
        Person person = (Person) httpSession.getAttribute("LoggedInPerson");

        Profile profile = new Profile();
        profile.setName(person.getName());
        profile.setEmail(person.getEmail());
        profile.setMobileNumber(person.getMobileNumber());

        Address address = person.getAddress();
        if(address != null){
            profile.setAddress1(address.getAddress1());
            profile.setAddress2(address.getAddress2());
            profile.setCity(address.getCity());
            profile.setState(address.getState());
            profile.setZipCode(address.getZipCode());
        }

        return profile;
    }

    public boolean updateUserProfile(Profile profile, HttpSession httpSession){
        boolean isSaved = false;

        Person person = (Person) httpSession.getAttribute("LoggedInPerson");
        person.setName(profile.getName());
        person.setMobileNumber(profile.getMobileNumber());
        person.setEmail(profile.getEmail());

        Address address = person.getAddress();
        if(address == null)
            address = new Address();
        address.setAddress1(profile.getAddress1());
        address.setAddress2(profile.getAddress2());
        address.setCity(profile.getCity());
        address.setState(profile.getState());
        address.setZipCode(profile.getZipCode());
        person.setAddress(address);

        Person result = this.personRepository.save(person);
        if(result.getPersonId() > 0){
            isSaved = true;
            httpSession.setAttribute("LoggedInPerson", person);
        }
        return isSaved;
    }
}
