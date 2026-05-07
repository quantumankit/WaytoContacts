// package com.smartcontacts.smartcontacts.entities;

// import jakarta.persistence.Entity;
// import jakarta.persistence.Id;
// import lombok.AllArgsConstructor;
// import lombok.Builder;
// import lombok.Getter;   
// import lombok.NoArgsConstructor;
// import lombok.Setter;
// import jakarta.persistence.ManyToOne;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;

// @Getter
// @Setter
// @AllArgsConstructor
// @NoArgsConstructor
// @Entity
// @Builder
// public class SocialLink {

//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     private Long id;
//     private String link;
//     private String title;

//     @ManyToOne
//     private Contact contact;
// }

package com.smartcontacts.smartcontacts.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;   
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
public class SocialLink {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String link;
    private String title;

    @ManyToOne
    private Contact contact;
}
