package models;

import java.util.UUID;

public class Issue {
    private UUID id;
    private final String transactionId;
    private final String subject;
    private final String description;
    private final IssueType type;
    private IssueStatus status;
    private String resolution;
    private final String email;
    private UUID assignedAgentId;

    public Issue(String transactionId, IssueType type, String subject, String description, String email) {
        this.id = UUID.randomUUID();
        this.transactionId = transactionId;
        this.subject = subject;
        this.description = description;
        this.email = email;
        this.status = IssueStatus.PENDING;
        this.type = type;
        this.assignedAgentId = null;
    }

    public UUID getId() {
        return id;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public IssueType getType() {
        return type;
    }

    public String getEmail() {
        return email;
    }

    public String getResolution() {
        return resolution;
    }

    public void setResolution(String resolution) {
        this.resolution = resolution;
    }

    public IssueStatus getStatus() {
        return status;
    }

    public void setStatus(IssueStatus status) {
        this.status = status;
    }

    public String getSubject() {
        return subject;
    }

    public String getDescription() {
        return description;
    }

    public void assignAgent(UUID agentId) {
        assignedAgentId = agentId;
    }

    public UUID getAssignedAgentId() {
        return assignedAgentId;
    }

    @Override
    public String toString() {
        return "Issue{" +
                "id=" + id +
                ", transactionId='" + transactionId + '\'' +
                ", subject='" + subject + '\'' +
                ", description='" + description + '\'' +
                ", type=" + type +
                ", status=" + status +
                ", resolution='" + resolution + '\'' +
                ", email='" + email + '\'' +
                ", assignedAgentId=" + assignedAgentId +
                '}';
    }
}
