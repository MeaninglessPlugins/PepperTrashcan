package ltd.pepper.trashcan.config.bean;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DisposalRule {
    private String condition;
    private String action;
}
