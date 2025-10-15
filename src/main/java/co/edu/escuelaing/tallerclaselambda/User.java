package co.edu.escuelaing.tallerclaselambda;

class User {
    private String username;
    private String password;
    
    public User(){}

    public String getName() {
        return username; 
    }
 
    public String getPassword() {
        return password; 
    }

    public void setPassword(String string) {
        this.password = string;
    }
    
    public void setUsername(String user) {
        this.username = user;
    }
    
    
}
