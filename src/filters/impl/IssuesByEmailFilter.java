package filters.impl;

import filters.IssueFilter;
import models.Issue;

import java.util.List;

public class IssuesByEmailFilter implements IssueFilter {

    private final String email;

    public IssuesByEmailFilter(String email) {
        this.email = email;
    }

    @Override
    public List<Issue> filter(List<Issue> issues) {
        return issues
                .stream()
                .filter(
                        issue -> issue
                                .getEmail()
                                .equals(email)
                )
                .toList();
    }
}
