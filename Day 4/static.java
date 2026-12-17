class Main{
    static int i;
    public void display()
    {
        i +=1;
        System.out.println(i);
    }
    static void call(Main o){
        o.display();
        
    }
}