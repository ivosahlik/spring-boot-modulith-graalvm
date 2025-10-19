package cz.ivosahlik.modulith.eventaction;

import cz.ivosahlik.modulith.eventaction.action.Action;
import cz.ivosahlik.modulith.eventaction.action.RepublishUncompletedEvent;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.modulith.test.ApplicationModuleTest;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;

@ApplicationModuleTest(mode = ApplicationModuleTest.BootstrapMode.STANDALONE)
class EventActionIntegrationTest {

    @Autowired
    private RepublishUncompletedEvent republishUncompletedEvent;

    @Autowired
    private EventActionRepository eventActionRepository;

    @Test
    void verifyModuleWithRepositoryCheck() {
        Arrays.stream(Action.values())
                .map(action -> eventActionRepository.getEventActionByAction(action))
                .forEach(eventAction -> assertThat(eventAction).isPresent());
    }

    @Test
    void testRepublishSpecificAction() {
        republishUncompletedEvent.republish(Action.PAYMENT);
    }

    @Test
    void testRepublishMultipleActions() {
        republishUncompletedEvent.republish(Arrays.asList(Action.EMAIL, Action.COMPLETE_PAYMENT));
    }

    @Test
    void testGetActionByName() {
        Action paymentAction = Action.getActionByName("PAYMENT");
        assertThat(paymentAction).isEqualTo(Action.PAYMENT);

        Action emailAction = Action.getActionByName("EMAIL");
        assertThat(emailAction).isEqualTo(Action.EMAIL);

        Action completePaymentAction = Action.getActionByName("COMPLETE_PAYMENT");
        assertThat(completePaymentAction).isEqualTo(Action.COMPLETE_PAYMENT);

        Action mixedCaseAction = Action.getActionByName("payment");
        assertThat(mixedCaseAction).isEqualTo(Action.PAYMENT);

        Action invalidAction = Action.getActionByName("INVALID");
        assertThat(invalidAction).isNull();
    }
}
