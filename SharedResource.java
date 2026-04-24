public class SharedResource {
    int value;
    boolean bChanged = false;

    // Consumer method
    public synchronized int get() {
        while(!bChanged){
            try{
                wait(); // wait until producer sets value
            } 
            catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Consumed: " + value);
        bChanged = false;

        notify(); // notify producer
        return value;
    }

    // Producer method
    public synchronized void set(int value) {
        while(bChanged){
            try{
                wait(); // wait until the value is consumed
            } 
            catch (InterruptedException e){
                e.printStackTrace();
            }
        }

        this.value = value;
        System.out.println("Produced: " + value);
        bChanged = true;

        notify(); // notify consumer
    }
}