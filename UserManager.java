package TaskManager;

import java.util.Scanner;

public class UserManager implements UserManagerInterface {

    private UserInterface[] users = new User[100];
    private int userCount = 0;

    public UserInterface CheckUser() {

        Scanner sc = new Scanner(System.in);
        boolean isExistingUser = false;

        System.out.println("Enter User Name:");
        String name = sc.nextLine();


        for (int i = 0; i < userCount; i++) {
            if (users[i].getUserName().equalsIgnoreCase(name)) {
                System.out.println("Welcome back " + name);
                isExistingUser = true;
                return users[i];
            }
        }


        if (!isExistingUser) {
            UserInterface newUser = new User();
            newUser.setUserName(name);

            users[userCount] = newUser;
            userCount++;

            System.out.println("New user created");
            return newUser;
        }


        return null;
    }
}
