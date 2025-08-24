
public class Task {
    String title;
    String description;
    boolean completed;
    Task(String title, String description){
        this.title = title;
        this.description = description;
        this.completed = false;
    }
    void markCompleted(){
        this.completed = true;
    }
    @Override
    public  String toString(){
        return title  + " " + description +  " [" + (completed? "Completed": "Pending")+ "]";
    }
}

