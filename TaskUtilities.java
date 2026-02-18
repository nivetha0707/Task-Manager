package TaskManager;

public class TaskUtilities {

    public static void swap(TaskInterface[] arr, int i, int j) {
        TaskInterface temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
