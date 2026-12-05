package org.yascode.inventory_saas.analytics.application;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicBoolean;

@Service
public class OutboxProcessingControl {

    private final AtomicBoolean enabled;

    public OutboxProcessingControl(
            @Value("${app.analytics.outbox.enabled:true}")
            final boolean enabled
    ) {
        this.enabled = new AtomicBoolean(enabled);
    }

    public boolean isEnabled() {
        return this.enabled.get();
    }

    public boolean isDisabled() {
        return !isEnabled();
    }

    public void update(final boolean enabled) {
        this.enabled.set(enabled);
    }
}
