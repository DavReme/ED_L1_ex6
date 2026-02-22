package view;

import javax.swing.JOptionPane;

import controller.Controller;

public class Main {
    public static void main(String[] args) {
        Controller controller = new Controller();
        JOptionPane.showMessageDialog(null, controller.sum(
            Integer.parseInt(JOptionPane.showInputDialog("Insert a value")),
            Integer.parseInt(JOptionPane.showInputDialog("Insert another value")))
        );
    }
}