import java.util.Scanner;
class Main{
    int x,n;

    Main(){
        Scanner sc =new Scanner(System.in);

        System.out.println("Enter x:");
        x = sc.nextInt();

        System.out.println("Enter n:");
        n = sc.nextInt();
    }

    public void print()
    {
        int result = 1;
        System.out.println(x+"");

    for(int i =1;i<=n;i++){
        result = result*x;
        System.out.println(result+"");
    }
    }
    public static void main(String[] args) {
        Main obj = new Main();
        obj.print();
    }
}