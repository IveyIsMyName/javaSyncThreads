public class PrintTask {
    private static final Object lock = new Object();

    public static void print(String text){
        synchronized (lock){
            for (int i = 0; i < text.length(); i++){
                System.out.println(text.charAt(i));
            }
            System.out.println();
        }
    }
}
