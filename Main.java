//Arrays of Objects

class Student{
    String name;
    int rollno;
    int marks;
}
public class Main {
    public static void main(String[] args) {

        Student s1=new Student();

        s1.name="Atul";
        s1.rollno=1;
        s1.marks=89;

        Student s2=new Student();

        s2.name="Shivam";
        s2.rollno=2;
        s2.marks=91;

        Student s3=new Student();

        s3.name="musk";
        s3.rollno=3;
        s3.marks=83;

        Student  a[]=new Student[3];

        a[0]=s1;
        a[1]=s2;
        a[2]=s3;


        for(int i=0;i<a.length;i++){
            System.out.println(a[i].name+" : "+a[i].marks);
        }




    }
}