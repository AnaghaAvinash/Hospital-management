package hospital.thread;

public class AppointmentThread extends Thread {

    private static int slots = 2; // total slots
    private String patientName;

    public AppointmentThread(String patientName) {
        this.patientName = patientName;
    }

    @Override
    public void run() {
        synchronized (AppointmentThread.class) {
            if (slots > 0) {
                System.out.println(patientName + " appointment booked.");
                slots--;
            } else {
                System.out.println(patientName + " appointment failed. No slots.");
            }
        }
    }

    public static int getRemainingSlots() {
        return slots;
    }
}
