package AccountDataManager.src;

public class MainApplication {
    public static void main(String[] args) {

        Admin curAdmin = new Admin(11111, "Karisa", "xa1@LW42%3");
        User curUser = new User(00000, "William");

        curAdmin.performOperation(new Update());
        curUser.performOperation(new View());
    }
}


