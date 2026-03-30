public class Toaster {
    private boolean on = false;
    
    public void toast() {
        if (!on) {
            on = true;
            System.out.println(" TOASTER ON - 45s toasting...");
            new Thread(() -> {
                for (int i = 1; i <= 45; i++) {
                    if (!on) {
                        System.out.println(" TOASTER CANCELLED at " + i + "s");
                        return;
                    }
                    try { Thread.sleep(1000); } catch(Exception e) {}
                    System.out.println("Toasting: " + i + "/45s");
                }
                on = false;
                System.out.println(" TOASTER auto OFF - toast popped!");
            }).start();
        }
    }
    
    public void cancel() {
        if (on) {
            on = false;
            System.out.println(" TOASTER CANCEL button - OFF + popped!");
        }
    }
}
