package TaskManager;


public interface UserInterface {

    void setUserName(String userName);
    String getUserName();

    void setTaskArray(TaskInterface[] taskArray);
    TaskInterface[] getTaskArray();

    void setTaskCount(int count);
    int getTaskCount();
}
