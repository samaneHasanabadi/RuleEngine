package ir.exam.ruleengine.exception;

import ir.exam.ruleengine.entity.RuleType;

public class RuleNotFoundException extends RuntimeException{

    /**
     * Constructs a new runtime exception with {@code null} as its
     * detail message.  The cause is not initialized, and may subsequently be
     * initialized by a call to {@link #initCause}.
     */
    public RuleNotFoundException(RuleType ruleType) {
        super("Rule " + ruleType.name() + " configured but no implementation found");
    }
}
