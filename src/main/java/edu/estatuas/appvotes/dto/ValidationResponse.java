package edu.estatuas.appvotes.dto;

public class ValidationResponse {
    private boolean isVoted;
    private String message;

    public ValidationResponse(boolean isVoted, String message) {
        this.isVoted = isVoted;
        this.message = message;
    }

    public boolean isVoted() {
        return isVoted;
    }

    public void setVoted(boolean voted) {
        isVoted = voted;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
