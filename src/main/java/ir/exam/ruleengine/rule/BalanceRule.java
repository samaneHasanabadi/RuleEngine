package ir.exam.ruleengine.rule;

import ir.exam.ruleengine.entity.RuleType;
import ir.exam.ruleengine.entity.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class BalanceRule implements Rule{

    private final Logger logger = LoggerFactory.getLogger(getClass());
    @Override
    public RuleType ruleType() {
        return RuleType.BALANCE;
    }

    @Override
    public boolean validate(User user) {
        logger.info("This is the balance rule the balance is validated" + user.age());
        return true;
    }
}
