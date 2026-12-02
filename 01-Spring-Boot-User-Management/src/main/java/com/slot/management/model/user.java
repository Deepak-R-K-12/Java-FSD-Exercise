package com.slot.management.model;

import lombok.Setter;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@ToString 
@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 

public class user {
    private Integer id;
    private String email;
    private String password;
    private String firstname;
    private String lastname;
}
