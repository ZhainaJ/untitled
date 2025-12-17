public class User {
    private int id;
    private String username;
    private String email;
    private int followersCount;

    public User(int id, String username, String email) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.followersCount = 0;
    }


    public User(int id, String bob, String mail) {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getFollowersCount() {
        return followersCount;
    }

    public void follow(){
        followersCount++;
    }
    @Override
    public String toString() {
        return "User{id=" + id +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", followers=" + followersCount + '}';
    }


}
