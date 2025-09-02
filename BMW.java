interface engine{
    void start();
}
interface musical{
    void playmusic();
}

public class BMW implements engine , musical{
     public void start(){
        System.out.println("engine start the car");
    }
     public void playmusic(){
         System.out.println("BMW have a play music");
    }
}

class test {
    public static void main(String a[]){
        BMW B=new BMW();
        B.start();
        B.playmusic();
    }
}