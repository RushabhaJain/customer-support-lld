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
    private Agent agent;

    public Issue(String transactionId, IssueType type, String subject, String description, String email) {
        this.id = UUID.randomUUID();
        this.transactionId = transactionId;
        this.subject = subject;
        this.description = description;
        this.email = email;
        this.status = IssueStatus.PENDING;
        this.type = type;
        this.agent = null;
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

    public void setAgent(Agent agent) {
        this.agent = agent;
    }

    public Agent getAgent() {
        return agent;
    }
}
