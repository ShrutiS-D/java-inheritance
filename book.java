class hello{
    public static void main(String a[]){
        System.out.println("hello chimno");

    //     book obj=new book();
    //    int answer= obj.calculate_price(50,5);
    //     System.out.println(answer);
        // obj.author();
        // obj.name();
        // book obj1=new book();
      
        // obj1.name();
        book obj1 =new book("suresh","red",30,3);
        obj1.display();
        book obj2 =new book("ramesh", "andu gandu",50,2);
        obj2.display();
        System.out.println(obj2.name);
        // int answer =obj1.calculate_price(50,5);
     
        // System.out.println(answer);
        // int answer2 =obj2.calculate_price(50,5);
     
        // System.out.println(answer2);
        

    }
}
class book{
    

    public String author;

        //System.out.println("suresh dagade");
    
    public  String name;
    public int no_page;
    public int price_per_page;
       // System.out.println("andu gandu");
    book(String a,String n,int p,int pp){
        author=a;
        name=n;
        no_page=p;
        price_per_page=pp;

    }
    void display(){
        System.out.println("author :"+ author );
        System.out.println("name : "+ name);
        System.out.println("price of book "+  no_page*price_per_page );
    }
 
    // public int calculate_price(int no_page,int price_per_page){
    //     int price=no_page*price_per_page;
    //     return price;

    // }   
}