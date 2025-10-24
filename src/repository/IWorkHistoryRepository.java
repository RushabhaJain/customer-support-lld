package repository;

import java.util.List;
import java.util.UUID;

public interface IWorkHistoryRepository {
    void addToHistory(UUID agentId, UUID issueId);
    List<UUID> getHistory(UUID agentId);
}
