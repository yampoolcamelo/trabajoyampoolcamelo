package ui;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {
    private PlaylistsPanel playlistsPanel;
    private ArtistsPanel artistsPanel;
    private SongsPanel songsPanel;

    public MainWindow() {
        initializeUI();
    }

    public void initializeUI() {
        setTitle("Gestor de Música");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new GridLayout(1, 3));

        playlistsPanel = new PlaylistsPanel();
        artistsPanel = new ArtistsPanel();
        songsPanel = new SongsPanel();

    
        add(playlistsPanel);
        add(artistsPanel);
        add(songsPanel);
        
    
        setLocationRelativeTo(null); 
    }

    public void showWindow() {
        setVisible(true);
    }

    public static void main(String[] args) {
    
        SwingUtilities.invokeLater(() -> {
            MainWindow main = new MainWindow();
            main.showWindow();
        });
    }
}