public class Person {
    private String name;
    private int age;
    Person(){

    }
    Person(String name,int age){
        if(name ==  null || name.trim().isEmpty()){
            throw new IllegalArgumentException("invalid name");
        }
        this.name=name;
        if(age <= 0){
          throw new IllegalArgumentException("invalid age");
        }
        this.age=age;
    }
    public void setName(String name){
      this.name=name;
    }
    public void setAge(int age){
      this.name=name;
    }
    public String getName(){
      return this.name;
    }
    public int getAge(){
      return this.age;
    }
    
}