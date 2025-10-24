package services;

import exceptions.AgentNotAvailable;
import models.Agent;
import models.Issue;
import strategies.AssignmentStrategy;

import java.util.List;

public class AssignmentService {
    private final AgentService agentService;
    private final IssueService issueService;
    private final AssignmentStrategy assignmentStrategy;

    public AssignmentService(AgentService agentService, IssueService issueService, AssignmentStrategy assignmentStrategy) {
        this.agentService = agentService;
        this.issueService = issueService;
        this.assignmentStrategy = assignmentStrategy;
    }

    public void assignIssue(Issue issue) throws AgentNotAvailable {
        List<Agent> agents = agentService.findAgentsByIssueType(issue.getType());
        Agent assignedAgent = assignmentStrategy.assign(agents, issue);

        if (assignedAgent == null) {
            throw new AgentNotAvailable("Agents are not available");
        }

        issueService.assignAgent(issue, assignedAgent);
    }
}
