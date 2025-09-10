package assignment;
import java.util.*;

public class ATSAppMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ATSService service = new ATSService();

        while (true) {
            System.out.println("\n===== Recruitment ATS Menu =====");
            System.out.println("1. Add Job");
            System.out.println("2. Add Applicant");
            System.out.println("3. Apply for Job");
            System.out.println("4. Advance Application Stage");
            System.out.println("5. Print Job Pipeline");
            System.out.println("6. Rank Applicants by Score");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Enter JobId, Title, Dept, Location: ");
                    int jid = sc.nextInt(); sc.nextLine();
                    String title = sc.nextLine();
                    String dept = sc.nextLine();
                    String loc = sc.nextLine();
                    service.addJob(new Job(jid, title, dept, loc));
                    break;

                case 2:
                    System.out.print("Enter AppId, Name, Email, Experience, Type(tech/nontech): ");
                    int aid = sc.nextInt(); sc.nextLine();
                    String name = sc.nextLine();
                    String email = sc.nextLine();
                    int exp = sc.nextInt(); sc.nextLine();
                    String type = sc.nextLine();
                    System.out.print("Enter skills (comma separated): ");
                    String[] skillArr = sc.nextLine().split(",");
                    List<String> skills = Arrays.asList(skillArr);

                    Applicant a = type.equalsIgnoreCase("tech") ?
                            new TechApplicant(aid, name, email, exp, skills) :
                            new NonTechApplicant(aid, name, email, exp, skills);

                    service.addApplicant(a);
                    break;

                case 3:
                    System.out.print("Enter AppId and JobId: ");
                    int apid = sc.nextInt();
                    int jobid = sc.nextInt();
                    Applicant ap = null;
                    Job jb = null;
                    for (Applicant ax : service.getApplicants()) if (ax.getAppId() == apid) ap = ax;
                    for (Job j : service.getJobs()) if (j.getJobId() == jobid) jb = j;
                    if (ap != null && jb != null) service.apply(ap, jb);
                    else System.out.println("Invalid Applicant or Job ID!");
                    break;

                case 4:
                    System.out.print("Enter ApplicantId for stage advance: ");
                    int aidStage = sc.nextInt();
                    for (Application app : service.getApplications()) {
                        if (app.getApplicant().getAppId() == aidStage) {
                            app.advanceStage();
                            app.printApplication();
                        }
                    }
                    break;

                case 5:
                    System.out.print("Enter JobId: ");
                    int jId = sc.nextInt();
                    for (Job j : service.getJobs()) {
                        if (j.getJobId() == jId) service.printPipeline(j);
                    }
                    break;

                case 6:
                    service.rankByScore();
                    break;

                case 7:
                    System.out.println("Exiting ATS...");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}
