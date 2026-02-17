import java.util.*;
import java.util.Scanner;
public class StudentGradeBook{
static Scanner z = new Scanner( System.in);
   public static void main(String[] args){
      System.out.println("Welcome to the StudentGradeBook");
      System.out.println("This GradeBook ofer you many choses, but first you should tell how many\n" +
                         "students do you have and how many courses");
                         
      System.out.println("How many students are there:");
        int n=z.nextInt();
      System.out.println("How many courses do they have:");
        int x=z.nextInt();
        ArrayList<String> courses = new ArrayList<>();
        System.out.println("Name those courses:");
        String course;
        z.nextLine();
        for( int j=0; j<x; j++){
         course=z.nextLine();
         courses.add(course);
         }

        ArrayList<String> names = new ArrayList<>();
        double[][] scores = new double[n][x];      
      
        for(int i=0; i<n; i++){
           System.out.print("Student " + (i+1) + " name: ");
           String s=z.nextLine();
           names.add(s);
           System.out.println();
           for( int j=0; j<x; j++){
              System.out.print("\t\tScore of " + courses.get(j) + " course: ");
              double score = z.nextDouble();
              z.nextLine();     
              while(score<0 || score>100){
                  System.out.print("Error: score can only be between 0 and 100: ");
                  score = z.nextDouble();
                  z.nextLine();
              }
              scores[i][j]=score;
             System.out.println();
           }
        }
        
      System.out.println("You graded students sucessfly.\n"+
                         "Now what do you want to do?"); 
      System.out.println("Enter CSG to change score of a student.");
      System.out.println("Enter AVG to get average.");
      System.out.println("Enter GSL to get the GradeStudentList.");
      System.out.println("Enter EXIT to leave this app.");
      String striing="EXIT";
      String inputt=z.next().toUpperCase();
   
      while(!(striing.equals(inputt))){
         switch(inputt){ 
            case "AVG" :
                SGBook gradeBook = new SGBook( names, scores, n, x);
                gradeBook.getStudents();
            
                System.out.println("Average is out knew\n"+
                      "Now what do you want to do?");                          
                inputt=z.next().toUpperCase();
            break;
            case "GSL" : 
                System.out.print("\tStudent \t\t ");
                       for( int j=0; j<x; j++){
                System.out.print("\t\t"+courses.get(j)+"\t\t ");}
                System.out.println();
            
                for(int i=0; i<n; i++){
                  System.out.print((i+1)+" " +names.get(i)+" \t\t");
                  for( int j=0; j<x; j++){
                     System.out.print(scores[i][j]+"\t\t"+"\t\t");}
                  System.out.println();
                }
                System.out.println("\nList is out knew\n"+
                                      "Now what do you want to do?");
                inputt=z.next().toUpperCase();
            break;
            case "CSG" : 
               System.out.println("Which student grade do you want to change?");
               int studentChange=z.nextInt();
               System.out.println("Which course score do you want to change?");
               z.nextLine();
               String scoreChange=z.nextLine();
               for(int i=0; i<courses.size();i++){
               if(scoreChange.equals(courses.get(i))){
               System.out.println("Change " + names.get(studentChange-1) + " score for "+ courses.get(i) + " with what?");
               scores[studentChange-1][i]=z.nextInt();}}
               System.out.println("\nYou changed "+names.get(studentChange-1)+"'s grade sucessfly.\n"+
                                 "Now what do you want to do?");
            

               inputt=z.next().toUpperCase();
            break;
            default:
            System.out.println("You are wrong plese try another way from the test that is given in the start!");
            inputt=z.next().toUpperCase();
         }
      }
   }
}
