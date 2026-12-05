package org.yascode.inventory_saas.requests;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OutboxStatusRequest {

    @NotNull(message = "Enabled value cannot be null")
    private Boolean enabled;
}
