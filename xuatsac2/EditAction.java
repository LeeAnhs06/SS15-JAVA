package session15.xuatsac2;

import java.time.LocalDateTime;

public class EditAction {
    private String description;
    private String editedBy;
    private LocalDateTime editTime;

    public EditAction(String description, String editedBy) {
        this.description = description;
        this.editedBy = editedBy;
        this.editTime = LocalDateTime.now();
    }
}
