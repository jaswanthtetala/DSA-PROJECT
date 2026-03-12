import java.util.*;

class Question {
    String question;
    String[] options;
    int correct;

    Question(String q, String[] op, int c) {
        question = q;
        options = op;
        correct = c;
    }
}

public class SmartSecureOnlineExam {

    static ArrayList<Question> questionBank = new ArrayList<>();
    static Queue<String> studentQueue = new LinkedList<>();
    static Stack<Integer> answerStack = new Stack<>();
    static HashMap<String, Integer> results = new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    
    static void loadQuestions() {

        questionBank.add(new Question(
                "Which data structure uses FIFO?",
                new String[]{"Stack","Queue","Tree","Graph"},2));

        questionBank.add(new Question(
                "Which data structure uses LIFO?",
                new String[]{"Stack","Queue","Array","Graph"},1));

        questionBank.add(new Question(
                "Time complexity of Binary Search?",
                new String[]{"O(n)","O(log n)","O(n^2)","O(1)"},2));

        questionBank.add(new Question(
                "Which algorithm finds shortest path?",
                new String[]{"Bubble Sort","Dijkstra","Insertion Sort","Selection Sort"},2));

        questionBank.add(new Question(
                "Which sorting algorithm is fastest average case?",
                new String[]{"Bubble Sort","Quick Sort","Selection Sort","Insertion Sort"},2));
    }

    
    static void addQuestion() {

        sc.nextLine();

        System.out.print("Enter Question: ");
        String q = sc.nextLine();

        String[] options = new String[4];

        for(int i=0;i<4;i++) {
            System.out.print("Enter option "+(i+1)+": ");
            options[i] = sc.nextLine();
        }

        System.out.print("Enter correct option (1-4): ");
        int correct = sc.nextInt();

        questionBank.add(new Question(q,options,correct));

        System.out.println("Question Added Successfully!");
    }

    
    static void startExam(String student) {

        int score = 0;

        Collections.shuffle(questionBank); // random questions

        System.out.println("\nExam Started for: "+student);

        for(int i=0;i<questionBank.size();i++) {

            Question q = questionBank.get(i);

            System.out.println("\nQ"+(i+1)+": "+q.question);

            for(int j=0;j<4;j++)
                System.out.println((j+1)+". "+q.options[j]);

            System.out.print("Enter Answer: ");
            int ans = sc.nextInt();

            answerStack.push(ans);

            if(ans==q.correct)
                score++;
        }

        results.put(student,score);

        System.out.println("\nExam Finished");
        System.out.println("Score: "+score+"/"+questionBank.size());
    }

    // Student login
    static void studentLogin() {

        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        studentQueue.add(name);

        System.out.println("Added to Exam Queue");

        startExam(studentQueue.poll());
    }

    // View results
    static void viewResults() {

        System.out.println("\n--- Student Results ---");

        for(String name : results.keySet()) {

            System.out.println(name+" : "+results.get(name));
        }
    }

    // Admin panel
    static void adminPanel() {

        int choice;

        do {

            System.out.println("\n--- Admin Panel ---");
            System.out.println("1 Add Question");
            System.out.println("2 View Questions");
            System.out.println("3 View Results");
            System.out.println("4 Back");

            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    addQuestion();
                    break;

                case 2:

                    for(Question q:questionBank)
                        System.out.println(q.question);

                    break;

                case 3:
                    viewResults();
                    break;
            }

        }while(choice!=4);
    }

    public static void main(String[] args) {

        loadQuestions();

        int choice;

        do {

            System.out.println("\n===== SMART SECURE ONLINE EXAM SYSTEM =====");
            System.out.println("1 Admin Login");
            System.out.println("2 Student Login");
            System.out.println("3 Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch(choice) {

                case 1:

                    sc.nextLine();
                    System.out.print("Enter Admin Password: ");
                    String pass = sc.nextLine();

                    if(pass.equals("admin123"))
                        adminPanel();
                    else
                        System.out.println("Wrong Password");

                    break;

                case 2:
                    studentLogin();
                    break;

                case 3:
                    System.out.println("System Closed");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        }while(choice!=3);
    }
}