package ir.exam.ruleengine.rule;

import ir.exam.ruleengine.entity.RuleType;
import ir.exam.ruleengine.entity.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class AgeRule implements Rule{

    private final Logger logger = LoggerFactory.getLogger(getClass());
    @Override
    public RuleType ruleType() {
        return RuleType.AGE;
    }

    @Override
    public boolean validate(User user) {
        logger.info("This is the age rule the age is validated" + user.age());
        return true;
    }
}
