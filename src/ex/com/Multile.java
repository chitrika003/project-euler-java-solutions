package ex.com;

public class Multile {
   static int multipleof5and3(){
        int sum=0;
        for(int i=0;i<1000;i++)
        {
           if(i%3==0||i%5==0){
               sum=sum+i;
           }
        }
        return sum;
    }

    public static void main(String[] args) {
        System.out.println( multipleof5and3());
    }
}
