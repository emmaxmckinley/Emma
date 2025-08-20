package au.edu.QUT.distractionloggermain;

import java.util.ArrayList;


public class AuthenticationService implements IAuthenticationService {
    private ArrayList<User> users;


    public AuthenticationService(User user){
        if (user != null) users.add(user);
    }

    /**
     * @param username - the username you wish to signup with
     * @param password - the password you wish to assign to this account and username
     * @return the user
     */
    @Override
    public User signUp(String username, String password) {
        return null;
    }

    /**
     * @param username - the username you wish to log in with
     * @param password - the password corresponding to the username
     * @return the user
     */
    @Override
    public User logIn(String username, String password) {
        return null;
    }

    // TODO Now: Add a constructor to initialize the users list with the default user

    // TODO Now: Implement the signUp method to add a new user to the list if the username is not taken and return the user; returns null otherwise

    // TODO Now: Implement the logIn method to return the user if the username and password match, and null otherwise
}