package ui;

import javax.swing.*;
import java.awt.*;
import model.Artista;

public class ArtistsPanel extends JPanel {
    private Artista selectedArtist;

    
    private JTextField txtName;
    private JTextField txtCountry;
    private JButton btnCreate;

    public ArtistsPanel() {
        setLayout(new GridLayout(6, 1));
        setBorder(BorderFactory.createTitledBorder("Gestión de Artistas"));

        add(new JLabel("Nombre Artista:"));
        txtName = new JTextField();
        add(txtName);
        add(new JLabel("País:"));
        txtCountry = new JTextField();
        add(txtCountry);
        add(new JLabel("")); 

        btnCreate = new JButton("Crear Artista");
        add(btnCreate);
    }

    public void createArtist(String name) {
    }

    public void refreshArtistList() {
    }
}