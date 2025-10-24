package strategies.impl;

import models.Agent;
import models.AgentStatus;
import models.Issue;
import strategies.AssignmentStrategy;

import java.util.List;

public class AvailableAssignmentStrategy implements AssignmentStrategy {
    @Override
    public Agent assign(List<Agent> agents, Issue issue) {
        for (Agent agent: agents) {
            if (agent.getAgentStatus() == AgentStatus.AVALIABLE) {
               return agent;
            }
        }
        return null;
    }
}
