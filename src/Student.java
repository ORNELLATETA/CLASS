public class Student {

private String name;
private int age;
private char gender;
//constructor should have the same name o f class name
public Student (String fullname,int Age,char gender){
    this.name=fullname;
    this.age=Age;
    this.gender=gender;

}
public Student(){}
   @Override
   public String toString(){
    return "names="+name+ ",Age="+age+",gender="+gender;
   }


}

