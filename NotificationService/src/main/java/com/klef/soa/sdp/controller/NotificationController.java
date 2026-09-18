package com.klef.soa.sdp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.soa.sdp.entity.Notification;
import com.klef.soa.sdp.service.NotificationService;

@RestController
@RequestMapping("/notification")
public class NotificationController {

	@Autowired
	private NotificationService notificationService;

	@PostMapping("/add")
	public ResponseEntity<Notification> addNotification(
			@RequestBody Notification notification) {

		Notification savedNotification =
				notificationService.addNotification(notification);

		return new ResponseEntity<>(
				savedNotification,
				HttpStatus.CREATED);
	}

	@GetMapping("/displayall")
	public ResponseEntity<List<Notification>> getAllNotifications() {

		return new ResponseEntity<>(
				notificationService.getAllNotifications(),
				HttpStatus.OK);
	}

	@GetMapping("/display/{id}")
	public ResponseEntity<Notification> getNotificationById(
			@PathVariable Long id) {

		Notification notification =
				notificationService.getNotificationById(id);

		if (notification != null) {
			return new ResponseEntity<>(
					notification,
					HttpStatus.OK);
		}

		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<Notification> updateNotification(
			@PathVariable Long id,
			@RequestBody Notification notification) {

		Notification updatedNotification =
				notificationService.updateNotification(id, notification);

		if (updatedNotification != null) {
			return new ResponseEntity<>(
					updatedNotification,
					HttpStatus.OK);
		}

		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteNotification(
			@PathVariable Long id) {

		Notification existingNotification =
				notificationService.getNotificationById(id);

		if (existingNotification != null) {

			notificationService.deleteNotification(id);

			return new ResponseEntity<>(
					"Notification Deleted Successfully",
					HttpStatus.OK);
		}

		return new ResponseEntity<>(
				"Notification Not Found",
				HttpStatus.NOT_FOUND);
	}
}