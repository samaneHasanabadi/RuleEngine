package ir.exam.ruleengine.rule;

import ir.exam.ruleengine.entity.RuleType;
import ir.exam.ruleengine.entity.User;

public interface Rule {

    public RuleType ruleType();

    public boolean validate(User user);
}
