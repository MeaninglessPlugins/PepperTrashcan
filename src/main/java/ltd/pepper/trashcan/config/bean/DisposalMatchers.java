package ltd.pepper.trashcan.config.bean;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class DisposalMatchers {
    List<DisposalMatcher> matchers;
}
