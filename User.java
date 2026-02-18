package TaskManager;

public class User implements UserInterface {

    private String userName;
    private TaskInterface[] taskArray = new Task[100];
    private int taskCount = 0;

    public void setUserName(String userName) {
        this.userName = userName;
        System.out.print("\nWelcome,");
        System.out.print(userName);
        System.out.print("!\n\n");
    }

    public String getUserName() {
        return this.userName;
    }

    public void setTaskArray(TaskInterface[] taskArray) {
        this.taskArray = taskArray;
    }

    public TaskInterface[] getTaskArray() {
        return this.taskArray;
    }

    public void setTaskCount(int count) {
        this.taskCount = count;
    }

    public int getTaskCount() {
        return this.taskCount;
    }
}
