package cz.ivosahlik.modulith.order.dto;

import cz.ivosahlik.modulith.eventaction.action.Action;
import cz.ivosahlik.modulith.eventaction.action.CustomEventMarker;
import org.jmolecules.event.types.DomainEvent;

@CustomEventMarker(eventAction = Action.PAYMENT)
public record OrderPaymentDto(String orderId, long amount) implements DomainEvent {
}
