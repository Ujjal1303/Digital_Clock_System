package com;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class MyFrame extends JFrame {
    Calendar calendar;
    SimpleDateFormat timeFormat;
    SimpleDateFormat dayFormat;
    SimpleDateFormat dateFormat;

    JLabel timeLabel;
    JLabel dayLabel;
    JLabel dateLabel;
    String time;
    String day;
    String date;


    public MyFrame(){
            this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            this.setTitle("Digital clock programm");
            this.setLayout(new FlowLayout());
            this.setSize(350,200);     //for setting size
            this.getContentPane().setBackground(Color.black);   //for background color
            this.setResizable(false);
        //formatting the pattern of time,day & date
        timeFormat = new SimpleDateFormat("hh:mm:ss a"); // for am/pm format
        dayFormat = new SimpleDateFormat("EEEE");        // for the full name of day
        dateFormat = new SimpleDateFormat("MMMMM  dd, yyyy");  // for "month-date-year" format

        // Setting time properties
        timeLabel = new JLabel();
        timeLabel.setFont(new Font("Verdana",Font.ITALIC,50));
        timeLabel.setForeground(new Color(0x22D605));
        timeLabel.setBackground(Color.black);
        timeLabel.setOpaque(true);

        //setting Day properties
        dayLabel = new JLabel();
        dayLabel.setFont(new Font("Ink Free",Font.BOLD,35));
        dayLabel.setForeground(new Color(0xE80C34));
        dayLabel.setBackground(Color.black);
        dayLabel.setOpaque(true);

        //setting date properties
        dateLabel = new JLabel();
        dateLabel.setFont(new Font("Verdana",Font.PLAIN,30));
        dateLabel.setForeground(new Color(0x22D605));
        dateLabel.setBackground(Color.black);
        dateLabel.setOpaque(true);


        this.add(timeLabel);
        this.add(dayLabel);
        this.add(dateLabel);
        this.setVisible(true);

        setTime();


    }

    private void SetBackground() {

    }

    public void setTime(){
        while (true){
            time = timeFormat.format(Calendar.getInstance().getTime());
            timeLabel.setText(time);
            day = dayFormat.format(Calendar.getInstance().getTime());
            dayLabel.setText(day);
            date = dateFormat.format(Calendar.getInstance().getTime());
            dateLabel.setText(date);

                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

    }
}
