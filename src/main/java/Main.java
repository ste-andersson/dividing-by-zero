public class Main {
    public static void main(String[] args) {

        try {
            int c = 30 / 0;
        }catch(ArithmeticException e){
            System.out.println("You're trying to divide by 0!");
        }finally{
            System.out.println("Division is fun!");
        }
    }
}
