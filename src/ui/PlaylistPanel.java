package ui;

import javax.swing.*;
import java.awt.*;
import model.Playlist;
import model.Song;

public class PlaylistsPanel extends JPanel {
    private Playlist selectedPlaylist;

    private JList<String> listDisplay;
    private JTextField txtName;
    private JButton btnCreate, btnLoad;

    public PlaylistsPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Gestión de Playlists"));

        listDisplay = new JList<>();
        add(new JScrollPane(listDisplay), BorderLayout.CENTER);

        JPanel botPanel = new JPanel(new GridLayout(3, 1));
        txtName = new JTextField("Nombre Lista...");
        btnCreate = new JButton("Crear Playlist");
        btnLoad = new JButton("Cargar Archivo");

        botPanel.add(txtName);
        botPanel.add(btnCreate);
        botPanel.add(btnLoad);

        add(botPanel, BorderLayout.SOUTH);
    }

    public void loadPlayListsFromFile(String path) {
    }

    public void createPlaylist(String name) {
    }

    public void addSongToPlaylist(Song s) {
    }

    public void refreshList() {
    }
}