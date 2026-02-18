package TaskManager;

public class Task implements TaskInterface {

    private int taskId;
    private String taskName;
    private String status;
    private String description;

    public void setTaskId(int taskId) {
        this.taskId = taskId;
    }

    public int getTaskId() {
        return this.taskId;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public String getTaskName() {
        return this.taskName;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return this.status;
    }

    public void setDescription(String description){this.description= description;}

    public String getDescription() {
        if(this.description== null) {return "No Description ";}
        else {return this.description;}
    }
}
