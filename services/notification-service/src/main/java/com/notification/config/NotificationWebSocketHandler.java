package com.notification.config;

import org.springframework.stereotype.Component;
import org.springframework.web.socket.*;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.net.URI;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class NotificationWebSocketHandler extends TextWebSocketHandler {

    // Store all sessions (for broadcast)
    private static final Set<WebSocketSession> sessions = ConcurrentHashMap.newKeySet();

    // Store userId -> session (for targeted notifications)
    private static final Map<String, WebSocketSession> userSessions = new ConcurrentHashMap<>();

    // =========================
    // CONNECTION ESTABLISHED
    // =========================
    @Override
    public void afterConnectionEstablished(WebSocketSession session) {
        sessions.add(session);

        String userId = getUserId(session);
        if (userId != null) {
            userSessions.put(userId, session);
            System.out.println("User connected: " + userId);
        }

        System.out.println("Session connected: " + session.getId());
    }

    // =========================
    // MESSAGE RECEIVED (optional)
    // =========================
    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String payload = message.getPayload();
        System.out.println("Received from client: " + payload);

        // Example: echo back
        session.sendMessage(new TextMessage("Server received: " + payload));
    }

    // =========================
    // CONNECTION CLOSED
    // =========================
    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) {
        sessions.remove(session);

        String userId = getUserId(session);
        if (userId != null) {
            userSessions.remove(userId);
            System.out.println("User disconnected: " + userId);
        }

        System.out.println("Session disconnected: " + session.getId());
    }

    // =========================
    // ERROR HANDLING
    // =========================
    @Override
    public void handleTransportError(WebSocketSession session, Throwable exception) {
        System.out.println("Error: " + exception.getMessage());
    }

    // =========================
    // SEND BROADCAST
    // =========================
    public void sendToAll(String message) {
        for (WebSocketSession session : sessions) {
            try {
                if (session.isOpen()) {
                    session.sendMessage(new TextMessage(message));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // =========================
    // SEND TO SPECIFIC USER
    // =========================
    public void sendToUser(String userId, String message) {
        WebSocketSession session = userSessions.get(userId);
        try {
            if (session != null && session.isOpen()) {
                session.sendMessage(new TextMessage(message));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // EXTRACT USER ID FROM URL
    // =========================
    private String getUserId(WebSocketSession session) {
        try {
            URI uri = session.getUri();
            if (uri == null) return null;

            String query = uri.getQuery(); // userId=123
            if (query == null) return null;

            for (String param : query.split("&")) {
                if (param.startsWith("userId=")) {
                    return param.split("=")[1];
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}