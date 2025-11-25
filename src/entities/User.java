package entities;

public class User {

    private String username;
    private String password;
    private boolean blocked;

    public User (String username, String password){
        this.username = username;
        this.password = password;
        this.blocked = false;
    }

    public String getUsername() {
        return username;
    }

    public boolean isPasswordCorrect(String password){
        return this.password.equals(password);
    }

    public boolean isBlocked() {
        return blocked;
    }

    public void block(){
        this.blocked = true;
    }
}
