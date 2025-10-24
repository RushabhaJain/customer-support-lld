package services;

import exceptions.InvalidEmailException;
import models.Agent;
import models.AgentStatus;
import models.Issue;
import models.IssueType;
import repository.IAgentRepository;
import repository.IWorkHistoryRepository;
import validation.EmailValidator;

import java.util.List;
import java.util.UUID;

public class AgentService {
    private final IAgentRepository agentRepository;
    private final IWorkHistoryRepository workHistoryRepository;

    public AgentService(IAgentRepository agentRepository, IWorkHistoryRepository workHistoryRepository) {
        this.agentRepository = agentRepository;
        this.workHistoryRepository = workHistoryRepository;
    }

    public Agent addAgent(String agentName, String agentEmail, List<IssueType> issueTypes) throws InvalidEmailException  {
        EmailValidator.validateEmail(agentEmail);
        Agent agent = new Agent(agentName, agentEmail, issueTypes);
        return agentRepository.save(agent);
    }

    public Agent findById(UUID agentId) {
        return agentRepository.findById(agentId);
    }

    public List<Agent> findAgentsByIssueType(IssueType issueType) {
        return agentRepository.findByIssueType(issueType);
    }

    public void makeAgentAvailable(UUID agentID) {
        Agent agent = findById(agentID);
        if (agent.getAssignedIssueId() != null) {
            workHistoryRepository.addToHistory(agent.getId(), agent.getAssignedIssueId());
        }

        agent.setAgentStatus(AgentStatus.AVALIABLE);
        agent.assignIssue(null);

        agentRepository.save(agent);
    }

    public void assignIssue(Agent agent, Issue issue) {
        agent.assignIssue(issue.getId());
        agent.setAgentStatus(AgentStatus.BUSY);

        agentRepository.save(agent);
    }

    public List<UUID> getWorkHistory(UUID agentId) {
        return workHistoryRepository.getHistory(agentId);
    }
}
