import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

public class TextFrame extends JFrame {
    List<Calculable> calculables = new ArrayList<>();

    TextFrame()
    {
        super("Hotel Reservation System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 450);

        JPanel panel = new JPanel();
        panel.setBackground(Color.GRAY);
        panel.setPreferredSize(new Dimension(500, 450));
        panel.setLayout(null);
        add(panel);

        JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setHighlighter(null);
        textArea.setBackground(Color.WHITE);
        textArea.setBounds(20, 75, 450, 300);
        textArea.setLayout(new BorderLayout());
        panel.add(textArea);

        JMenuBar menuBar = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenuItem exit = new JMenuItem("Exit");
        exit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        file.add(exit);
        menuBar.add(file);

        JMenu newButton = new JMenu("New");
        JMenuItem reservation = new JMenuItem("Reservation");
        reservation.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                calculables.add(new Reservation());
            }
        });

        newButton.add(reservation);
        JMenuItem services = new JMenuItem("Services");
        services.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String answer = JOptionPane.showInputDialog("Please select one of the extra services from below:\n1.Laundry service\n2.Spa service");
                if (answer.equals("1")) calculables.add(new Laundry());
                else if(answer.equals("2")) calculables.add(new Spa());
            }
        });

        newButton.add(services);
        menuBar.add(newButton);

        JMenu help = new JMenu("Help");
        JMenuItem contents = new JMenuItem("Contents");
        contents.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e)
            {
                JOptionPane.showMessageDialog(panel , "You may use application as you wish ");
            }
        });
        help.add(contents);
        JMenuItem about = new JMenuItem("About");
        about.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent)
            {
                JOptionPane.showMessageDialog(panel , "Muharrem efe basbayram\n20210702093");
            }
        });
        help.add(about);
        menuBar.add(help);
        setJMenuBar(menuBar);

        JButton displayReservations = new JButton("Display Reservations");
        displayReservations.setBounds(30,10,175,25);
        displayReservations.setFocusable(false);
        displayReservations.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent)
            {
                textArea.setText("");
                for (Calculable calculable : calculables) {
                    if (calculable instanceof Reservation tempForReservation)
                        textArea.append("Reservation ID #"+tempForReservation.getReservationID()+"\n"+"Reservation at "+tempForReservation.getHotelName()+" starts on "+ tempForReservation.getReservationMonth()+" "+tempForReservation.getReservationStart()+" and ends on "+ tempForReservation.getReservationMonth()+" "+tempForReservation.getReservationEnd()+"\n");
                }
            }
        });
        panel.add(displayReservations);

        JButton displayServices = new JButton("Display Extra Services");
        displayServices.setBounds(280,10,175,25);
        displayServices.setFocusable(false);
        displayServices.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent actionEvent)
            {
                textArea.setText("");
                for (Calculable temp : calculables) {
                    if (temp instanceof Laundry tempforLaundry) {
                        textArea.append("Reservation ID #"+tempforLaundry.getCustomerID()+" has "+tempforLaundry.getClothingPieces()+" pieces assigned for Laundry Service\n" );
                    }
                    else if (temp instanceof Spa tempforSpa) {
                        textArea.append("Reservation ID #"+tempforSpa.getCustomerID()+" has "+tempforSpa.getDays()+" days of SPA services.\n");
                    }
                }
            }
        });
        panel.add(displayServices);

        JButton displayRFC = new JButton("Disp. Res. For City");
        displayRFC.setBounds(155,40,175,25);
        displayRFC.setFocusable(false);
        displayRFC.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent actionEvent) {
                String city = JOptionPane.showInputDialog("Type a city name:");
                textArea.setText("");
                textArea.append("Reservations for \n" + city);
                for (Calculable temp : calculables) {
                    if (temp instanceof Reservation tempForReservation && tempForReservation.getCityName().equalsIgnoreCase(city)) {
                        textArea.append("Reservation ID #" + tempForReservation.getReservationID() + "\n" + "Reservation at " + tempForReservation.getHotelName() + " starts on " + tempForReservation.getReservationMonth() + " " + tempForReservation.getReservationStart() + " and ends on " + tempForReservation.getReservationMonth() + " " + tempForReservation.getReservationEnd() + "\n");
                    }
                }
            }
        });

        panel.add(displayRFC);
        setLocationRelativeTo(null);
        setVisible(true);
        setResizable(false);
    }
}
