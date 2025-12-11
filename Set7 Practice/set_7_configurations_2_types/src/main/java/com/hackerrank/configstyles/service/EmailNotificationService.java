package com.hackerrank.configstyles.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationService implements NotificationService {
    private String serviceName;

    public EmailNotificationService(@Value("EMAIL_SERVICE") String serviceName) {
        this.serviceName = serviceName;
    }

    public ServiceResponse sendNotification(String notification) {
        return new ServiceResponse(serviceName, notification);
    }

}
