package com.example.demo.Entity;

import com.example.demo.Enums.InstitutionType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
@SuperBuilder
@Table(name = "students")
public class Student {
    /**
     * Student এর primary key হবে User এর primary key এর সমান।
     * নতুন id generate হবে না।
     */
    @Id
    @Column(name = "user_id")
    private Long id;

//    /**
//     * One-to-One relation with User.
//     * @MapsId => এই entity এর primary key = user এর primary key
//     */
    @OneToOne
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    /**
     * Institution Type: SCHOOL / COLLEGE / UNIVERSITY / MADRASA
     */
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InstitutionType institutionType;


    /**
     * Institution Name (যেমন স্কুলের নাম বা ইউনিভার্সিটির নাম)
     */
    @Column(nullable = false)
    private String institutionName;


    /**
     * বর্তমান Class / Year (যেমন: "6", "SSC", "HSC", "1st Year", "3rd Semester")
     * String রাখছি যাতে স্কুল-কলেজ-ইউনিভার্সিটি সবার জন্য flexible থাকে।
     */
    @Column(nullable = false)
    private String currentClass;

//    /**
//     * Section বা Group (যেমন: "A", "Science", "Commerce")
//     * Optional কারণ অনেক জায়গায় section/group নেই।
//     */
//    private String section;


    /**
     * Department শুধুমাত্র College/University এর জন্য দরকার।
     * School/Madrasa এর জন্য Null থাকবে।
     */
    private String department;

//    /**
//     * Roll / Student ID (যদি থাকে)
//     * Optional রাখছি কারণ অনেক ক্ষেত্রে roll number unique নাও হতে পারে
//     */
//    private String rollOrStudentId;


    /**
     * ঠিকানা (optional)
     */
    private String address;


//    /**
//     * Guardian Contact (optional, future use এর জন্য)
//     */
//    private String guardianContact;

}
