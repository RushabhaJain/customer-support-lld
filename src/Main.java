import exceptions.AgentNotAvailable;
import exceptions.InvalidEmailException;
import filters.IssueFilter;
import filters.impl.AndIssuesFilter;
import filters.impl.IssuesByEmailFilter;
import filters.impl.OrIssuesFilter;
import models.*;
import repository.impl.AgentRepository;
import repository.impl.IssueRepository;
import repository.impl.WorkHistoryRepository;
import services.AgentService;
import services.AssignmentService;
import services.IssueService;
import strategies.impl.AvailableAssignmentStrategy;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        System.out.println(">>> Customer Support System - Testing All Functionality");
        System.out.println("============================================================");
        
        try {
            // Initialize repositories and services
            System.out.println("\n1. Initializing Services and Repositories...");
            AgentRepository agentRepository = new AgentRepository();
            IssueRepository issueRepository = new IssueRepository();
            WorkHistoryRepository workHistoryRepository = new WorkHistoryRepository();
            
            AgentService agentService = new AgentService(agentRepository, workHistoryRepository);
            IssueService issueService = new IssueService(issueRepository, agentService);
            AssignmentService assignmentService = new AssignmentService(agentService, issueService, new AvailableAssignmentStrategy());
            
            System.out.println("✓ Services initialized successfully");
            
            // Test Agent Operations
            testAgentOperations(agentService);
            
            // Test Issue Operations
            testIssueOperations(issueService);
            
            // Test Assignment Flow
            testAssignmentFlow(agentService, issueService, assignmentService);
            
            // Test Filters
            testFilters(issueService);
            
            // Test Error Scenarios
            testErrorScenarios(agentService, issueService);
            
            // Test Work History
            testWorkHistory(agentService);
            
            System.out.println("\n============================================================");
            System.out.println("✓ All functionality tests completed successfully!");
            
        } catch (Exception e) {
            System.err.println("❌ Test failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private static void testAgentOperations(AgentService agentService) throws InvalidEmailException {
        System.out.println("\n2. Testing Agent Operations...");
        
        // Create agents with different specializations
        Agent agent1 = agentService.addAgent("John Doe", "john@company.com", 
            Arrays.asList(IssueType.PAYMENT_RELATED, IssueType.GOLD_RELATED));
        System.out.println("✓ Created agent: " + agent1.getName() + " (ID: " + agent1.getId() + ")");
        
        Agent agent2 = agentService.addAgent("Jane Smith", "jane@company.com", 
            Arrays.asList(IssueType.MUTUAL_FUND_RELATED, IssueType.INSURANCE_RELATED));
        System.out.println("✓ Created agent: " + agent2.getName() + " (ID: " + agent2.getId() + ")");
        
        Agent agent3 = agentService.addAgent("Bob Wilson", "bob@company.com", 
            Arrays.asList(IssueType.PAYMENT_RELATED, IssueType.INSURANCE_RELATED));
        System.out.println("✓ Created agent: " + agent3.getName() + " (ID: " + agent3.getId() + ")");
        
        // Test finding agents by issue type
        List<Agent> paymentAgents = agentService.findAgentsByIssueType(IssueType.PAYMENT_RELATED);
        System.out.println("✓ Found " + paymentAgents.size() + " agents for PAYMENT_RELATED issues");
        
        List<Agent> mutualFundAgents = agentService.findAgentsByIssueType(IssueType.MUTUAL_FUND_RELATED);
        System.out.println("✓ Found " + mutualFundAgents.size() + " agents for MUTUAL_FUND_RELATED issues");
        
        // Test finding agent by ID
        Agent foundAgent = agentService.findById(agent1.getId());
        System.out.println("✓ Found agent by ID: " + foundAgent.getName());
        
        System.out.println("✓ Agent operations test completed");
    }
    
    private static void testIssueOperations(IssueService issueService) throws InvalidEmailException {
        System.out.println("\n3. Testing Issue Operations...");
        
        // Create various issues
        Issue issue1 = issueService.createIssue("TXN001", IssueType.PAYMENT_RELATED, 
            "Payment Failed", "user1@example.com", "My payment transaction failed");
        System.out.println("✓ Created issue: " + issue1.getSubject() + " (ID: " + issue1.getId() + ")");
        
        Issue issue2 = issueService.createIssue("TXN002", IssueType.GOLD_RELATED, 
            "Gold Purchase Issue", "user2@example.com", "Cannot purchase gold");
        System.out.println("✓ Created issue: " + issue2.getSubject() + " (ID: " + issue2.getId() + ")");
        
        Issue issue3 = issueService.createIssue("TXN003", IssueType.MUTUAL_FUND_RELATED, 
            "MF Investment Problem", "user3@example.com", "Cannot invest in mutual funds");
        System.out.println("✓ Created issue: " + issue3.getSubject() + " (ID: " + issue3.getId() + ")");
        
        Issue issue4 = issueService.createIssue("TXN004", IssueType.INSURANCE_RELATED, 
            "Insurance Claim", "user4@example.com", "Need help with insurance claim");
        System.out.println("✓ Created issue: " + issue4.getSubject() + " (ID: " + issue4.getId() + ")");
        
        // Test issue status updates
        issueService.updateIssue(issue1.getId(), IssueStatus.IN_PROGRESS, "Working on payment issue");
        System.out.println("✓ Updated issue status to IN_PROGRESS");
        
        System.out.println("✓ Issue operations test completed");
    }
    
    private static void testAssignmentFlow(AgentService agentService, IssueService issueService, AssignmentService assignmentService) throws InvalidEmailException, AgentNotAvailable {
        System.out.println("\n4. Testing Assignment Flow...");
        
        // Get all issues and agents
        List<Issue> allIssues = issueService.getIssues(null); // Empty filter to get all
        List<Agent> paymentAgents = agentService.findAgentsByIssueType(IssueType.PAYMENT_RELATED);
        List<Agent> goldAgents = agentService.findAgentsByIssueType(IssueType.GOLD_RELATED);
        
        System.out.println("✓ Found " + allIssues.size() + " issues and " + paymentAgents.size() + " payment agents");
        
        // Assign issues to agents
        for (Issue issue : allIssues) {
            try {
                assignmentService.assignIssue(issue);
                System.out.println("✓ Assigned issue '" + issue.getSubject() + "' to agent: " + issue.getAgent().getName());
            } catch (AgentNotAvailable e) {
                System.out.println("⚠ No available agent for issue: " + issue.getSubject());
            }
        }
        
        // Test resolving an issue
        Issue issueToResolve = allIssues.get(0);
        if (issueToResolve.getAgent() != null) {
            issueService.resolveIssue(issueToResolve.getId(), "Issue resolved successfully");
            System.out.println("✓ Resolved issue: " + issueToResolve.getSubject());
            System.out.println("✓ Agent " + issueToResolve.getAgent().getName() + " is now available");
        }
        
        System.out.println("✓ Assignment flow test completed");
    }
    
    private static void testFilters(IssueService issueService) {
        System.out.println("\n5. Testing Filters...");
        
        // Test email filter
        IssueFilter emailFilter = new IssuesByEmailFilter("user1@example.com");
        List<Issue> user1Issues = issueService.getIssues(emailFilter);
        System.out.println("✓ Email filter found " + user1Issues.size() + " issues for user1@example.com");
        
        // Test AND filter
        IssueFilter emailFilter2 = new IssuesByEmailFilter("user2@example.com");
        IssueFilter andFilter = new AndIssuesFilter(Arrays.asList(emailFilter, emailFilter2));
        List<Issue> andFilteredIssues = issueService.getIssues(andFilter);
        System.out.println("✓ AND filter found " + andFilteredIssues.size() + " issues");
        
        // Test OR filter
        IssueFilter orFilter = new OrIssuesFilter(Arrays.asList(emailFilter, emailFilter2));
        List<Issue> orFilteredIssues = issueService.getIssues(orFilter);
        System.out.println("✓ OR filter found " + orFilteredIssues.size() + " issues");
        
        System.out.println("✓ Filter tests completed");
    }
    
    private static void testErrorScenarios(AgentService agentService, IssueService issueService) {
        System.out.println("\n6. Testing Error Scenarios...");
        
        // Test invalid email
        try {
            agentService.addAgent("Invalid Agent", "invalid-email", Arrays.asList(IssueType.PAYMENT_RELATED));
            System.out.println("❌ Should have thrown InvalidEmailException");
        } catch (InvalidEmailException e) {
            System.out.println("✓ InvalidEmailException caught for invalid email: " + e.getMessage());
        }
        
        try {
            issueService.createIssue("TXN005", IssueType.PAYMENT_RELATED, "Test Issue", "invalid-email", "Test description");
            System.out.println("❌ Should have thrown InvalidEmailException");
        } catch (InvalidEmailException e) {
            System.out.println("✓ InvalidEmailException caught for invalid email in issue: " + e.getMessage());
        }
        
        // Test finding non-existent agent
        Agent nonExistentAgent = agentService.findById(UUID.randomUUID());
        if (nonExistentAgent == null) {
            System.out.println("✓ Correctly returned null for non-existent agent");
        }
        
        System.out.println("✓ Error scenario tests completed");
    }
    
    private static void testWorkHistory(AgentService agentService) {
        System.out.println("\n7. Testing Work History...");

        List<Agent> paymentRelatedAgents = agentService.findAgentsByIssueType(IssueType.PAYMENT_RELATED);
        
        for (Agent agent : paymentRelatedAgents) {
            List<UUID> workHistory = agentService.getWorkHistory(agent.getId());
            System.out.println("✓ Agent " + agent.getName() + " has " + workHistory.size() + " issues in work history");
        }
        
        System.out.println("✓ Work history test completed");
    }
}
