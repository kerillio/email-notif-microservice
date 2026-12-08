package EmailNotificationService.Listener;

import EmailNotificationService.DTO.EmailMessage;
import EmailNotificationService.Models.ProcessedMessage;
import EmailNotificationService.Repository.ProcessedMessageRepository;
import EmailNotificationService.Service.MailSenderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;

@Component
public class EmailKafkaListener {

    private static final Logger log = LoggerFactory.getLogger(EmailKafkaListener.class);
    private final MailSenderService mailSenderService;
    private final ProcessedMessageRepository processedMessageRepository;

    public EmailKafkaListener(
            MailSenderService mailSenderService,
            ProcessedMessageRepository processedMessageRepository) {
        this.mailSenderService = mailSenderService;
        this.processedMessageRepository = processedMessageRepository;
    }

    @KafkaListener(topics = "email-topic", groupId = "email-sender-group")
    @Transactional
    public void onMessage(EmailMessage dto,
                          @Header(KafkaHeaders.RECEIVED_KEY) String messageId) {

        if(processedMessageRepository.existsById(messageId)) {
            log.info("Сообщение с ID {" + messageId + "} уже было обработано");
            return;
        }

        log.info("Получено сообщение для " + dto.to());
        mailSenderService.sendMail(dto);
        log.info("Сообщение отправлено");

        processedMessageRepository.save((new ProcessedMessage(messageId, Instant.now())));
        log.info("Сообщение сохранено в базу");

    }

}
