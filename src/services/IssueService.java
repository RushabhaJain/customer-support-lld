package services;

import exceptions.InvalidEmailException;
import filters.IssueFilter;
import models.*;
import repository.IIssueRepository;
import validation.EmailValidator;

import java.util.List;
import java.util.UUID;

public class IssueService {
    private final IIssueRepository issueRepository;
    private final AgentService agentService;

    public IssueService(IIssueRepository issueRepository, AgentService agentService) {
        this.issueRepository = issueRepository;
        this.agentService = agentService;
    }

    public Issue createIssue(String transactionId, IssueType type, String subject, String email, String description) throws InvalidEmailException {
        EmailValidator.validateEmail(email);
        Issue issue = new Issue(transactionId, type, subject, description, email);
        return issueRepository.save(issue);
    }

    public List<Issue> getIssues(IssueFilter issueFilter) {
        if (issueFilter == null) {
            return issueRepository.getAll();
        }
        return issueFilter.filter(issueRepository.getAll());
    }

    public void updateIssue(UUID id, IssueStatus status, String resolution) {
        Issue issue = issueRepository.findById(id);
        issue.setStatus(status);
        issue.setResolution(resolution);
        issueRepository.save(issue);
    }

    public void resolveIssue(UUID id, String resolution) {
        updateIssue(id, IssueStatus.COMPLETED, resolution);
        Issue issue = issueRepository.findById(id);
        agentService.makeAgentAvailable(issue.getAssignedAgentId());
    }

    public void assignAgent(Issue issue, Agent agent) {
        issue.setStatus(IssueStatus.IN_PROGRESS);
        issue.assignAgent(agent.getId());
        issueRepository.save(issue);
        agentService.assignIssue(agent, issue);
    }
}
