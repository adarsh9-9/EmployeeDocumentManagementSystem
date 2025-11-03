package com.example.EmployeeDocumentManagementSystem.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "documents")
public class Document {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 100)
    private String name;
    @Column(length = 100)
    private String department;
    @Column(name = "file_path", nullable = false, length = 500)
    private String filePath;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false,name = "uploader_id")
    private User uploader;
    @Column(name = "view_count", nullable = false)
    private Integer viewCount=0;
    @Column(name = "download_count", nullable = false)
    private Integer downloadCount=0;
    @Column(name = "createdAt", nullable = false)
    private LocalDateTime createdAt;

    public Document(){}

    public Document(Long id, String name, String department, String filePath,User uploader,Integer viewCount,Integer downloadCount,LocalDateTime createdAt){
        this.id= id;
        this.name = name;
        this.department= department;
        this.filePath= filePath;
        this.uploader= uploader;
        this.viewCount = viewCount == null ? 0 : viewCount;
        this.downloadCount = downloadCount == null ? 0 : downloadCount;
        this.createdAt= createdAt;
    }


    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
        if (viewCount == null) {
            viewCount = 0;
        }
        if (downloadCount == null) {
            downloadCount = 0;
        }
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public User getUploader() {
        return uploader;
    }

    public void setUploader(User uploader) {
        this.uploader = uploader;
    }

    public Integer getViewCount() {
        return viewCount;
    }

    public void setViewCount(Integer viewCount) {
        this.viewCount = viewCount;
    }

    public Integer getDownloadCount() {
        return downloadCount;
    }

    public void setDownloadCount(Integer downloadCount) {
        this.downloadCount = downloadCount;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void incrementViewCount() {
        if (this.viewCount == null) {
            this.viewCount = 0;
        }
        this.viewCount++;
    }

    public void incrementDownloadCount() {
        if (this.downloadCount == null) {
            this.downloadCount = 0;
        }
        this.downloadCount++;
    }

    @Override
    public String toString() {
        return "Document{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", filePath='" + filePath + '\'' +
                ", uploaderId=" + (uploader != null ? uploader.getId() : null) +
                ", viewCount=" + viewCount +
                ", downloadCount=" + downloadCount +
                ", createdAt=" + createdAt +
                '}';
    }
}
