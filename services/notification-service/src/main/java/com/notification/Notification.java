package com.notification;

@Document(collection = "notifications")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Notification {

    @Id
    private String id;

    private String userId;
    private String title;
    private String message;
    private boolean read;
    private LocalDateTime createdAt;
}