package repository;

import models.Agent;
import models.IssueType;

import java.util.List;
import java.util.UUID;

public interface IAgentRepository {
    Agent save(Agent agent);
    Agent findById(UUID id);
    List<Agent> findByIssueType(IssueType type);
}
