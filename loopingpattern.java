public class loopingpattern {
    public static void main(String[] args){

                 // star pattern //


        int n=5;
        for (int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }

        //  number pattern //

        int a=5;
        for(int b=a;b<=a && b>=1;b--){
            for(int c=1; c<=b; c++){
                System.out.print(c);
            }
            System.out.println();
        }
    }
}
