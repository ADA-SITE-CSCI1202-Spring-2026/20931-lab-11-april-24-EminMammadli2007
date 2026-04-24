public class Producer extends Thread {
    SharedResource resource;

    public Producer(SharedResource resource) {
        this.resource = resource;
    }

    public void run() {
        for(int i = 1; i <= 5; i++){
            resource.set(i);

            try {
                Thread.sleep(500);
            } 
            catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}