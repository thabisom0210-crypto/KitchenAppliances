public class Oven {
    private int target = 0;
    private int temp = 0;
    private String mode = "OFF";
    
    public void setTargetTemp(int t) {
        target = t;
        System.out.println(" OVEN target: " + t + "°C");
        heat();
    }
    
    public void setMode(String m) {
        mode = m;
        System.out.println(" OVEN mode: " + m);
        heat();
    }
    
    private void heat() {
        new Thread(() -> {
            while (mode != "OFF" || temp > 0) {
                if (mode == "OFF") {
                    if (temp > 0) {
                        temp--;
                        System.out.println("  OVEN cooling: " + temp + "°C");
                    }
                } else {
                    int speed = (mode.equals("bake")) ? 2 : 
                               (mode.equals("grill")) ? 3 : 5;
                    if (temp < target) {
                        temp = Math.min(target, temp + speed);
                        System.out.println("  OVEN " + mode + ": " + temp + "/" + target + "°C");
                        if (temp >= target) {
                            System.out.println(" OVEN target reached - OFF");
                            mode = "OFF";
                        }
                    }
                }
                try { Thread.sleep(1000); } catch(Exception e) {}
            }
        }).start();
    }
}
