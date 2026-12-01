package ir.ut.breakout;

import ir.ut.breakout.controller.GameEngine;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/** Swing entry point. */
public final class Main {
    private Main() {
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GameEngine engine = new GameEngine();
            JFrame frame = new JFrame("Breakout | Phase 01");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setContentPane(engine.getCanvas());
            frame.pack();
            frame.setResizable(false);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
            engine.start();
        });
    }
}
