public class program3static {
    static String compy = "TCS";
    String name;

    program3static(String n ){
        name=n;
    }
    void display(){
        System.out.println(name+"work"+compy);
    }
    public static void main(String[]args){
        program3static e1 = new program3static("Aman");
        program3static e2 = new program3static("amit");

        e1.display();
        e2.display();
    }
}
