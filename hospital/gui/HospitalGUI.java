package hospital.gui;
import hospital.patient.Patient;
import java.awt.*;
import java.awt.event.*;

import hospital.main.HospitalApp;
import hospital.thread.AppointmentThread;

public class HospitalGUI extends Frame implements ActionListener {

    Button bookBtn;

    public HospitalGUI() {
        setTitle("Hospital Management GUI");
        setSize(300, 200);
        setLayout(new FlowLayout());

        bookBtn = new Button("Book Appointment");
        bookBtn.addActionListener(this);

        add(bookBtn);

        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (HospitalApp.patients.isEmpty()) {
            System.out.println("Enter patient details first in terminal!");
            return;
        }

        // Book the latest patient in list who hasn’t booked yet
        Patient p = HospitalApp.patients.get(HospitalApp.patients.size() - 1);
        String name = p.getName();

        AppointmentThread t = new AppointmentThread(name);
        t.start();
        try {
            t.join(); // wait for booking
        } catch (InterruptedException ex) {
            ex.printStackTrace();
        }

        HospitalApp.appointmentDone = true;
        System.out.println("Appointment booked for " + name + " successfully!");
    }
}
