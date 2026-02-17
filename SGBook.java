import java.util.*;
import java.util.Scanner;
public class SGBook{
     Scanner z = new Scanner( System.in);
     private String[] letterGrade = {"A", "B", "C", "D", "F", "Fail"};
     private ArrayList<String> names = new ArrayList<>();
     private double[][] scores;
  
   public SGBook(ArrayList<String> studentNames, double[][] studentScores, int m, int k){
     this.names = studentNames;
     this.scores = studentScores;
     for( int i=0; i<m; i++){
        for(int j=0; j<k; j++){ 
          scores[i][j] = studentScores[i][j];
        }
     }
   }
       
   public String getName(int studentIndex){
     return names.get(studentIndex);
   }
        
   public double getAverage(int studentIndex){
     double total=0;
     for(int i=0; i<scores[studentIndex].length; i++){
        total = total + scores[studentIndex][i];} 
     return (total/scores[studentIndex].length);
   }
        
   public String getLetterGrade(double avgScore){
     String avg=" ";
     if(avgScore > 90 && avgScore <=100){
       avg=letterGrade[0];
       return avg;
      } else if(avgScore > 80 && avgScore <=90){
         avg=letterGrade[1];
         return avg;
      } else if(avgScore > 70 && avgScore <=80){
         avg=letterGrade[2];
         return avg;
      } else if(avgScore > 60 && avgScore <=70){
         avg=letterGrade[3];
         return avg;
      } else if(avgScore > 50 && avgScore <=60){
         avg=letterGrade[4];
         return avg;
      } else if(avgScore > 0 && avgScore <=50){
         avg=letterGrade[5];
         return avg;
      }  
      return avg;   
   }
   
   public void getStudents(){
     for(int i=0; i<names.size(); i++){   
     System.out.println("\nStudent #" + (i+1)
             +"\n\t\tName: " + names.get(i)
             +"\n\t\tAverage: " + getAverage(i) + "%"
             +"\n\t\tGrade: " + getLetterGrade(getAverage(i))
             +"\n\n");}
   }
   
}
