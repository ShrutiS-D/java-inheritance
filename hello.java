 class calculator {
    public int add(int n1, int n2){
        int r=n1+n2;
        return r;
    }
    public String myname(String n){
        System.out.println("my name is  " + n);
        return n;
    }
 }
 class hello{
    public static void main(String args[]){
        calculator obj =new calculator();
        int result =obj.add(2,2);
        System.out.println(result);
        obj.myname("shruti");

    }
   
 }