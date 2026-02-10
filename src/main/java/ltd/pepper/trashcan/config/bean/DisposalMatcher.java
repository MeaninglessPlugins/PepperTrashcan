package ltd.pepper.trashcan.config.bean;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class DisposalMatcher {
    private String name;
    private String argument;
    private List<DisposalRule> rules = new ArrayList<>();
}