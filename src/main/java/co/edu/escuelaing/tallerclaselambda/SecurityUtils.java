package co.edu.escuelaing.tallerclaselambda;

public class SecurityUtils {
    
    public static User login(User u){
        System.out.println("Username: " + u.getName());
        System.out.println("Pssword: " + u.getPassword());
        u.setPassword("");
        return u;
    }
    
}
