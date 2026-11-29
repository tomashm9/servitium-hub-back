package com.thm.gw.forms.reservation;

import com.thm.gw.enums.ReservationStatus;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record ReservationForm(
        String name,
        String description,
        @NotNull(message = "Reservation date is required") LocalDateTime date,
        ReservationStatus status,
        Long clientId,
        Long serviceId
) {}
