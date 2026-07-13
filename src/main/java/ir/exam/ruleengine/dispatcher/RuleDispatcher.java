package ir.exam.ruleengine.dispatcher;

import ir.exam.ruleengine.entity.User;
import ir.exam.ruleengine.processor.RuleProcessor;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class RuleDispatcher {

    private final RuleProcessor ruleProcessor;

    public void dispatch(User user) {
        ruleProcessor.process(user);
    }
}
