package au.edu.QUT.distractionloggermain;

import java.util.ArrayList;
import java.util.Objects;


public class AuthenticationService implements IAuthenticationService {
    private ArrayList<User> users;


    public AuthenticationService(ArrayList<User> userList){
        // TODO Now: Add a constructor to initialize the users list with the default user
        users = new ArrayList<>();
        users.addAll(userList);
    }

    /**
     * @param username - the username you wish to signup with
     * @param password - the password you wish to assign to this account and username
     * @return the user
     */
    @Override
    public User signUp(String username, String password) {
        // Implement the signUp method to add a new user to the list if the username is not taken and return the user; returns null otherwise

        for (User user : users) {
            if (Objects.equals(user.getUsername(), username)) {
                return null;
            }
        }
        users.add(new User(username, password));
        return users.getLast();

    }

    /**
     * @param username - the username you wish to log in with
     * @param password - the password corresponding to the username
     * @return the user
     */
    @Override
    public User logIn(String username, String password) {
        // Implement the logIn method to return the user if the username and password match, and null otherwise
        for (User user : users) {
            if ((Objects.equals(user.getUsername(), username)) & (Objects.equals(user.getPassword(), password))) {
                return user;
            }
        }
        return null;
    }







}