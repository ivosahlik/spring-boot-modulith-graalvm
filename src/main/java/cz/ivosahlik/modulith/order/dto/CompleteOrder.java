package cz.ivosahlik.modulith.order.dto;

import cz.ivosahlik.modulith.eventaction.action.Action;
import cz.ivosahlik.modulith.eventaction.action.CustomEventMarker;
import jakarta.validation.constraints.NotBlank;
import org.jmolecules.event.types.DomainEvent;

@CustomEventMarker(eventAction = Action.COMPLETE_PAYMENT)
public record CompleteOrder(
        @NotBlank(message = "orderIdentifier is required")
        String orderIdentifier,
        boolean paymentComplete) implements DomainEvent { }
