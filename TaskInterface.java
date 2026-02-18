package TaskManager;

public interface TaskInterface {

    void setTaskId(int taskId);
    int getTaskId();

    void setTaskName(String taskName);
    String getTaskName();

    void setStatus(String status);
    String getStatus();

    void setDescription(String description);
    String getDescription();

}
