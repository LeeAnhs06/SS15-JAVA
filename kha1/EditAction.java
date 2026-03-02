package session15.kha1;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class EditAction {
    private String description;
    private String time;

    public EditAction(String description) {
        this.description = description;
        this.time = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    @Override
    public String toString() {
        return "EditAction{" +
                "description='" + description + '\'' +
                ", time='" + time + '\'' +
                '}';
    }
}
