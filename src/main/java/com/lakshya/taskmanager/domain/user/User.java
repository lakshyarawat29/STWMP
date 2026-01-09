package main.java.com.lakshya.taskmanager.domain.user;

import main.java.com.lakshya.taskmanager.domain.base.BaseEntity;
import main.java.com.lakshya.taskmanager.domain.enums.Role;

import java.util.Objects;

public class User extends BaseEntity {
    private String name;
    private String email;
    private Role role;

    public User(String name,String email,Role role){
        super();
        this.name = name;
        this.email = email;
        this.role = role;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public Role getRole(){
        return role;
    }

    public void changeRole(Role role){
        this.role = role;
    }

    @Override
    public String toString(){
        return "User{"+"id="+getId()+", Name= "+name+'\''+", role= "+role+'}';
    }
}
