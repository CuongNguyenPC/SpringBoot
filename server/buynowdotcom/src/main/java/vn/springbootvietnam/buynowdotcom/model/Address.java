package vn.springbootvietnam.buynowdotcom.model;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class Address {
    private Long id;
    private String country;
    private String state;
    private String city;
    private String street;
    @Enumerated(EnumType.STRING)
    private String addressType;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
