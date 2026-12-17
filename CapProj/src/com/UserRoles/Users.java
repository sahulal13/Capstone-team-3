
public class Users {

    private int userId;
    private String userName;
    private String email;


    public Users(int userId, String userName, String email) {
        this.userId = userId;
        this.userName = userName;
        this.email = email;
    }


    public void displayUser() {
        System.out.println("User ID: " + userId);
        System.out.println("Name: " + userName);
        System.out.println("Email: " + email);
    }

    public static void main(String[] args) {
        Users user = new Users(101, "Raghul", "raghul@gmail.com");
        user.displayUser();
    }
}
