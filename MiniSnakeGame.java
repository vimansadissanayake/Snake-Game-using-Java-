import java.util.Random;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MiniSnakeGame extends JPanel implements ActionListener {

    int width = 400, height = 400, unit = 20;
    int x[] = new int[200];
    int y[] = new int[200];
    int body = 3; // for snake body size
    int eggX, eggY;
    char direction = 'R';
    boolean running = false;
    Timer timer;
    Random randegg = new Random();

  public MiniSnakeGame() {
    this.setPreferredSize(new Dimension(width, height));
    this.setBackground(Color.PINK);
    this.setFocusable(true);
    this.addKeyListener(new KeyAdapter() {
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();
            if (key == KeyEvent.VK_LEFT && direction != 'R') {   //left
                direction = 'L';
            } else if (key == KeyEvent.VK_RIGHT && direction != 'L') { //right
                direction = 'R';
            } else if (key == KeyEvent.VK_UP && direction != 'D') { //up
                direction = 'U';
            } else if (key == KeyEvent.VK_DOWN && direction != 'U') {  //down
                direction = 'D';
            }
        }
    });

    startGame();
}


    public void startGame() {
        placeEgg(); // for egg 
        running = true;
        timer = new Timer(200, this); //set timer for an egg
        timer.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        if (running) {
            g.setColor(Color.BLACK);
            g.fillOval(eggX, eggY, unit, unit);

            for (int i = 0; i < body; i++) {
                g.setColor(i == 0 ? Color.BLUE : Color.BLACK);
                g.fillRect(x[i], y[i], unit, unit);
            }
        } else {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("Game Over !", 120, height / 2);
        }
    }

    public void move() {
        for (int i = body; i > 0; i--) {
            x[i] = x[i-1];
            y[i] = y[i-1];
        }

        switch (direction) {
            case 'U': y[0] -= unit; break;
            case 'D': y[0] += unit; break;
            case 'L': x[0] -= unit; break;
            case 'R': x[0] += unit; break;
        }
    }

    public void checkEgg() {
        if (x[0] == eggX && y[0] == eggY) {
            body++;
            placeEgg();
        }
    }

    public void checkCollision() {
        for (int i = 1; i < body; i++) {
            if (x[0] == x[i] && y[0] == y[i]) running = false;
        }

        if (x[0] < 0 || x[0] >= width || y[0] < 0 || y[0] >= height) running = false;

        if (!running) timer.stop();
    }

    public void placeEgg() {
        eggX = randegg.nextInt(width / unit) * unit;
        eggY = randegg.nextInt(height / unit) * unit;
    }

    public void actionPerformed(ActionEvent e) {
        if (running) {
            move();
            checkEgg();
            checkCollision();
        }
        repaint();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        MiniSnakeGame  game = new MiniSnakeGame ();
        frame.add(game);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
