package repository;

import models.Issue;

import java.util.List;
import java.util.UUID;

public interface IIssueRepository {
    Issue save(Issue issue);
    Issue findById(UUID id);
    List<Issue> getAll();
}
