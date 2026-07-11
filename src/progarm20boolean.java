public class progarm20boolean {
    public static void main(String[]args){
        int a= 8;
        int b = 12;

        boolean isGreater = a>b;
        boolean isLess =  a<b;

        boolean andResult = isGreater && isLess;
        boolean orResult = isGreater || isLess;

        System.out.println(a+">"+b+"="+isGreater);
        System.out.println(a+"<"+b+"="+isLess);
        System.out.println("(" + a + " > " + b + ") AND (" + a + " < " + b + ") = " + andResult);
        System.out.println("(" + a + " > " + b + ") OR (" + a + " < " + b + ") = " + orResult);
    }
}
