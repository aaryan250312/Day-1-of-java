class student {
int roll_no;
String name;
void displayDetails(){
System.out.println("roll number:"+ roll_no);
System.out.println("name:"+ name);
}
public static void main (String []args){
student s1= new student();
s1.roll_no=101;
s1.name="Rahul";
s1.displayDetails();
}}