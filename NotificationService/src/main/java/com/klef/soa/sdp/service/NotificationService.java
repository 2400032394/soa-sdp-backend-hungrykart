package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.entity.Notification;

public interface NotificationService {

	Notification addNotification(Notification notification);

	Notification getNotificationById(Long id);

	List<Notification> getAllNotifications();

	Notification updateNotification(Long id, Notification notification);

	void deleteNotification(Long id);
}