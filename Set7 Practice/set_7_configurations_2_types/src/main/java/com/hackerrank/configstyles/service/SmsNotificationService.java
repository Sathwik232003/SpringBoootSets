package com.hackerrank.configstyles.service;

import org.springframework.stereotype.Component;

//@Component
public class SmsNotificationService implements NotificationService {
    private String serviceName;

    public SmsNotificationService(String serviceName) {
        this.serviceName = serviceName;
    }

    public ServiceResponse sendNotification(String notification) {
        return new ServiceResponse("SMS_SERVICE", notification);
    }
}
