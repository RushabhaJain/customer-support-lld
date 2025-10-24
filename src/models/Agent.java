package models;

import java.util.*;

public class Agent {
    private final UUID id;
    private final String name;
    private final String email;
    private final List<IssueType> issueTypes;
    private UUID assignedIssueId;
    private AgentStatus agentStatus;

    public Agent(String name, String email, List<IssueType> issueTypes) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.email = email;
        this.issueTypes = issueTypes;
        this.assignedIssueId = null;
        this.agentStatus = AgentStatus.AVALIABLE;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public List<IssueType> getIssueTypes() {
        return issueTypes;
    }

    public AgentStatus getAgentStatus() {
        return agentStatus;
    }

    public UUID getAssignedIssueId() {
        return assignedIssueId;
    }

    public void assignIssue(UUID assignedIssueId) {
        this.assignedIssueId = assignedIssueId;
    }

    public void setAgentStatus(AgentStatus agentStatus) {
        this.agentStatus = agentStatus;
    }
}
