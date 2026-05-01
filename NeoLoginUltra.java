import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.border.EmptyBorder;
import java.awt.event.*;
import java.util.Random;

public class NeoLoginUltra extends JFrame {
    private User user;
    private CustomTextField usernameField;
    private CustomTextField passwordField;
    private NeonLabel attemptsLabel, statusLabel;
    private CustomButton loginButton;
    private JPanel glassPanel, mainPanel;
    private Timer particleTimer;
    private Random random = new Random();
    private Point dragOffset;

    public NeoLoginUltra() {
        user = new User();
        initUltraUI();
        startParticles();
    }

    private void initUltraUI() {
        setTitle("LOGIN AUTHENTICATION");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 700);
        setUndecorated(true);
        setLocationRelativeTo(null);
        setShape(new RoundRectangle2D.Double(0, 0, 500, 700, 30, 30));

        // Ultra gradient background
        mainPanel = new GradientPanel();
        mainPanel.setLayout(null);

        // Floating glass panel
        glassPanel = new GlassPanel();
        glassPanel.setBounds(30, 50, 440, 600);
        glassPanel.setLayout(null);
        glassPanel.setOpaque(false);

        // Neon title with glow
        NeonLabel title = new NeonLabel("LOGIN", 0x00FFFF, 48f);
        title.setBounds(140, 60, 220, 60);
        NeonLabel subtitle = new NeonLabel("AUTHENTICATION TERMINAL", 0xFF00FF, 14f);
        subtitle.setBounds(90, 115, 300, 30);

        // Cyberpunk input labels
        NeonLabel userLabel = new NeonLabel("IDENTITY", 0x00FF88, 16f);
        userLabel.setBounds(60, 170, 120, 25);
        NeonLabel passLabel = new NeonLabel("CREDENTIALS", 0xFFAA00, 16f);
        passLabel.setBounds(60, 270, 160, 25);

        // Ultra neomorphic inputs
        usernameField = new CustomTextField("Enter username");
        usernameField.setBounds(60, 195, 320, 55);
        passwordField = new CustomTextField("Enter password");
        passwordField.setIsPassword(true);
        passwordField.setBounds(60, 295, 320, 55);

        // Status displays
        attemptsLabel = new NeonLabel("ATTEMPTS: 0/3", 0xFF4444, 16f);
        attemptsLabel.setBounds(60, 370, 200, 30);
        statusLabel = new NeonLabel("AWAITING INPUT...", 0x888888, 14f);
        statusLabel.setBounds(60, 410, 320, 30);

        // GOD-TIER LOGIN BUTTON
        loginButton = new CustomButton("AUTHENTICATE");
        loginButton.setBounds(60, 470, 320, 65);
        loginButton.addActionListener(e -> authenticate());

        // Close button
        NeonLabel closeBtn = new NeonLabel("✕", 0xFF4444, 20f);
        closeBtn.setBounds(400, 10, 30, 30);
        closeBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        closeBtn.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                System.exit(0);
            }
        });

        // Security badge
        NeonLabel badge = new NeonLabel("SECURE | QUANTUM-ENCRYPTED", 0x8888FF, 11f);
        badge.setBounds(80, 555, 320, 20);

        glassPanel.add(title);
        glassPanel.add(subtitle);
        glassPanel.add(userLabel);
        glassPanel.add(passLabel);
        glassPanel.add(usernameField);
        glassPanel.add(passwordField);
        glassPanel.add(attemptsLabel);
        glassPanel.add(statusLabel);
        glassPanel.add(loginButton);
        glassPanel.add(badge);
        glassPanel.add(closeBtn);

        mainPanel.add(glassPanel);
        add(mainPanel);

        // Drag to move window
        final Point[] pressPoint = { null };
        glassPanel.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                pressPoint[0] = e.getPoint();
            }
        });
        glassPanel.addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                if (pressPoint[0] != null) {
                    Point loc = getLocation();
                    setLocation(loc.x + e.getX() - pressPoint[0].x,
                            loc.y + e.getY() - pressPoint[0].y);
                }
            }
        });
    }

    private void authenticate() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        if (username.equals(user.username) && password.equals(user.password)) {
            successEffect();
        } else {
            failEffect();
        }
    }

    private void successEffect() {
        statusLabel.setText("ACCESS GRANTED");
        statusLabel.setColor(0x00FF88);
        loginButton.setText("CONNECTED");
        loginButton.setPrimaryColor(0x00FF88);
        loginButton.pulse();

        matrixRain();

        Timer timer = new Timer(2500, e -> {
            JOptionPane.showMessageDialog(this,
                    "QUANTUM ACCESS AUTHORIZED\nADMIN PRIVILEGES GRANTED",
                    "LOGIN CONNECTED", JOptionPane.PLAIN_MESSAGE);
            System.exit(0);
        });
        timer.setRepeats(false);
        timer.start();
    }

    private void failEffect() {
        user.attempts++;
        attemptsLabel.setText("ATTEMPTS: " + user.attempts + "/3");

        if (user.attempts >= 3) {
            user.locked = true;
            statusLabel.setText("TERMINAL LOCKED");
            statusLabel.setColor(0xFF0000);
            loginButton.setEnabled(false);
            loginButton.setText("LOCKED");
            usernameField.setEditable(false);
            passwordField.setEditable(false);
            explodeEffect();
        } else {
            statusLabel.setText("CREDENTIALS INVALID");
            statusLabel.setColor(0xFF4444);
            glitchEffect();
        }
    }

    private void glitchEffect() {
        Timer glitch = new Timer(50, null);
        int[] count = { 0 };
        glitch.addActionListener(e -> {
            count[0]++;
            if (count[0] % 2 == 0) {
                glassPanel.setLocation(glassPanel.getX() + 5, glassPanel.getY());
            } else {
                glassPanel.setLocation(30, 50);
            }
            if (count[0] > 10) {
                glitch.stop();
                glassPanel.setLocation(30, 50);
            }
        });
        glitch.start();
    }

    private void explodeEffect() {
        for (int i = 0; i < 20; i++) {
            Timer t = new Timer(100 + i * 50, e -> {
                int x = random.nextInt(400) + 50;
                int y = random.nextInt(500) + 100;
                Particle p = new Particle(x, y, random);
                mainPanel.add(p);
                mainPanel.setComponentZOrder(p, 0);
                p.start();
            });
            t.setRepeats(false);
            t.start();
        }
    }

    private void matrixRain() {
        if (particleTimer != null)
            particleTimer.stop();
        Timer rain = new Timer(80, null);
        int[] tick = { 0 };
        rain.addActionListener(e -> {
            tick[0]++;
            for (int i = 0; i < 3; i++) {
                int x = random.nextInt(450);
                MatrixChar mc = new MatrixChar(x, 0, random);
                mainPanel.add(mc);
                mainPanel.setComponentZOrder(mc, 0);
                mc.start();
            }
            if (tick[0] > 30)
                rain.stop();
        });
        rain.start();
    }

    private void startParticles() {
        particleTimer = new Timer(800, e -> {
            FloatingParticle p = new FloatingParticle(
                    random.nextInt(450), random.nextInt(650));
            mainPanel.add(p);
            mainPanel.setComponentZOrder(p, mainPanel.getComponentCount() - 1);
            p.start();
        });
        particleTimer.start();
    }

    // ==================== CUSTOM COMPONENTS ====================

    class GradientPanel extends JPanel {
        GradientPanel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            GradientPaint gp = new GradientPaint(0, 0, new Color(0x0A0A1E),
                    500, 700, new Color(0x1A0033));
            g2.setPaint(gp);
            g2.fillRect(0, 0, getWidth(), getHeight());
        }
    }

    class GlassPanel extends JPanel {
        GlassPanel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Glass fill
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.12f));
            g2.setColor(new Color(255, 255, 255));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);

            // Shadow
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.15f));
            g2.setColor(new Color(0, 0, 0));
            g2.fillRoundRect(5, 5, getWidth() - 10, getHeight() - 10, 25, 25);

            // Border glow
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.5f));
            g2.setStroke(new BasicStroke(1.5f));
            g2.setColor(new Color(0, 255, 255));
            g2.drawRoundRect(2, 2, getWidth() - 4, getHeight() - 4, 25, 25);

            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
        }
    }

    class NeonLabel extends JLabel {
        private Color glowColor;

        public NeonLabel(String text, int colorHex, float size) {
            super(text);
            this.glowColor = new Color(colorHex);
            setForeground(new Color(colorHex));
            setFont(new Font("Consolas", Font.BOLD, (int) size));
        }

        public void setColor(int colorHex) {
            this.glowColor = new Color(colorHex);
            setForeground(glowColor);
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setFont(getFont());

            // Glow layers
            for (int i = 3; i >= 1; i--) {
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.15f / i));
                g2.setColor(glowColor);
                FontMetrics fm = g2.getFontMetrics();
                int y = fm.getAscent() + (getHeight() - fm.getHeight()) / 2;
                g2.drawString(getText(), i, y + i);
                g2.drawString(getText(), -i, y - i);
            }

            // Main text
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
            g2.setColor(getForeground());
            FontMetrics fm = g2.getFontMetrics();
            int y = fm.getAscent() + (getHeight() - fm.getHeight()) / 2;
            g2.drawString(getText(), 0, y);
        }
    }

    class CustomTextField extends JTextField {
        private String placeholder;
        private boolean isPassword = false;

        public CustomTextField(String placeholder) {
            this.placeholder = placeholder;
            setOpaque(false);
            setFont(new Font("Consolas", Font.PLAIN, 16));
            setForeground(new Color(0x00FFCC));
            setCaretColor(new Color(0x00FFFF));
            setBorder(BorderFactory.createEmptyBorder(15, 18, 15, 18));

            addFocusListener(new FocusAdapter() {
                public void focusGained(FocusEvent e) {
                    repaint();
                }

                public void focusLost(FocusEvent e) {
                    repaint();
                }
            });
        }

        public void setIsPassword(boolean val) {
            this.isPassword = val;
        }

        public char[] getPassword() {
            return getText().toCharArray();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Background
            g2.setColor(new Color(15, 20, 40, 200));
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);

            // Border
            Color borderColor = hasFocus() ? new Color(0x00FFFF) : new Color(0x334455);
            g2.setStroke(new BasicStroke(hasFocus() ? 2f : 1f));
            g2.setColor(borderColor);
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 15, 15);

            // Placeholder
            if (getText().isEmpty() && !hasFocus()) {
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.4f));
                g2.setColor(new Color(0x88AACC));
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int y = fm.getAscent() + (getHeight() - fm.getHeight()) / 2;
                g2.drawString(placeholder, 18, y);
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
            }

            super.paintComponent(g);
        }
    }

    class CustomButton extends JButton {
        private Color primaryColor = new Color(0x6600FF);
        private Color hoverColor;
        private boolean hovering = false;
        private float glowAlpha = 0f;
        private Timer pulseTimer;

        public CustomButton(String text) {
            super(text);
            hoverColor = primaryColor.brighter();
            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setFont(new Font("Consolas", Font.BOLD, 18));
            setForeground(Color.WHITE);
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            addMouseListener(new MouseAdapter() {
                public void mouseEntered(MouseEvent e) {
                    hovering = true;
                    repaint();
                }

                public void mouseExited(MouseEvent e) {
                    hovering = false;
                    repaint();
                }
            });
        }

        public void setPrimaryColor(int hex) {
            primaryColor = new Color(hex);
            hoverColor = primaryColor.brighter();
            repaint();
        }

        public void pulse() {
            pulseTimer = new Timer(50, null);
            int[] tick = { 0 };
            pulseTimer.addActionListener(e -> {
                tick[0]++;
                glowAlpha = (float) (Math.sin(tick[0] * 0.3) * 0.3 + 0.3);
                repaint();
                if (tick[0] > 30) {
                    pulseTimer.stop();
                    glowAlpha = 0;
                    repaint();
                }
            });
            pulseTimer.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            // Outer glow
            if (glowAlpha > 0) {
                g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, glowAlpha));
                g2.setColor(primaryColor);
                g2.fillRoundRect(-5, -5, getWidth() + 10, getHeight() + 10, 25, 25);
            }

            // Button body
            g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1f));
            Color bg = hovering ? hoverColor : primaryColor;
            GradientPaint gp = new GradientPaint(0, 0, bg, 0, getHeight(), bg.darker());
            g2.setPaint(gp);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);

            // Border
            g2.setStroke(new BasicStroke(1.5f));
            g2.setColor(new Color(255, 255, 255, 50));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 20, 20);

            // Text
            g2.setFont(getFont());
            g2.setColor(isEnabled() ? Color.WHITE : new Color(100, 100, 100));
            FontMetrics fm = g2.getFontMetrics();
            int x = (getWidth() - fm.stringWidth(getText())) / 2;
            int y = fm.getAscent() + (getHeight() - fm.getHeight()) / 2;
            g2.drawString(getText(), x, y);
        }
    }

    class Particle extends JLabel {
        private int px, py;
        private Random rng;

        Particle(int x, int y, Random rng) {
            this.px = x;
            this.py = y;
            this.rng = rng;
            setBounds(x, y, 12, 12);
            setOpaque(false);
        }

        void start() {
            Timer t = new Timer(40, null);
            int[] life = { 0 };
            t.addActionListener(e -> {
                life[0]++;
                setLocation(px + rng.nextInt(6) - 3, py - life[0] * 3);
                repaint();
                if (life[0] > 20) {
                    t.stop();
                    Container parent = getParent();
                    if (parent != null) {
                        parent.remove(Particle.this);
                        parent.repaint();
                    }
                }
            });
            t.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(255, rng.nextInt(100), 0, 200));
            g2.fillOval(0, 0, 10, 10);
        }
    }

    class FloatingParticle extends JLabel {
        private int px, py;

        FloatingParticle(int x, int y) {
            this.px = x;
            this.py = y;
            setBounds(x, y, 6, 6);
            setOpaque(false);
        }

        void start() {
            Timer t = new Timer(60, null);
            int[] life = { 0 };
            t.addActionListener(e -> {
                life[0]++;
                float alpha = Math.max(0, 1f - life[0] / 30f);
                setLocation(px, py - life[0] * 2);
                repaint();
                if (life[0] > 30) {
                    t.stop();
                    Container parent = getParent();
                    if (parent != null) {
                        parent.remove(FloatingParticle.this);
                        parent.repaint();
                    }
                }
            });
            t.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(0, 255, 255, 80));
            g2.fillOval(0, 0, 5, 5);
        }
    }

    class MatrixChar extends JLabel {
        private int mx, my;
        private Random rng;
        private String ch;

        MatrixChar(int x, int y, Random rng) {
            this.mx = x;
            this.my = y;
            this.rng = rng;
            this.ch = String.valueOf((char) (rng.nextInt(26) + 'A'));
            setBounds(x, y, 18, 22);
            setOpaque(false);
        }

        void start() {
            Timer t = new Timer(40, null);
            int[] step = { 0 };
            t.addActionListener(e -> {
                step[0]++;
                setLocation(mx, my + step[0] * 8);
                if (rng.nextInt(3) == 0)
                    ch = String.valueOf((char) (rng.nextInt(26) + 'A'));
                repaint();
                if (my + step[0] * 8 > 700) {
                    t.stop();
                    Container parent = getParent();
                    if (parent != null) {
                        parent.remove(MatrixChar.this);
                        parent.repaint();
                    }
                }
            });
            t.start();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setFont(new Font("Consolas", Font.BOLD, 16));
            g2.setColor(new Color(0, 255, 70, 180));
            g2.drawString(ch, 0, 16);
        }
    }

    // ==================== MAIN ====================
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new NeoLoginUltra().setVisible(true));
    }
}