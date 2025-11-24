import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Bibliotheque extends JFrame implements ActionListener {

    // Attributs graphique
    JPanel p1;

    JLabel LCodeLivre;
    JTextField TFCodeLivre;

    JLabel LTitreLivre;
    JTextField TFTitreLivre;

    JLabel LAuteur;
    JTextField TFAuteur;

    JLabel LTotalExemplaires;
    JTextField TFTotalExemplaires;

    JLabel LExpDisponible;
    JTextField TFExpDisponible;

    JLabel LListeLivres;
    JRadioButton br1;
    JRadioButton br2;

    JButton BConsulter;
    JComboBox<Livre> SelectE0;
    JButton BEmprunter;
    JButton BRendre;

    JButton BEditer;
    JButton BAjouter;
    JButton BSupprimer;
    JButton BQuitter;

    // Attribut données
    ArrayList<Livre> LIV = new ArrayList<>();

    // Constructeur

    public Bibliotheque() {
        this.setTitle("Gestion des Livres");
        this.setSize(500, 600);
        this.setLocationRelativeTo(null);

        p1 = new JPanel();
        p1.setLayout(new BoxLayout(p1, BoxLayout.Y_AXIS));
        p1.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Layout de la première section. Les labels et textfields sont côte à côte (gauche a droite)
        JPanel pForm = new JPanel(new GridLayout(5, 2, 10, 10));

        // Première section
        LCodeLivre = new JLabel("Code Livre :");
        TFCodeLivre = new JTextField();
        LTitreLivre = new JLabel("Titre Livre :");
        TFTitreLivre = new JTextField();
        LAuteur = new JLabel("Auteur :");
        TFAuteur = new JTextField();
        LTotalExemplaires = new JLabel("Nbr Tot Exemplaires :");
        TFTotalExemplaires = new JTextField();
        LExpDisponible = new JLabel("Nbr Exp Disponible :");
        TFExpDisponible = new JTextField();

        pForm.add(LCodeLivre); 
        pForm.add(TFCodeLivre);
        pForm.add(LTitreLivre); 
        pForm.add(TFTitreLivre);
        pForm.add(LAuteur); 
        pForm.add(TFAuteur);
        pForm.add(LTotalExemplaires); 
        pForm.add(TFTotalExemplaires);
        pForm.add(LExpDisponible); 
        pForm.add(TFExpDisponible);

        // Section boutons radio
        JPanel pRadio = new JPanel(new FlowLayout(FlowLayout.CENTER));
        LListeLivres = new JLabel("Liste des livres");
        br1 = new JRadioButton("Tous");
        br1.setSelected(true);
        br2 = new JRadioButton("Empruntés");
        ButtonGroup bg = new ButtonGroup();
        bg.add(br1); bg.add(br2);

        pRadio.add(LListeLivres);
        pRadio.add(br1);
        pRadio.add(br2);

        // Ligne Consulter
        JPanel pConsulter = new JPanel(new FlowLayout(FlowLayout.CENTER));
        BConsulter = new JButton("Consulter");
        SelectE0 = new JComboBox<>();
        SelectE0.setPreferredSize(new Dimension(150, 25));

        pConsulter.add(BConsulter);
        pConsulter.add(SelectE0);

        // Ligne Boutons Emprunt/Rendre
        JPanel pEmprunt = new JPanel(new FlowLayout(FlowLayout.CENTER));
        BEmprunter = new JButton("Emprunter");
        BRendre = new JButton("Rendre");

        pEmprunt.add(BEmprunter);
        pEmprunt.add(BRendre);

        // Ligne des boutons d'actions
        JPanel pActions = new JPanel(new FlowLayout(FlowLayout.CENTER));
        BEditer = new JButton("Editer");
        BAjouter = new JButton("Ajouter");
        BSupprimer = new JButton("Supprimer");
        BQuitter = new JButton("Quitter");

        pActions.add(BEditer);
        pActions.add(BAjouter);
        pActions.add(BSupprimer);
        pActions.add(BQuitter);

        // Evenements actions boutons
        // Utilisation de this pour insérer l'objet dans addActionListener
        BConsulter.addActionListener(this);
        BEmprunter.addActionListener(this);
        BRendre.addActionListener(this);
        BEditer.addActionListener(this);
        BAjouter.addActionListener(this);
        BSupprimer.addActionListener(this);
        BQuitter.addActionListener(this);

        // Panel principal
        p1.add(pForm);
        p1.add(pRadio);
        p1.add(pConsulter);
        p1.add(pEmprunt);
        p1.add(pActions);

        this.setContentPane(p1);

        // Evenement fermeture fenêtre
        this.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    private void updateList() {
        SelectE0.removeAllItems();
        if (br1.isSelected()) {
            for (Livre l : LIV) {
                SelectE0.addItem(l);
            }
        } else if (br2.isSelected()) {
            for (Livre l : LIV) {
                if (l.nbDispo < l.nbTotal) {
                    SelectE0.removeAllItems();
                    SelectE0.addItem(l);
                }
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == BAjouter) {
            try {
                String code = TFCodeLivre.getText();
                String titre = TFTitreLivre.getText();
                String auteur = TFAuteur.getText();
                int nbTotal = Integer.parseInt(TFTotalExemplaires.getText());
                int nbDispo = Integer.parseInt(TFExpDisponible.getText());
                Livre l = new Livre(code, titre, auteur, nbTotal, nbDispo);
                LIV.add(l);
                updateList();
                JOptionPane.showMessageDialog(this, "Livre ajouté !");
                TFCodeLivre.setText("");
                TFTitreLivre.setText("");
                TFAuteur.setText("");
                TFTotalExemplaires.setText("");
                TFExpDisponible.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Erreur de format numérique !");
            }
        } else if (e.getSource() == BConsulter) {
            updateList();
        } else if (e.getSource() == BEditer) {
            Livre l = (Livre) SelectE0.getSelectedItem();
            if (l != null) {
                TFCodeLivre.setText(l.code);
                TFTitreLivre.setText(l.titre);
                TFAuteur.setText(l.auteur);
                TFTotalExemplaires.setText(String.valueOf(l.nbTotal));
                TFExpDisponible.setText(String.valueOf(l.nbDispo));
            } else {
                JOptionPane.showMessageDialog(this, "Aucun livre n'est sélectionné !");
            }
        } else if (e.getSource() == BSupprimer) {
            Livre l = (Livre) SelectE0.getSelectedItem();
            if (l != null) {
                LIV.remove(l);
                updateList();
                JOptionPane.showMessageDialog(this, "Livre supprimé !");
            } else {
                JOptionPane.showMessageDialog(this, "Aucun livre n'est sélectionné !");
            }
        } else if (e.getSource() == BEmprunter) {
            Livre l = (Livre) SelectE0.getSelectedItem();
            if (l != null) {
                if (l.nbDispo > 0) {
                    l.nbDispo--;
                    TFExpDisponible.setText(String.valueOf(l.nbDispo));
                    updateList();
                    JOptionPane.showMessageDialog(this, "Livre emprunté !");
                } else {
                    JOptionPane.showMessageDialog(this, "Aucun exemplaire disponible !");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Aucun livre n'est sélectionné !");
            }
        } else if (e.getSource() == BRendre) {
            Livre l = (Livre) SelectE0.getSelectedItem();
            if (l != null) {
                if (l.nbDispo < l.nbTotal) {
                    l.nbDispo++;
                    TFExpDisponible.setText(String.valueOf(l.nbDispo));
                    updateList();
                    JOptionPane.showMessageDialog(this, "Livre rendu !");
                } else {
                    JOptionPane.showMessageDialog(this, "Tous les exemplaires sont déjà disponibles !");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Aucun livre n'est sélectionné !");
            }
        } else if (e.getSource() == BQuitter) {
            System.exit(0);
        }
    }

    public static void main(String Args[]) {
        Bibliotheque bib = new Bibliotheque();
        bib.setVisible(true);
    }
}
