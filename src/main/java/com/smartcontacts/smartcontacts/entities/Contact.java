package com.smartcontacts.smartcontacts.entities;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Builder;

// @Entity
// @Data
// @AllArgsConstructor
// @NoArgsConstructor
// @Builder
// public class Contact {

//     @Id
//     @GeneratedValue(strategy = GenerationType.UUID)
//     private String id;

//     private String name;

//     private String email;

//     private String phoneNumber;

//     private String address;

//     private String picture;

//     @Column(length = 1000)
//     private String about;

//     private boolean favorite = false;

//     // Many contacts belong to one user
//     @ManyToOne
//     private User user;

//     // One contact can have multiple social links
//     @OneToMany(
//             mappedBy = "contact",
//             cascade = CascadeType.ALL,
//             fetch = FetchType.EAGER,
//             orphanRemoval = true
//     )
//     private List<SocialLink> links = new ArrayList<>();

// }

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Contact {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    private String name;

    private String email;

    private String phoneNumber;

    private String address;

    private String picture;

    @Column(length = 1000)
    private String about;

    @Column(nullable = false)
    private boolean favorite = false;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @OneToMany(
            mappedBy = "contact",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true
    )
    private List<SocialLink> links = new ArrayList<>();
}