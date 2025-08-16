package com.eazybytes.eazyschool.repository;

import com.eazybytes.eazyschool.model.Contact;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ContactRepository extends JpaRepository<Contact, Integer> {
    List<Contact> findByStatus(String status);

    //@Query("select c from Contact c where c.status = :status")
    @Query(value = "select * from contact_msg c where c.status = :status", nativeQuery = true)
    Page<Contact> findByStatusWithQuery(@Param("status") String state, Pageable pageable);

    @Transactional
    @Modifying
    @Query("update Contact c set c.status = ?1, c.updatedBy = ?3, c.updatedAt = ?4 where c.contactId = ?2")
    int updateStatusById(String close, int id, String name, LocalDateTime now);

    Page<Contact> findOpenMsgs(String status, Pageable pageable);

    @Transactional
    @Modifying
    int updateMsgStatus(String close, int id, String name, LocalDateTime now);

    @Query(nativeQuery = true)
    Page<Contact> findOpenMsgsNative(String status, Pageable pageable);

    @Transactional
    @Modifying
    @Query(nativeQuery = true)
    int updateMsgStatusNative(String close, int id, String name, LocalDateTime now);
}
