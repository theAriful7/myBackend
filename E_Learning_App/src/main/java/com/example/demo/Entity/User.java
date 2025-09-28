package com.example.demo.Entity;

import com.example.demo.Enums.Gender;
import com.example.demo.Enums.Role;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;

@Entity
@Getter
@Setter
@SuperBuilder
@EqualsAndHashCode(callSuper = true)
@ToString(exclude = "password") // password লগ এ না দেখানোর জন্য
@Table(name = "users")
public class User extends Base{
    /**
     * Full Name of the user
     */
    @Column(nullable = false)
    private String fullName;

    /**
     * Unique email address (login-এর জন্য দরকার হবে)
     */
    @Column(nullable = false, unique = true)
    private String email;

    /**
     * Password securely store করার জন্য hashed format-এ রাখতে হবে।
     * কখনো plaintext password ডাটাবেজে রাখা যাবে না।
     */
    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Gender gender;

    /**
     * Phone Number (Optional, future use এর জন্য)
     */
    private String phone;

    /**
     * Profile Picture (Optional)
     * এখানে আমরা শুধুমাত্র file URL save করবো।
     */
    private String profileImageUrl;

    /**
     * Role: USER / INSTRUCTOR / ADMIN
     * Future-এ enum ব্যবহার করা ভালো practice।
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    /**
     * Account Verified কিনা (email verification এর জন্য)
     */
    @Column(nullable = false)
    private Boolean isVerified = false;

    /**
     * Account Locked কিনা (যেমন multiple wrong password চেষ্টা করলে)
     */
    @Column(nullable = false)
    private Boolean isLocked = false;

}
