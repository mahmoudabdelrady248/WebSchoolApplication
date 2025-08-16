package com.eazybytes.eazyschool.service;

import com.eazybytes.eazyschool.config.EazySchoolProps;
import com.eazybytes.eazyschool.constants.EazySchoolConstants;
import com.eazybytes.eazyschool.model.Contact;
import com.eazybytes.eazyschool.repository.ContactRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
public class ContactService {

    private final ContactRepository contactRepository;
    private final EazySchoolProps eazySchoolProps;

    @Autowired
    public ContactService(ContactRepository contactRepository, EazySchoolProps eazySchoolProps){
        this.contactRepository = contactRepository;
        this.eazySchoolProps = eazySchoolProps;
    }
    public boolean saveMessageDetails(Contact contact){
        boolean isSaved = false;
        contact.setStatus(EazySchoolConstants.OPEN);
        Contact result = this.contactRepository.save(contact);
        if(result.getContactId() > 0)
            isSaved = true;
        return isSaved;
    }

    public Page<Contact> findMsgsWithOpenStatus(int currentPage, String sortField, String sortDir) {
        int pageSize = eazySchoolProps.getPageSize();
        if(eazySchoolProps.getContact() != null && eazySchoolProps.getContact().get("pageSize") != null)
            pageSize = Integer.parseInt(eazySchoolProps.getContact().get("pageSize"));
        Pageable pageable = PageRequest.of(currentPage - 1, pageSize, sortDir.equals("asc")? Sort.by(sortField).ascending() : Sort.by(sortField).descending());
        return this.contactRepository.findByStatusWithQuery(EazySchoolConstants.OPEN, pageable);
    }

    public boolean updateMsgStatus(int id) {
        boolean isUpdated = false;
        int rows = this.contactRepository.updateMsgStatusNative(EazySchoolConstants.CLOSE, id, SecurityContextHolder.getContext().getAuthentication().getName(), LocalDateTime.now());
        if(rows > 0)
            isUpdated = true;
        return isUpdated;
    }
}
