package EmailNotificationService.Repository;

import EmailNotificationService.Models.ProcessedMessage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProcessedMessageRepository extends JpaRepository<ProcessedMessage, String> {

}
