package ir.exam.ruleengine.config;

import ir.exam.ruleengine.entity.RuleStatus;
import ir.exam.ruleengine.entity.RuleType;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.Map;

@Configuration
@ConfigurationProperties(prefix = "app")
@Getter
@Setter
public class RuleConfiguration {

    private List<RuleType> ruleOrders;
    private Map<RuleType, RuleStatus> ruleStatusMap;
}
