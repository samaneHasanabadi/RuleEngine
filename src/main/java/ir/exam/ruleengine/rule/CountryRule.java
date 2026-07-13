package ir.exam.ruleengine.rule;

import ir.exam.ruleengine.entity.RuleType;
import ir.exam.ruleengine.entity.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class CountryRule implements Rule{

    private final Logger logger = LoggerFactory.getLogger(getClass());
    @Override
    public RuleType ruleType() {
        return RuleType.COUNTRY;
    }

    @Override
    public boolean validate(User user) {
        logger.info("This is the country rule the country is validated" + user.country());
        return false;
    }
}
