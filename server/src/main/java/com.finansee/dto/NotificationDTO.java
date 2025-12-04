package com.finansee.dto;

import lombok.Data;
import java.util.Date;
import java.util.UUID;

@Data
public class NotificationDTO {
    private UUID id;
    private String title;
    private String message;
    private boolean isRead;
    private Date timestamp;
}