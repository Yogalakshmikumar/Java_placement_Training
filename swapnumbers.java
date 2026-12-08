public class swapnumbers {
    public static void main(String[] args){
        int a = 10;
        int b = 20;
        int temp = b;
        b = a;
        a = temp;
        System.out.println(a);
        System.out.println(b);
        int[] marks = {93,97,98,92,91};
        int total = marks[0]+marks[1]+marks[2]+marks[3]+marks[4];
        double average = total/marks.length;
        System.out.println("Total: "+total);
        System.out.println("Average :"+average);
    }
    
}
