package com.notification;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository repository;
    private final SimpMessagingTemplate messagingTemplate;

    public void createAndSend(NotificationRequest request) {

        Notification notification = Notification.builder()
                .userId(request.getUserId())
                .title(request.getTitle())
                .message(request.getMessage())
                .read(false)
                .createdAt(LocalDateTime.now())
                .build();

        // 1️⃣ Save to MongoDB
        repository.save(notification);

        // 2️⃣ Push via WebSocket
        messagingTemplate.convertAndSendToUser(
                request.getUserId(),
                "/queue/notifications",
                notification
        );
    }
}