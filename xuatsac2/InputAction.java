package session15.xuatsac2;

import java.time.LocalDateTime;

public class InputAction {

    private String fieldName;
    private String oldValue;
    private String newValue;
    private LocalDateTime actionTime;

    public InputAction(String fieldName, String oldValue, String newValue) {
        this.fieldName = fieldName;
        this.oldValue = oldValue;
        this.newValue = newValue;
        this.actionTime = LocalDateTime.now();
    }
}
