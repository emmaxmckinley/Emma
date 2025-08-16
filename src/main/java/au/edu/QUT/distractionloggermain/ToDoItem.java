package au.edu.QUT.distractionloggermain;

public class ToDoItem {
    private String description;
    private boolean isDone;

    // Constructor
    public ToDoItem(String description) {
        this.description = description;
        this.isDone = false; // default to not done
    }

    // Getter for description
    public String getDescription() {
        return description;
    }

    // Setter for description
    public void setDescription(String description) {
        this.description = description;
    }

    // Getter for isDone (Java convention uses "is" for boolean getters)
    public boolean isDone() {
        return isDone;
    }

    // Setter for isDone
    public void setDone(boolean done) {
        this.isDone = done;
    }
}