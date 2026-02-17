package com.example.springboottest;
import jakarta.persistence.*;

@Entity//Breytum user klasanum í entity þ.a þetta verður database fyrir users
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) //auto incrementa id-in
    private Long id;

    private String name;

    public User(){

    }

    public User(Long id, String name){
        this.id = id;
        this.name = name;
    }
    public Long getId(){
        return id;
    }
    public void setid(Long id){
        this.id = id;
    }
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name = name;
    }

}
