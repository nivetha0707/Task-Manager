package TaskManager;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TaskManagerInterface taskManager = new TaskManager();
        UserManagerInterface userManager = new UserManager();

        boolean programExit = false;


        while (!programExit) {

            UserInterface user = userManager.CheckUser(); // ask every time
            int choice = 0;


            while (choice != 5) {

                System.out.println("======MENU======");
                System.out.println("1.Add Task");
                System.out.println("2.List Tasks");
                System.out.println("3.Update Task");
                System.out.println("4.Delete Task");
                System.out.println("5.Exit");
                System.out.println("================");
                System.out.println("Enter choice:");

                try {
                    choice = Integer.parseInt(sc.nextLine());
                } catch (Exception e) {
                    System.out.println("Invalid input");
                    continue;
                }

                if (choice == 1) {
                    taskManager.add(user, sc);
                }
                else if (choice == 2) {
                    taskManager.list(user, sc);
                }
                else if (choice == 3) {
                    taskManager.update(user, sc);
                }
                else if (choice == 4) {
                    taskManager.delete(user, sc);
                }
                else if (choice == 5) {
                    System.out.println("Logging out...\n");
                    break;
                }
                else {
                    System.out.println("Invalid choice");
                }
            }

            //  ask if user wants to close program
            System.out.println("Do you want to exit program?");
            System.out.println("1.Yes");
            System.out.println("2.No (Login again)\n");

            try {
                int exitChoice = Integer.parseInt(sc.nextLine());
                if (exitChoice == 1) {
                    programExit = true;
                    System.out.println("Exiting..\nThank you!");
                }
            } catch (Exception e) {
                System.out.println("Invalid input");
            }
        }
    }
}
