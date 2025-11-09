package com.orel6505.ex_01.dto;

// This DTO is for *input* when creating a post
// The client only needs to send the author's ID
public class CreatePostRequest {
    private String title;
    private String content;
    private Long authorId;

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Long getAuthorId() { return authorId; }
    public void setAuthorId(Long authorId) { this.authorId = authorId; }
}