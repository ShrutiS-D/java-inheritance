class color{
    protected void red(){
        System.out.println("red alert");
    }
    public void green(){
        System.out.println("green alert");
    }
}
class animal extends color{
    void dog(){
        System.out.println("hello animals");
        
        red();
        green();
    }
}
class bird{
    void peacock(){
        System.out.println("peacock is very beautiful");
       color c= new color();
      // c.red();
       c.green();
    }
}


class test{
    public static void main(String a[]){
        animal ab =new animal();
        ab.dog();
        bird b=new bird();
        b.peacock();
    }
}