package edu.estatuas.appvotes.dto;

public class VotoRequest {
    private String email;

    public VotoRequest() {
    }

    public VotoRequest(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
