package repository.impl;

import models.Agent;
import models.IssueType;
import repository.IAgentRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class AgentRepository implements IAgentRepository {
    private final Map<UUID, Agent> agentMap = new HashMap<>();

    @Override
    public Agent save(Agent agent) {
        agentMap.put(agent.getId(), agent);
        return agent;
    }

    @Override
    public Agent findById(UUID id) {
        return agentMap.get(id);
    }

    @Override
    public List<Agent> findByIssueType(IssueType type) {
        return agentMap
                .values()
                .stream()
                .filter(
                        agent -> agent
                                .getIssueTypes()
                                .contains(type)
                )
                .toList();
    }
}
