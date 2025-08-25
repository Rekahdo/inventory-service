package com.rekahdo.inventory_service.entities;

import com.rekahdo.inventory_service.validations.annotations.CountryCode;
import com.rekahdo.inventory_service.validations.annotations.Name;
import com.rekahdo.inventory_service.validations.annotations.PhoneNumber;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "suppliers")
public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Name
    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Name
    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(unique = true)
    private String email;

    @CountryCode
    @Column(name = "country_code")
    private String countryCode;

    @PhoneNumber
    @Column(name = "phone_number")
    private String phoneNumber;

}