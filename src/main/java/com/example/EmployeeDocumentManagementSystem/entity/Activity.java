package com.example.EmployeeDocumentManagementSystem.entity;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;

import java.time.LocalDateTime;
@Entity
@Table(name = "Activities")

public class Activity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "document_id",nullable = false)
    private Document document;

    @Column(name = "action_type", nullable = false, length = 50)
    private String actionType;

    @Column(nullable = false)
    private LocalDateTime timestamp;

    public Activity(){}

    public Activity(Long id, User user, Document document, String actionType, LocalDateTime timestamp){
        this.id = id;
        this.user = user;
        this.document = document;
        this.actionType= actionType;
        this.timestamp= timestamp;
    }

    @PrePersist
    protected void onPresist(){
        if (timestamp == null){
            timestamp = LocalDateTime.now();
        }
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }


    public void setUser(User user) {
        this.user = user;
    }

    public Document getDocument() {
        return document;
    }


    public void setDocument(Document document) {
        this.document = document;
    }

    public String getActionType() {
        return actionType;
    }


    public void setActionType(String actionType) {
        this.actionType = actionType;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }


    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "Activity{" +
                "id=" + id +
                ", userId=" + (user != null ? user.getId() : null) +
                ", documentId=" + (document != null ? document.getId() : null) +
                ", actionType='" + actionType + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }




}
