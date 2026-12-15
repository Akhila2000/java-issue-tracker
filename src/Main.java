//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        int issueId = 101;
        String issueTitle = "Login Failure";
        String issueDescription = "User unable to login";
        String priority = "HIGH";
        String assignee = "Developer";
        String status = "OPEN";
        boolean isResolved = false;
        double estimatedHours = 2.5;
        String reporterName = "Akhila";
        int defectCount = 5;
        char severity = 'H';
        float actualHours = 3.5f;

        System.out.println("=========================");
        System.out.println(" ISSUE TRACKING SYSTEM ");
        System.out.println("=========================");
        System.out.println("Welcome to solve issues");

        System.out.println("Issue ID: " + issueId);
        System.out.println("Title: " + issueTitle);
        System.out.println("Description: " + issueDescription);
        System.out.println("Priority: " + priority);
        System.out.println("Assignee: " + assignee);
        System.out.println("Status: " + status);
        System.out.println("Resolved: " + isResolved);
        System.out.println("Estimated Hours: " + estimatedHours);
        System.out.println("Reporter Name: " + reporterName);
        System.out.println("Defect Count: " + defectCount);
        System.out.println("Severity: " + severity);
        System.out.println("Actual Hours: " + actualHours);

        status = "CLOSED";
        isResolved = true;

        System.out.println(" \nUPDATED DETAILS ");
        System.out.println("=========================");
        System.out.println("Status: " + status);
        System.out.println("Resolved: " + isResolved);
        }
    }