package ex.com;

public class Fact {
    static int fact(){
int sum=0;
        int a=1;
        int b=2;
        int i=1;
        int c=0;
        while(b<=4000000){
           if(b%2==0){
              sum=sum+b;
           }
            c =a+b;
            a=b;
            b=c;

        }
        return sum;




    }

    public static void main(String[] args) {
        System.out.println(fact());
    }
}
