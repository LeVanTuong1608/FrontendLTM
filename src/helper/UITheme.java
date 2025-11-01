package helper;

import java.awt.Color;
import java.awt.Font;
import javax.swing.*;
import javax.swing.border.Border;

/**
 * Theme manager for consistent UI styling across the application
 */
public class UITheme {
    
    // ==================== COLOR PALETTE ====================
    // Primary Colors
    public static final Color PRIMARY = new Color(41, 128, 185);        // Blue
    public static final Color PRIMARY_DARK = new Color(31, 97, 141);    // Darker Blue
    public static final Color PRIMARY_LIGHT = new Color(52, 152, 219);  // Lighter Blue
    
    // Secondary Colors
    public static final Color SECONDARY = new Color(46, 204, 113);      // Green
    public static final Color SECONDARY_DARK = new Color(39, 174, 96);  // Darker Green
    
    // Accent Colors
    public static final Color ACCENT = new Color(230, 126, 34);         // Orange
    public static final Color ACCENT_HOVER = new Color(211, 84, 0);     // Darker Orange
    
    // Status Colors
    public static final Color SUCCESS = new Color(39, 174, 96);         // Green
    public static final Color WARNING = new Color(241, 196, 15);        // Yellow
    public static final Color DANGER = new Color(231, 76, 60);          // Red
    public static final Color INFO = new Color(52, 152, 219);           // Blue
    
    // Neutral Colors
    public static final Color BACKGROUND = new Color(236, 240, 241);    // Light Gray
    public static final Color SURFACE = Color.WHITE;
    public static final Color TEXT_PRIMARY = new Color(44, 62, 80);     // Dark Gray
    public static final Color TEXT_SECONDARY = new Color(127, 140, 141);// Medium Gray
    public static final Color BORDER = new Color(189, 195, 199);        // Light Border
    
    // Game Specific
    public static final Color TIMER_COLOR = new Color(255, 153, 0);     // Orange
    public static final Color PLAYER1_COLOR = new Color(52, 152, 219);  // Blue
    public static final Color PLAYER2_COLOR = new Color(231, 76, 60);   // Red
    
    // ==================== FONTS ====================
    public static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 28);
    public static final Font HEADING_FONT = new Font("Segoe UI", Font.BOLD, 20);
    public static final Font SUBHEADING_FONT = new Font("Segoe UI", Font.BOLD, 16);
    public static final Font BODY_FONT = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font TIMER_FONT = new Font("Segoe UI", Font.BOLD, 24);
    public static final Font TABLE_FONT = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font TABLE_HEADER_FONT = new Font("Segoe UI", Font.BOLD, 12);
    
    // ==================== STYLING METHODS ====================
    
    /**
     * Style a primary button (main actions)
     */
    public static void styleButtonPrimary(JButton button) {
        button.setFont(BUTTON_FONT);
        button.setBackground(PRIMARY);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        
        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(PRIMARY_DARK);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(PRIMARY);
            }
        });
    }
    
    /**
     * Style a secondary button (less important actions)
     */
    public static void styleButtonSecondary(JButton button) {
        button.setFont(BUTTON_FONT);
        button.setBackground(SECONDARY);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(SECONDARY_DARK);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(SECONDARY);
            }
        });
    }
    
    /**
     * Style a danger button (delete, leave, etc.)
     */
    public static void styleButtonDanger(JButton button) {
        button.setFont(BUTTON_FONT);
        button.setBackground(DANGER);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(new Color(192, 57, 43));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(DANGER);
            }
        });
    }
    
    /**
     * Style a warning button
     */
    public static void styleButtonWarning(JButton button) {
        button.setFont(BUTTON_FONT);
        button.setBackground(ACCENT);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setOpaque(true);
        button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT_HOVER);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(ACCENT);
            }
        });
    }
    
    /**
     * Style text field
     */
    public static void styleTextField(JTextField textField) {
        textField.setFont(BODY_FONT);
        textField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
    }
    
    /**
     * Style password field
     */
    public static void stylePasswordField(JPasswordField passwordField) {
        passwordField.setFont(BODY_FONT);
        passwordField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
    }
    
    /**
     * Style label as title
     */
    public static void styleLabelTitle(JLabel label) {
        label.setFont(TITLE_FONT);
        label.setForeground(PRIMARY);
    }
    
    /**
     * Style label as heading
     */
    public static void styleLabelHeading(JLabel label) {
        label.setFont(HEADING_FONT);
        label.setForeground(TEXT_PRIMARY);
    }
    
    /**
     * Style label as subheading
     */
    public static void styleLabelSubheading(JLabel label) {
        label.setFont(SUBHEADING_FONT);
        label.setForeground(TEXT_PRIMARY);
    }
    
    /**
     * Style label for timer
     */
    public static void styleLabelTimer(JLabel label) {
        label.setFont(TIMER_FONT);
        label.setForeground(TIMER_COLOR);
        label.setHorizontalAlignment(SwingConstants.CENTER);
    }
    
    /**
     * Style panel
     */
    public static void stylePanel(JPanel panel) {
        panel.setBackground(SURFACE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));
    }
    
    /**
     * Style panel with title
     */
    public static void stylePanelWithTitle(JPanel panel, String title) {
        panel.setBackground(SURFACE);
        panel.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(PRIMARY, 2),
            title,
            javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION,
            javax.swing.border.TitledBorder.DEFAULT_POSITION,
            SUBHEADING_FONT,
            PRIMARY
        ));
    }
    
    /**
     * Style frame background
     */
    public static void styleFrame(JFrame frame) {
        frame.getContentPane().setBackground(BACKGROUND);
    }
    
    /**
     * Style table
     */
    public static void styleTable(JTable table) {
        table.setFont(TABLE_FONT);
        table.setRowHeight(28);
        table.setGridColor(BORDER);
        table.setSelectionBackground(PRIMARY_LIGHT);
        table.setSelectionForeground(Color.WHITE);
        
        // Style table header
        if (table.getTableHeader() != null) {
            table.getTableHeader().setFont(TABLE_HEADER_FONT);
            table.getTableHeader().setBackground(PRIMARY);
            table.getTableHeader().setForeground(Color.WHITE);
            table.getTableHeader().setOpaque(true);
            table.getTableHeader().setReorderingAllowed(false);
        }
    }
}
