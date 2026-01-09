package MIDTERM;

import java.time.LocalDate;

public class Event {

    private String name;
    private String description;
    private LocalDate date;
    private boolean isDone;

    public Event(String name, String description, LocalDate date) {
        this.name = name;
        this.description = description;
        this.date = date;
        this.isDone = false;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public LocalDate getDate() {
        return date;
    }

    public boolean isDone() {
        return isDone;
    }

    public void setDone() {
        isDone = true;
    }

    public String toString() {
        if (isDone) {
            return name + " - " + date + " (DONE)";
        } else {
            return name + " - " + date + " (NOT DONE)";
        }
    }
}