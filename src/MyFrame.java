import java.awt.Graphics;
import javax.swing.*;
public class MyFrame extends  JFrame{

    public MyFrame(){
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(1920,1080);
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }
    @Override
    public void paint(Graphics g){
    }
    public void update() {
        this.repaint();
    }
}