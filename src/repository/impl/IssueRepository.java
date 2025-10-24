package repository.impl;

import models.Issue;
import repository.IIssueRepository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public class IssueRepository implements IIssueRepository {
    private final Map<UUID, Issue> issueMap = new HashMap<>();

    @Override
    public Issue save(Issue issue) {
        issueMap.put(issue.getId(), issue);
        return issue;
    }

    @Override
    public Issue findById(UUID id) {
        return issueMap.get(id);
    }

    @Override
    public List<Issue> getAll() {
        return issueMap.values().stream().toList();
    }
}
