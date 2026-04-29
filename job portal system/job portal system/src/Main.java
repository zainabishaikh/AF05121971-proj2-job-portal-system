

	import java.util.Scanner;

	public class Main {
	    public static void main(String[] args) throws Exception {

	        JobDAO dao = new JobDAO();
	        Scanner sc = new Scanner(System.in);

	        while (true) {

	            System.out.println("\n1.Register 2.Login 3.Add Job 4.View Jobs 5.Apply Job 6.Exit");
	            int ch = sc.nextInt();

	            switch (ch) {

	                case 1:
	                    System.out.println("Name Email Password:");
	                    dao.register(new User(sc.next(), sc.next(), sc.next()));
	                    break;

	                case 2:
	                    System.out.println("Email Password:");
	                    System.out.println(dao.login(sc.next(), sc.next()));
	                    break;

	                case 3:
	                    System.out.println("Title Company Location Salary:");
	                    dao.addJob(new Job(sc.next(), sc.next(), sc.next(), sc.nextDouble()));
	                    break;

	                case 4:
	                    dao.viewJobs();
	                    break;

	                case 5:
	                    System.out.println("UserId JobId:");
	                    dao.apply(sc.nextInt(), sc.nextInt());
	                    break;

	                case 6:
	                    System.exit(0);
	            }
	        }
	    }
	}

