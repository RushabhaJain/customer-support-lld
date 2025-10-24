package filters.impl;

import filters.IssueFilter;
import models.Issue;

import java.util.List;

public class OrIssuesFilter implements IssueFilter {
    private final List<IssueFilter> issuesFilter;

    public OrIssuesFilter(List<IssueFilter> issuesFilter) {
        this.issuesFilter = issuesFilter;
    }

    @Override
    public List<Issue> filter(List<Issue> issues) {
        return issues
                .stream()
                .filter(
                        issue -> issuesFilter.stream()
                                .anyMatch(
                                        issueFilter -> !issueFilter.filter(issues).isEmpty()
                                )
                )
                .toList();
    }
}
