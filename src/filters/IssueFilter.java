package filters;

import models.Issue;

import java.util.List;

public interface IssueFilter {
    List<Issue> filter(List<Issue> issues);
}
