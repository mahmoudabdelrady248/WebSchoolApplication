package com.eazybytes.eazyschool.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Data
@Entity
@Table(name = "contact_msg")
@SqlResultSetMappings({
        @SqlResultSetMapping(name = "SqlResultSetMapping.count", columns = @ColumnResult(name = "cnt"))
})
@NamedQueries({
        @NamedQuery(name = "Contact.findOpenMsgs", query = "select c from Contact c where c.status = :status"),
        @NamedQuery(name = "Contact.updateMsgStatus", query = "update Contact c set c.status = ?1, c.updatedBy = ?3, c.updatedAt = ?4 where c.contactId = ?2")
})
@NamedNativeQueries({
        @NamedNativeQuery(name = "Contact.findOpenMsgsNative", query = "select * from contact_msg c where c.status = :status", resultClass = Contact.class),
        @NamedNativeQuery(name = "Contact.findOpenMsgsNative.count", query = "select count(*) cnt from contact_msg c where c.status = :status", resultSetMapping = "SqlResultSetMapping.count"),
        @NamedNativeQuery(name = "Contact.updateMsgStatusNative", query = "update contact_msg c set c.status = ?1, c.updated_by = ?3, c.updated_at = ?4 where c.contact_id = ?2", resultClass = Contact.class),
})
public class Contact extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "contact_id")
    private int contactId;

    @NotBlank(message = "Name must not be blank")
    @Size(min = 3, message = "Name must be at least 3 characters long")
    @Column(length = 100, nullable = false)
    private String name;

    @NotBlank(message = "Mobile number must not be blank")
    @Pattern(regexp = "^[0-9]{10}$", message = "Mobile number must be at least 10 digits")
    @Column(length = 10, nullable = false)
    private String mobileNum;

    @NotBlank(message = "Email must not be blank")
    @Email(message = "Please provide a valid email address")
    @Column(length = 100, nullable = false)
    private String email;

    @NotBlank(message = "Subject must not be blank")
    @Size(min = 5, message = "Subject must be at least 5 characters long")
    @Column(length = 100, nullable = false)
    private String subject;

    @NotBlank(message = "Message must not be blank")
    @Size(min = 10, message = "Message must be at least 10 characters long")
    @Column(length = 500, nullable = false)
    private String message;

    @Column(length = 10, nullable = false)
    private String status;

}
