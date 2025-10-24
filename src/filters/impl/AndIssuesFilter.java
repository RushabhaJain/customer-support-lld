package filters.impl;

import filters.IssueFilter;
import models.Issue;

import java.util.List;

public class AndIssuesFilter implements IssueFilter {
    private final List<IssueFilter> issuesFilter;

    public AndIssuesFilter(List<IssueFilter> issuesFilter) {
        this.issuesFilter = issuesFilter;
    }

    @Override
    public List<Issue> filter(List<Issue> issues) {
        return issues
                .stream()
                .filter(
                        issue -> issuesFilter.stream()
                                .noneMatch(
                                        issueFilter -> issueFilter.filter(issues).isEmpty()
                                )
                )
                .toList();
    }
}
