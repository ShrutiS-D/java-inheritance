class home{
    private void room(){
        System.out.println("2 rooms are there");
    }
    public void furniture(){
         System.out.println("all type furniture are avaible");

    }
}
class bangla extends home{
    void add(){
         System.out.println("hello");
         home h=new home();
        // h.room();
         h.furniture();

    }
}
class test{
    public static void main(String a[]){
        bangla b=new bangla();
        b.add();
    }
}