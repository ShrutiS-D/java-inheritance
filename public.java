class car {
    public void speed(){
        System.out.println("speed of car is 100");
    }
    
}
class swift extends car{
     void sew(){
        System.out.println("my name is shruti");
        car c=new car();
        c.speed();

}
}
class test{
    public static void main(String a[]){
        swift s=new swift();
       s.sew();
        
    }
    
}