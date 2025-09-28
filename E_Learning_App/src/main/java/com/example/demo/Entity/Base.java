package com.example.demo.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@MappedSuperclass
@Getter
@Setter
@SuperBuilder
public class Base {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @CreationTimestamp
    @Column(updatable = false, nullable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    private String createdBy;
    private String updatedBy;

    @Column(nullable = false)
    private Boolean isActive = true; // Active status (Soft delete এর জন্য কাজে লাগবে)

    /**
     * Entity persist হওয়ার আগে এই method auto-call হবে।
     */
    @PrePersist
    protected void onCreate() {
        if (this.isActive == null){
            this.isActive = true;
        }

//        // createdBy / updatedBy future এ SecurityContext থেকে set করতে পারো
//        if (this.createdBy == null) {
//            this.createdBy = "SYSTEM";
//        }
//        this.updatedBy = this.createdBy;
    }

    /**
     * Entity update হওয়ার আগে এই method auto-call হবে।
     */
    @PreUpdate
    protected void onUpdate() {
        // updatedBy future এ SecurityContext থেকে set করতে পারো
//        if (this.updatedBy == null) {
//            this.updatedBy = "SYSTEM";
//        }
    }
}
