import java.util.*;
class Quiz{
public static void main(String args[]){
Scanner obj=new Scanner(System.in);
int Score=0,one,two,three,four,five;
System.out.println("1 : Who introduced Java? ");
System.out.println("1) Bill Gates"); 
System.out.println("2) Dennis Ritchie ");
System.out.println("3) James Gosling ");
System.out.println("4) Guido van Rossum ");
one=obj.nextInt();
if(one==3){
System.out.println("Correct");
Score++;
}
else{
System.out.println("Wrong");
}
System.out.println("\n 2 : Which is not a feature of Java?");
System.out.println("1) Platform Independent");
System.out.println("2) Object Oriented ");
System.out.println("3) Pointer Support");
System.out.println("4) Secure ");
two=obj.nextInt();
if(two==3){
System.out.println("Correct");
Score++;
}
else{
System.out.println("Wrong");
}
System.out.println("\n 3: Which keyword is used to inherit a class in Java?");
System.out.println("1) implements");
System.out.println("2) inherits");
System.out.println("3) extends");
System.out.println("4) super");
three=obj.nextInt();
if(two==3){
System.out.println("Correct");
Score++;
}
else{
System.out.println("Wrong");
}
System.out.println("\n 4: Which package is imported for Scanner class?");
System.out.println("1) java.io");
System.out.println("2) java.util");
System.out.println("3) java.lang");
System.out.println("4) java.net");
four=obj.nextInt();
if(four==2){
System.out.println("Correct");
Score++;
}
else{
System.out.println("Wrong");
}
System.out.println("\n 5: Which loop is guaranteed to execute at least once?");
System.out.println("1) do-while");
System.out.println("2) for");
System.out.println("3) while");
System.out.println("4) nested loop");
five=obj.nextInt();
if(four==2){
System.out.println("Correct");
Score++;
}
else{
System.out.println("Wrong");
}
System.out.println("\n Your score = " + Score + "/5");
if(Score==5){
System.out.println("Excellent");
}
else if(2 < Score && Score < 5){
System.out.println("God job");	
}
else{
System.out.println("Try again");
}
}}
