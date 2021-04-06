package it.cnr.si.service;

import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.core.type.AnnotatedTypeMetadata;

import java.util.Optional;

public class AceURLCondition implements Condition {
    @Override
    public boolean matches(ConditionContext context, AnnotatedTypeMetadata metadata) {
        return Optional.ofNullable(context.getEnvironment().getProperty("ace.url"))
                    .filter(s -> s.length() > 0)
                    .isPresent();
    }
}

