package TaskManager;

import java.util.Scanner;

public interface TaskManagerInterface {

    void add(UserInterface user, Scanner sc);
    void list(UserInterface user, Scanner sc);
    void update(UserInterface user, Scanner sc);
    void delete(UserInterface user, Scanner sc);
}
