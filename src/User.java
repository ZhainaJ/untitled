import java.util.Objects;

public class User extends SocialItem_PC {

    private int id;
    private String username;
    private String email;


    public User(int id, String username, String email){
        this.id = id;
        this.username = username;
        this.email = email;
    }


    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public void display() {
        System.out.println(id + ", " + username);
    }

    @Override
    public String toString() {
        return id + ", " + username;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (!(obj instanceof User)) return false;

         User other = (User) obj  ;
        return id==other.id;
    }
    @Override public int hashCode() {
        return Objects.hash(id);
    }
}
