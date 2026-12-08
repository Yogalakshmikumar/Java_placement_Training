public class logical {
    public static void main(String[] args){
        int age = 29;
        boolean has_vote_id = true;
        System.out.println("AND operator: "+(age >18 && has_vote_id));
        System.out.println("OR operator:" +(age > 18 || has_vote_id));
        System.out.println("NOT operator: "+(!has_vote_id));

                    // ASSIGNMENT OPERATOR //

        int a = 70;
        System.out.println("Addition: "+ (a+=20));
        System.out.println("Subtration: "+(a-=40));
        System.out.println("Multiplication: "+(a*=3));
        System.out.println("Division: "+(a/=4));
        System.out.println("Modulo: "+(a%=6));

                    // UNARY OPERATOR // 

        int b = 89;
        System.out.println(+b);
        System.out.println(-b);
        System.out.println(++b);
        System.out.println(--b);
        System.out.println(b++);
        System.out.println(b--);
        System.out.println(b);
        int c = 6;
        int d = --c;
        System.out.println(c);
        System.out.println(d);
        int e =4;
        int f= e--;
        System.out.println(e);
        System.out.println(f);

    }
    
}
