package com.example.restaurant.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Chef extends BaseEntity {

    private String name;
    private String spec;
    private String logoPath;
    private String faceLink;
    private String tweLink;
    private String instaLink;
}
