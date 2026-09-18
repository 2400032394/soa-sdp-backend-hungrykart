package com.klef.soa.sdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.soa.sdp.entity.Notification;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

}