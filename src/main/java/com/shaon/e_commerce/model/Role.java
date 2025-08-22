package com.shaon.e_commerce.model;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Setter
@Getter
public class Role extends BaseEntity{

    private String roleName;


    @ManyToMany(mappedBy = "roles")
    @JsonIgnore
    private List<Users> users;
}
