package repository.impl;

import repository.IWorkHistoryRepository;

import java.util.*;

public class WorkHistoryRepository implements IWorkHistoryRepository {
    private final Map<UUID, List<UUID>> workHistory = new HashMap<>();

    @Override
    public void addToHistory(UUID agentId, UUID issueId) {
        workHistory.computeIfAbsent(agentId, k -> new ArrayList<>());
        workHistory.get(agentId).add(issueId);
    }

    @Override
    public List<UUID> getHistory(UUID agentId) {
        return workHistory.getOrDefault(agentId, List.of());
    }
}
