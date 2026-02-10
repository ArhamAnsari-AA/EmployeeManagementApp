package com.ems.util;

import com.ems.model.Role;

import java.util.HashMap;
import java.util.Map;

public class LoginManager {

    private Map<String,String > users;
    private Map<String, Role> roles;
    private int attemptCount;

    private static final int MAX_ATTEMPTS=3;

    private Role logeedInRole;

    public LoginManager(){
        users=new HashMap<>();
        roles=new HashMap<>();

        users.put("admin" ,"admin123");

        users.put("employee","emp123");

        roles.put("admin",Role.ADMIN);

        roles.put("employee",Role.EMOLOYEE);

        attemptCount=0;

    }

    public boolean authentication(String username ,String password){
       if (users.containsKey(username) && users.get(username).equals(password)){
           logeedInRole=roles.get(username);
           attemptCount=0;
           return true;


        }
       attemptCount++;
       return false;

    }

    public Role getLogeedInRole(){
        return logeedInRole;
    }

    public boolean isMaximumAttemptsReached(){
        return attemptCount>=MAX_ATTEMPTS;

    }

    public int getRemainingAttemps(){
        return MAX_ATTEMPTS-attemptCount;
    }


    public void resetAttempts() {
        attemptCount = 0;
    }


}
