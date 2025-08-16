package au.edu.QUT.distractionloggermain;

public interface IAuthenticationService {
    User signUp(String username, String password);
    User logIn(String username, String password);
}
