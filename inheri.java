class car{
    public void run(){
        System.out.println("car is electric");
    }
}
class shr{
    void nk(){
        System.out.println("shruti");
        car c=new car();
        c.run();
    }
}
class BMW extends car{
    void feature(){
        System.out.println("BMW is my favourite car");
    }
}
class test{
    public static void main(String a[]){
        BMW B=new BMW();
        B.feature();
       B.run();
       shr n=new shr();
       n.nk();
    }
}
//private