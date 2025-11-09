package com.orel6505.ex_01.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "post")
public class Post {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 255)
    private String title;

    @Lob // Specifies a Large Object, resulting in a CLOB or TEXT column
    @Column(nullable = false, columnDefinition="TEXT") // Be explicit with MySQL
    private String content;

    private LocalDateTime createdAt = LocalDateTime.now();

    // --- Relationship ---
    // Many posts can belong to one user
    @ManyToOne(fetch = FetchType.LAZY) // LAZY = don't fetch the User unless we ask for it
    @JoinColumn(name = "user_id", nullable = false)
    private User author;

    // --- Constructors, Getters, Setters ---
    public Post() {}

    public Post(String title, String content, User author) {
        this.title = title;
        this.content = content;
        this.author = author;
    }

    // --- Getters and Setters ---

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public User getAuthor() {
        return author;
    }

    public void setAuthor(User author) {
        this.author = author;
    }
}