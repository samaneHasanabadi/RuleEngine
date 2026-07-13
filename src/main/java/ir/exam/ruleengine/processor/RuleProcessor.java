package ir.exam.ruleengine.processor;

import ir.exam.ruleengine.config.RuleConfiguration;
import ir.exam.ruleengine.entity.RuleStatus;
import ir.exam.ruleengine.entity.RuleType;
import ir.exam.ruleengine.entity.User;
import ir.exam.ruleengine.exception.RuleNotFoundException;
import ir.exam.ruleengine.rule.Rule;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class RuleProcessor {

    private final Map<RuleType, Rule> ruleMap;
    private final RuleConfiguration ruleConfiguration;

    public RuleProcessor(List<Rule> rules, RuleConfiguration ruleConfiguration) {
        ruleMap = Map.copyOf(rules.stream()
                .filter(r -> RuleStatus.ENABLED.equals(ruleConfiguration.getRuleStatusMap().getOrDefault(r.ruleType(), RuleStatus.DISABLED)))
                .collect(Collectors.toMap(Rule::ruleType, Function.identity(), (a, b) -> {
                    throw new IllegalStateException(
                            "Duplicate RuleType " + a.ruleType());
                })));
        this.ruleConfiguration = ruleConfiguration;
    }

    public void process(User user) {
        ruleConfiguration.getRuleOrders().forEach(r -> {
            Rule rule = ruleMap.get(r);
            if (rule == null)
                throw new RuleNotFoundException(r);
            rule.validate(user);
        });
    }
}
