public class QuestionService {

    Questions[] questions = new Questions[5];

    public QuestionService(){
        questions[0] = new Questions(1, "What is the capital of France?", "Berlin", "Madrid", "Paris", "Rome", "Paris");
        questions[1] = new Questions(2, "What is 2 + 2?", "3", "4", "5", "6", "4");
        questions[2] = new Questions(3, "What is the largest ocean?", "Atlantic", "Indian", "Arctic", "Pacific", "Pacific");
        questions[3] = new Questions(4, "What is the smallest planet?", "Earth", "Mars", "Mercury", "Venus", "Mercury");
        questions[4] = new Questions(5, "What is the hardest natural substance?", "Gold", "Iron", "Diamond", "Quartz", "Diamond");
    }


    public void displayQuestions(){

        for(Questions q : questions){
            System.out.println(q.getId() + ". " + q.getQuestion());
            System.out.println("a) " + q.getOpt1());
            System.out.println("b) " + q.getOpt2());
            System.out.println("c) " + q.getOpt3()); 
            System.out.println("d) " + q.getOpt4());
            System.out.println();
        }
        System.out.println("Thank you for participating!");

    }
    
}
