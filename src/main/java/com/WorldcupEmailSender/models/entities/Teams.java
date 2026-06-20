package com.WorldcupEmailSender.models.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
public class Teams {
    @Id
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String logo_url;

    @Column(nullable = false)
    private String code;

    public Teams() {};
    public Teams(Long id, String name,String logo_url, String code){
        this.id=id;
        this.name=name;
        this.logo_url=logo_url;
        this.code=code;
    }
    @ManyToMany(mappedBy = "teams")
    private Set<Users> users=new HashSet<>();
    
    // Explicit getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getLogo_url() { return logo_url; }
    public void setLogo_url(String logo_url) { this.logo_url = logo_url; }
    
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    
    public Set<Users> getUsers() { return users; }
    public void setUsers(Set<Users> users) { this.users = users; }
}
