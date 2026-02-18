package TaskManager;

import java.util.Scanner;

public class TaskManager implements TaskManagerInterface {

    public void add(UserInterface user, Scanner sc) {

        try {
            TaskInterface task = new Task();
            System.out.println("========ADD TASK========");
            System.out.println("Enter Task Id:");
            int id = Integer.parseInt(sc.nextLine());

            System.out.println("Enter Task Name:");
            String name = sc.nextLine();

            System.out.println("Enter Status (To-Do/In-Progress/Done):");
            String status = sc.nextLine();

            task.setTaskId(id);
            task.setTaskName(name);
            task.setStatus(status);

            user.getTaskArray()[user.getTaskCount()] = task;
            user.setTaskCount(user.getTaskCount() + 1);

            boolean loop = true;
            while (loop) {

                System.out.println("\nDo you want to enter description?");
                System.out.println("1.Yes");
                System.out.println("2.No");
                System.out.println("Enter Your Choice:");

                int description_choice = Integer.parseInt(sc.nextLine());

                if (description_choice == 1) {
                    System.out.println("Enter Description For Task:");
                    String description = sc.nextLine();
                    task.setDescription(description);
                    System.out.println("Description Noted, "+user.getUserName()+"!");
                    loop = false; // exit loop
                }
                else if (description_choice == 2) {
                    loop = false; // exit loop
                }
                else {
                    System.out.println("Invalid choice");
                }
            }

            System.out.println("Task Added Successfully");
            System.out.println("===================");
        } catch (Exception e) {
            System.out.println("Invalid input");
        }
    }

    public void list(UserInterface user, Scanner sc) {

        System.out.println("======LISTING TASKS======");

        if (user.getTaskCount() == 0) {
            System.out.println("No tasks available");
            return;
        }

        // 🔹 show all tasks first
        for (int i = 0; i < user.getTaskCount(); i++) {
            TaskInterface t = user.getTaskArray()[i];

            System.out.println(
                    "ID: " + t.getTaskId() +
                            " |Name: " + t.getTaskName() +
                            " |Status: " + t.getStatus() +
                            " |Desc.: " + t.getDescription());
        }

        System.out.println("==========================");

        boolean filterLoop = true;

        while (filterLoop) {

            System.out.println("\nList Filters");
            System.out.println("1.Show All Task Names");
            System.out.println("2.Show all To-Do Tasks");
            System.out.println("3.Show all In-Progress Tasks");
            System.out.println("4.Show all Done Tasks");
            System.out.println("5.Back");
            System.out.println("Enter your choice:");

            int filter;
            try {
                filter = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input");
                continue;
            }

            if (filter == 1) {
                boolean found=false;
                System.out.println("\n======Task Titles=====");
                for (int i = 0; i < user.getTaskCount(); i++) {
                    TaskInterface t = user.getTaskArray()[i];
                    System.out.println("ID: " + t.getTaskId() +
                            " |Name: " + t.getTaskName());
                    found=true;
                }
                if(!found) System.out.println("\nNo Tasks Available.");
            }


            else if (filter == 2) {
                boolean found=false;
                System.out.println("\n======To-Do Tasks=====");
                for (int i = 0; i < user.getTaskCount(); i++) {
                    TaskInterface t = user.getTaskArray()[i];

                    if (t.getStatus().equalsIgnoreCase("To-Do")) {
                        System.out.println("ID: " + t.getTaskId() +
                                " |Name: " + t.getTaskName());
                        found=true;
                    }
                    if(!found) System.out.println("\nNo Tasks Available.");
                }
            }


            else if (filter == 3) {
                boolean found = false;
                System.out.println("\n======In-Progress Tasks=====");
                for (int i = 0; i < user.getTaskCount(); i++) {
                    TaskInterface t = user.getTaskArray()[i];

                    if (t.getStatus().equalsIgnoreCase("In-Progress")) {
                        System.out.println("ID: " + t.getTaskId() +
                                " |Name: " + t.getTaskName());
                        found= true;
                    }
                    if(!found) System.out.println("\nNo Tasks Available.");
                }
            }


            else if (filter == 4) {
                boolean found = false;
                System.out.println("\n======Done Tasks=====");
                for (int i = 0; i < user.getTaskCount(); i++) {
                    TaskInterface t = user.getTaskArray()[i];

                    if (t.getStatus().equalsIgnoreCase("Done")) {
                        System.out.println("ID: " + t.getTaskId() +
                                " |Name: " + t.getTaskName());
                        found=true;
                    }
                    if(!found) System.out.println("\nNo Tasks Available.");
                }
            }


            else if (filter == 5) {
                filterLoop = false;
            }

            else {
                System.out.println("Invalid choice");
            }
        }
    }

    public void update(UserInterface user, Scanner sc) {

        try {
            System.out.println("Enter Task Id to update:");
            int id = Integer.parseInt(sc.nextLine());

            for (int i = 0; i < user.getTaskCount(); i++) {

                if (user.getTaskArray()[i].getTaskId() == id) {

                    System.out.println("Enter new Status:");
                    user.getTaskArray()[i].setStatus(sc.nextLine());

                    System.out.println("Task Updated");
                    return;
                }
            }

            System.out.println("Task not found");

        } catch (Exception e) {
            System.out.println("Invalid input");
        }
    }

    public void delete(UserInterface user, Scanner sc) {

        try {
            System.out.println("Enter Task Id to delete:");
            int id = Integer.parseInt(sc.nextLine());

            for (int i = 0; i < user.getTaskCount(); i++) {

                if (user.getTaskArray()[i].getTaskId() == id) {

                    int lastIndex = user.getTaskCount() - 1;
                    TaskUtilities.swap(user.getTaskArray(), i, lastIndex);

                    user.getTaskArray()[lastIndex] = null;
                    user.setTaskCount(lastIndex);

                    System.out.println("Task Deleted");
                    return;
                }
            }

            System.out.println("Task not found");

        } catch (Exception e) {
            System.out.println("Invalid input");
        }
    }
}
