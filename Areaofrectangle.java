class Areaofrectangle {
float l;
float w;
float a;
void displayDetails(){
System.out.println("width:"+w );
System.out.println("length:"+l);
a=w*l;
System.out.println("area:"+a );

}
public static void main (String []args){
Areaofr a1= new Areaofr();
a1.l=5;
a1.w=5;
a1.displayDetails();
}}