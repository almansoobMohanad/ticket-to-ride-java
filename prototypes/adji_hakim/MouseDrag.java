package adji_hakim;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MouseDrag {

    public static void main(String[] args) {
        JFrame frame = new JFrame("My App");
        frame.setSize(500, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        // --- Drawing panel (the drag box lives here) ---
        JPanel drawPanel = new JPanel() {
            int boxX = 100, boxY = 100;
            int offsetX, offsetY;
            boolean dragging = false;
            final int BOX_SIZE = 60;

            {   // instance initializer block — runs like a constructor
                addMouseListener(new MouseAdapter() {
                    public void mousePressed(MouseEvent e) {
                        if (e.getX() >= boxX && e.getX() <= boxX + BOX_SIZE &&
                                e.getY() >= boxY && e.getY() <= boxY + BOX_SIZE) {
                            dragging = true;
                            offsetX = e.getX() - boxX;
                            offsetY = e.getY() - boxY;
                        }
                    }
                    public void mouseReleased(MouseEvent e) { dragging = false; }
                });
                addMouseMotionListener(new MouseMotionAdapter() {
                    public void mouseDragged(MouseEvent e) {
                        if (dragging) {
                            boxX = e.getX() - offsetX;
                            boxY = e.getY() - offsetY;
                            repaint();
                        }
                    }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(Color.BLUE);
                g.fillRect(boxX, boxY, BOX_SIZE, BOX_SIZE);
                g.setColor(Color.WHITE);
                g.drawString("Drag me", boxX + 5, boxY + 35);
            }
        };

        // --- UI panel (buttons and label live here) ---
        JPanel uiPanel = new JPanel(new FlowLayout());
        JLabel label = new JLabel("Press Button pls");
        JButton button = new JButton("Click meh");

        button.addActionListener(event -> {
            label.setText("Yippe now im free!!!");
        });

        uiPanel.add(label);
        uiPanel.add(button);

        // --- Stick them together ---
        frame.add(drawPanel, BorderLayout.CENTER);  // drawing gets the big center area
        frame.add(uiPanel, BorderLayout.SOUTH);     // buttons sit at the bottom

        frame.setVisible(true);
    }
}