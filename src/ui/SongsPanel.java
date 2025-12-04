package ui;

import javax.swing.*;
import java.awt.*;
import model.Artista;
import model.Song;

public class SongsPanel extends JPanel {
    private Song selectedSong;

    private JTextField txtTitle;
    private JTextField txtDuration;
    private JButton btnCreate;
    private JComboBox<Artista> cmbArtist; 

    public SongsPanel() {
        setLayout(new GridLayout(6, 1));
        setBorder(BorderFactory.createTitledBorder("Gestión de Canciones"));

        add(new JLabel("Título:"));
        txtTitle = new JTextField();
        add(txtTitle);

        add(new JLabel("Duración (seg):"));
        txtDuration = new JTextField();
        add(txtDuration);

        add(new JLabel("Artista:"));
        add(new JTextField("ID o Selección de Artista...")); 

        btnCreate = new JButton("Crear Canción");
        add(btnCreate);
    }
    public void createSong(String title, Artista artist) {
    }

    public void refreshSongList() {
    }
}