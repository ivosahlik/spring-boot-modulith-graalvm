package cz.ivosahlik.modulith.email;

import cz.ivosahlik.modulith.order.dto.EmailDto;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.mock.mockito.SpyBean;
import org.springframework.modulith.test.ApplicationModuleTest;
import org.springframework.modulith.test.Scenario;

import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

@ApplicationModuleTest
class EmailIntegrationTest {

    @SpyBean
    private EmailService emailService;

    @Test
    void verifyEmailSendingForNewOrder(Scenario scenario) {
        String orderId = UUID.randomUUID().toString();
        EmailDto emailDto = new EmailDto("test@example.com", "Test Customer", orderId, 10000L, false);
        scenario.publish(emailDto)
                .andWaitForEventOfType(EmailDto.class)
                .matching(event -> event.orderIdentifier().equals(orderId))
                .toArrive();
        verify(emailService, times(1)).sendEmail(any(EmailDto.class));
    }

    @Test
    void verifyEmailSendingForCompletedOrder(Scenario scenario) {
        String orderId = UUID.randomUUID().toString();
        EmailDto emailDto = new EmailDto("test@example.com", "Test Customer", orderId, 10000L, true);
        scenario.publish(emailDto)
                .andWaitForEventOfType(EmailDto.class)
                .matching(event -> event.orderIdentifier().equals(orderId))
                .toArrive();
        verify(emailService, times(1)).sendEmail(any(EmailDto.class));
    }
}
