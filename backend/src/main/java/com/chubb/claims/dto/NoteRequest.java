package com.chubb.claims.dto;
public class NoteRequest {
    private String content; private Boolean isInfoRequest;
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Boolean getIsInfoRequest() { return isInfoRequest; }
    public void setIsInfoRequest(Boolean isInfoRequest) { this.isInfoRequest = isInfoRequest; }
}