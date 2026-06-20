package com.WorldcupEmailSender.models.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
public class Users {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String role;

    @Column(nullable = false)
    private String email;

    @ManyToMany
    @JoinTable(
            name="Subscriptions",
            joinColumns=@JoinColumn(
                    name="users",
                    referencedColumnName = "id"
            ),
            inverseJoinColumns = @JoinColumn(
                    name="Teams",
                    referencedColumnName = "id"
            )
    )
    private Set<Teams> teams=new HashSet<>();
    
    public Users(){}
    
    // Explicit getters and setters for Lombok compatibility
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public Set<Teams> getTeams() { return teams; }
    public void setTeams(Set<Teams> teams) { this.teams = teams; }
}

