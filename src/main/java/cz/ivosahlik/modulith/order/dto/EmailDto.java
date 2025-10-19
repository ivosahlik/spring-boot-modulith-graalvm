package cz.ivosahlik.modulith.order.dto;

import cz.ivosahlik.modulith.eventaction.action.Action;
import cz.ivosahlik.modulith.eventaction.action.CustomEventMarker;
import org.jmolecules.event.types.DomainEvent;

@CustomEventMarker(eventAction = Action.EMAIL)
public record EmailDto(String email,
                       String customerName,
                       String orderIdentifier,
                       long totalAmount,
                       boolean orderComplete) implements DomainEvent { }
