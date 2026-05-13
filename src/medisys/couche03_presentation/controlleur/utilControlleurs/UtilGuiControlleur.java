package medisys.couche03_presentation.controlleur.utilControlleurs;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;
import javax.swing.ComboBoxModel;
import javax.swing.DefaultCellEditor;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;
import medisys.couche03_presentation.controlleur.interfaces.TableActionListener;
import medisys.couche03_presentation.gui.PrincipalDocteurFrame;

public class UtilGuiControlleur {

    private static void constrainteButton(JTable tab, JButton btn) {
        String nomTable = tab.getName();

        switch (nomTable) {
            case "tabListAgent":
                btn.setBackground(new Color(102, 204, 255));
                btn.setText("Voir l(es) ordonnance(s) du patient");
            case "tabDocOrdAttente":
            case "tabPharOrdAttente":
                btn.setBackground(new Color(102, 204, 255));
                btn.setText("Voir les details");

        }
    }

    // 1. DESSIN DU BOUTON (RENDERER)
    public static class ButtonRenderer extends JButton implements TableCellRenderer {

        public ButtonRenderer() {
            setOpaque(true);
            // On fixe la taille préférée demandée
            setPreferredSize(new Dimension(77, 23));
            // Couleurs demandées
            setBackground(new Color(255, 102, 102)); // Rouge
            setForeground(Color.WHITE);              // Texte blanc
            setBorderPainted(false);

            setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            setFocusPainted(false);// Pour un look plus moderne
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            // Le texte est récupéré depuis la valeur de la cellule (passée en argument)
            setText((value == null) ? "" : value.toString());
            constrainteButton(table, this);
            return this;
        }
    }

    // 2. LOGIQUE DU CLIC (EDITOR)
    public static class ButtonEditor extends DefaultCellEditor {

        private TableActionListener listener;
        protected JButton button;
        private String label;
        private JTable tableRef; // Plus besoin de l'initialiser plus tard

        // MODIFICATION : On demande la JTable dès le constructeur
        public ButtonEditor(JCheckBox checkBox, JTable table, TableActionListener listener) {
            super(checkBox);
            this.tableRef = table; // La table est fixée dès le départ !
            this.listener = listener;

            button = new JButton();
            button.setOpaque(true);
            button.setPreferredSize(new Dimension(70, 18));
            button.setBackground(new Color(255, 102, 102));
            button.setForeground(Color.WHITE);
            button.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            button.setFocusPainted(false);

            String nomTable = table.getName();
            if (nomTable.equals("tabListAgent")) {
                button.setText("Detail de l'utilisateur");
            }
            button.addActionListener(e -> {

                fireEditingStopped();
                int row = tableRef.getSelectedRow();
                String nomTab = tableRef.getName();

                if (row != -1) {
                    int modelRow = tableRef.convertRowIndexToModel(row);
                    Object idMouv = tableRef.getModel().getValueAt(modelRow, 0);
                    Object codeMouv = tableRef.getModel().getValueAt(modelRow, 2);
                    Object dateMouv = tableRef.getModel().getValueAt(modelRow, 4);
                    Object typeMouv = tableRef.getModel().getValueAt(modelRow, 3);

                    if (listener != null && idMouv != null) {
                        // Conversion explicite vers les types attendus par le listener
                        Long id = Long.valueOf(idMouv.toString());
                        String code = codeMouv.toString();
                        String date = dateMouv.toString();
                        String type = typeMouv.toString();
                        switch (nomTab) {

                            case "tabListAgent":

                                System.out.println("Action sur une ligne : " + (row + 1));

                                Object valeurNbr = tableRef.getModel().getValueAt(modelRow, 5);
                                int nbrOrd = 0;
                                if (valeurNbr != null) {
                                    nbrOrd = Integer.parseInt(valeurNbr.toString());
                                }

                                listener.onConsultOrdPers(id, nbrOrd);
                                break;

                            case "tabPharOrdAttente":

                                Object dateMouvPhar = tableRef.getModel().getValueAt(modelRow, 4);
                                String d = dateMouvPhar.toString();
                                System.out.print("ELELMENT DATE LIGNE : " + d);
                                listener.onConsultOrdonnance(id, code, d, type);
                                break;

                            case "tabOrdDetail":
                                System.out.println("Gestion du stock produit");

                                int choix = JOptionPane.showConfirmDialog(null, "Voulez-vous supprimer cette ligne ? ", "Confirmation", JOptionPane.YES_NO_OPTION);
                                if (choix == JOptionPane.YES_OPTION) {
                                    if (row != -1) {
                                        ((DefaultTableModel) tableRef.getModel()).removeRow(row);
                                        renumeroterLignes(tableRef);
                                    }

                                    listener.onSupprimerLigne();
                                } else {
                                    fireEditingStopped();
                                }
                                break;

                            default:
                                System.out.println("Table non reconnue : " + nomTable);
                                break;
                        }

                    }
                }

            });
        }

        @Override

        public Component getTableCellEditorComponent(JTable table, Object value,
                boolean isSelected, int row, int column) {
            // Optionnel : on met à jour la table au cas où elle changerait
            this.tableRef = table;
            label = (value == null) ? "" : value.toString();
            button.setText(label);
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            return label;
        }
    }

    public static class DoubleButtonRenderer extends JPanel implements TableCellRenderer {

        private final JButton btnModif = new JButton("Voir details");
        private final JButton btnSuppr = new JButton("Supprimer");

        public DoubleButtonRenderer() {
            setLayout(new FlowLayout(FlowLayout.CENTER, 5, 0)); // Aligne les boutons
            setOpaque(true);

            // Style Modifier (Bleu par exemple) [102,204,255]
            btnModif.setBackground(new Color(102, 204, 255));
            btnModif.setForeground(Color.WHITE);
            btnModif.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

            // Style Supprimer (Ton rouge actuel)
            btnSuppr.setBackground(new Color(255, 102, 102));
            btnSuppr.setForeground(Color.WHITE);
            btnSuppr.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

            add(btnModif);
            add(btnSuppr);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            // Gère la couleur de fond de la ligne sélectionnée
            setBackground(isSelected ? table.getSelectionBackground() : table.getBackground());
            return this;
        }
    }

    public static class DoubleButtonEditor extends DefaultCellEditor {

        private JTable table;
        private final TableActionListener listener;
        protected JPanel panel;
        protected JButton btnConsult;
        protected JButton btnSuppr;
        private JTable tableRef;

        public DoubleButtonEditor(JCheckBox checkBox, JTable tab, TableActionListener listener) {
            super(checkBox);
            this.tableRef = tab;
            this.listener = listener;
            this.table = tab;

            panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 0));
            btnConsult = new JButton("Consulter");
            btnSuppr = new JButton("Supprimer");

            // Style identique au Renderer
            btnConsult.setBackground(new Color(102, 153, 255));
            btnConsult.setForeground(Color.WHITE);
            btnConsult.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
            btnSuppr.setBackground(new Color(255, 102, 102));
            btnSuppr.setForeground(Color.WHITE);
            btnSuppr.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));

            // --- ACTION CONSULTER ---
            btnConsult.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    fireEditingStopped();
                    int row = tableRef.getSelectedRow();

                    if (row != -1) {
                        int modelRow = tableRef.convertRowIndexToModel(row);
                        Object idMouv = tableRef.getModel().getValueAt(modelRow, 0);
                        Object codeMouv = tableRef.getModel().getValueAt(modelRow, 2);
                        Object dateMouv = tableRef.getModel().getValueAt(modelRow, 4);
                        Object typeMouv = tableRef.getModel().getValueAt(modelRow, 3);
                        if (listener != null && idMouv != null) {
                            // Conversion explicite vers les types attendus par le listener
                            Long id = Long.valueOf(idMouv.toString());
                            String code = codeMouv.toString();
                            String date = dateMouv.toString();
                            String type = typeMouv.toString();
                            String nomTable = table.getName();

                            switch (nomTable) {
                                //
                                case "tabDocOrdAttente":
                                case "tabPharOrdAttente":

                                    listener.onConsultOrdonnance(id, code, date, type);
                                    break;

                                case "tabListAgent":

                                    btnConsult.setText("Voir les ordonnances du patient");
                                    System.out.println("Action sur une ligne : " + (row + 1));

                                    Object valeurNbr = tableRef.getModel().getValueAt(modelRow, 5);
                                    int nbrOrd = 0;
                                    if (valeurNbr != null) {
                                        nbrOrd = Integer.parseInt(valeurNbr.toString());
                                    }

                                    listener.onConsultOrdPers(id, nbrOrd);

                                case "tabOrdDetail":
                                    System.out.println("Gestion du stock produit");
                                    break;

                                default:
                                    System.out.println("Table non reconnue : " + nomTable);
                                    break;
                            }

                        }
                    }
                }
            });
            // --- ACTION SUPPRIMER (La logique actuelle) ---
            btnSuppr.addActionListener(e -> {
                fireEditingStopped();

                int row = tableRef.getSelectedRow();
                int modelRow = tableRef.convertRowIndexToModel(row);
                Object idMouv = tableRef.getModel().getValueAt(modelRow, 0);
                Object nomPers = tableRef.getModel().getValueAt(modelRow, 2);
                Object statutOrd = tableRef.getModel().getValueAt(modelRow, 4);
                String nomTable = table.getName();

                switch (nomTable) {
                    //
                    case "tabDocOrdAttente":
                    case "tabPharOrdAttente":

                        if (statutOrd.equals("valide")) {

                            JOptionPane.showMessageDialog(null, "Impossible de supprimer cette ordonnance déjà validée...!");
                            return;
                        }
                        int choix = JOptionPane.showConfirmDialog(panel, "Voulez-vous supprimer cette ordonnance de > " + nomPers + " statut : " + statutOrd + " ?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        if (choix == JOptionPane.YES_OPTION) {

                            listener.onSupprimerOrdonnance(idMouv, nomPers);

                            if (row != -1) {
                                ((DefaultTableModel) tableRef.getModel()).removeRow(row);
                                renumeroterLignes(tableRef);
                            }
                        } else {
                            fireEditingStopped();
                        }

                        break;

                    case "tabListAgent":
                        Object valeurNbr = tableRef.getModel().getValueAt(modelRow, 5);
                        int nbrOrd = 0;
                        if (valeurNbr != null) {
                            nbrOrd = Integer.parseInt(valeurNbr.toString());
                        }
                        Object id = tableRef.getValueAt(row, 0);
                        Object nom = tableRef.getValueAt(row, 2);

                        if (nbrOrd != 0) {

                            JOptionPane.showMessageDialog(null, "Impossible de supprimer le patient, car il est " + nbrOrd + " fois consulté...!");
                            return;
                        }

                        // Si row est -1 parce que l'édition est finie, on utilise la sélection
                        int confirm = JOptionPane.showConfirmDialog(null, "Vous voulez supprimer le patient :: " + nom + " ?", "Confirmation", JOptionPane.YES_NO_OPTION);
                        if (confirm == JOptionPane.YES_OPTION) {
                            if (row != -1) {
                                row = tableRef.getSelectedRow();
                                listener.onSupprimerPers(id, String.valueOf(nom));
                            }
                            if (row != -1) {
                                DefaultTableModel model = (DefaultTableModel) tableRef.getModel();
                                model.removeRow(row);
                                renumeroterLignes(tableRef);
                            }
                        }

                        // 3. ON SUPPRIME
//                        
                        break;
                    case "tabOrdDetail":
                        System.out.println("Gestion du stock produit");
                        if (row != -1) {
                            DefaultTableModel model = (DefaultTableModel) tableRef.getModel();
                            model.removeRow(row);

                            // 4. ON RENUMÉROTE
                            renumeroterLignes(tableRef);
                        }
                        break;

                    default:
                        System.out.println("Table non reconnue : " + nomTable);
                        break;
                }

            });

            panel.add(btnConsult);
            panel.add(btnSuppr);
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
            return panel;
        }

        @Override
        public Object getCellEditorValue() {
            return "Actions";
        }
    }

    public static class margeInterne extends DefaultTableCellRenderer {

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {

            super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

            // On définit la marge : 0 haut, 10 gauche, 0 bas, 10 droite
            setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 10, 0, 10));

            return this;
        }
    }

    public static void configurerTable(JTable table, TableActionListener actionConsult) {
        String identifiant = table.getName();

        if ("TableEntr".equals(identifiant)) {
            // Appliquer un design spécifique pour les entrées
            table.setBackground(Color.LIGHT_GRAY);
        } else if ("TableProduit".equals(identifiant)) {
            // Design pour les produits
            table.setRowHeight(30);
        }
        margeInterne paddingRenderer = new margeInterne();

        int last = table.getColumnCount() - 1;
        // On boucle sur toutes les colonnes sauf la dernière
        for (int i = 0; i < table.getColumnCount() - 1; i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(paddingRenderer);
        }

        // Garder tes configurations spécifiques après le padding
        // 1. Masquer l'ID
        table.getColumnModel().getColumn(0).setMinWidth(0);
        table.getColumnModel().getColumn(0).setMaxWidth(0);

        // 2. Centrage du N° (qui écrase le paddingRenderer par défaut sur cette colonne)
        DefaultTableCellRenderer centreRenderer = new DefaultTableCellRenderer();
        centreRenderer.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        table.getColumnModel().getColumn(0).setCellRenderer(centreRenderer);
        table.getColumnModel().getColumn(1).setMaxWidth(45);

        switch (identifiant) {
            case "tabOrdDetail" -> {
                table.setToolTipText("Liste des entrées en stock");
                // Table de l'ordonnance medicament
                table.getColumnModel().getColumn(3).setMaxWidth(45);
                table.getColumnModel().getColumn(3).setCellRenderer(centreRenderer);

                table.getColumnModel().getColumn(last).setCellRenderer(new ButtonRenderer());
                table.getColumnModel().getColumn(last).setCellEditor(new ButtonEditor(new JCheckBox(), table, actionConsult));
            }

            case "tabListAgent" -> {
                //Agent tableau
                table.setRowHeight(30);
                table.getColumnModel().getColumn(3).setMaxWidth(65);
                table.getColumnModel().getColumn(3).setCellRenderer(centreRenderer);

                table.getColumnModel().getColumn(4).setMaxWidth(45);
                table.getColumnModel().getColumn(4).setCellRenderer(centreRenderer);

                table.getColumnModel().getColumn(last).setCellRenderer(new ButtonRenderer());
                table.getColumnModel().getColumn(last).setCellEditor(new ButtonEditor(new JCheckBox(), table, actionConsult));
            }

            case "tabDocOrdAttente" -> {
                //Liste ordonnace
                table.setRowHeight(30);

                table.getColumnModel().getColumn(4).setMaxWidth(80);
                table.getColumnModel().getColumn(4).setCellRenderer(centreRenderer);

                table.getColumnModel().getColumn(last).setCellRenderer(new DoubleButtonRenderer());
                table.getColumnModel().getColumn(last).setCellEditor(new DoubleButtonEditor(new JCheckBox(), table, actionConsult));
            }

            case "tabOrdDetailPhar", "tabResumeJournalier", "tabResumeHebdomadaire", "tabResumeMensuel", "tabResumeAnnuel" -> {
                table.getColumnModel().getColumn(last).setMinWidth(0);
                table.getColumnModel().getColumn(last).setMaxWidth(0);
            }

            default -> {// Configuration par défaut pour toutes les autres tables
                //table.setAutoCreateRowSorter(true);
                table.setToolTipText("Liste des entrées en stock");
                // Table de l'ordonnance medicament
                table.getColumnModel().getColumn(3).setMaxWidth(45);
                table.getColumnModel().getColumn(3).setCellRenderer(centreRenderer);

                // Bouton Action
                table.getColumnModel().getColumn(last).setCellRenderer(new ButtonRenderer());
                table.getColumnModel().getColumn(last).setCellEditor(new ButtonEditor(new JCheckBox(), table, actionConsult));

            }
        }

        table.setRowHeight(30);
    }

    public static void renumeroterLignes(JTable table) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        for (int i = 0; i < model.getRowCount(); i++) {
            // On suppose que ta colonne "N°" est à l'index 1 (juste après l'ID caché)
            model.setValueAt(i + 1, i, 1);
        }
    }

    public static <T> void rechercheInstantane(JComboBox<Object> comboBox, List<T> items) {
        comboBox.setEditable(true);
        JTextField editor = (JTextField) comboBox.getEditor().getEditorComponent();

        editor.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                // Ignorer les touches spéciales
                if (Character.isISOControl(e.getKeyChar()) || e.getKeyCode() == KeyEvent.VK_ENTER) {
                    return;
                }

                String input = editor.getText();
                if (input.isEmpty()) {
                    comboBox.hidePopup();
                    return;
                }

                DefaultComboBoxModel<T> model = new DefaultComboBoxModel<>();
                boolean trouver = false;

                for (T item : items) {
                    // Ici on compare avec toString() qui doit retourner le nom du médicament
                    if (item.toString().toLowerCase().startsWith(input.toLowerCase())) {
                        model.addElement(item);
                        trouver = true;
                    }
                }

                if (trouver) {
                    comboBox.setModel((ComboBoxModel<Object>) model);
                    // Important : on garde le texte tapé dans l'éditeur
                    comboBox.getEditor().setItem(input);
                    comboBox.showPopup();

                    // Repositionner le curseur à la fin
                    editor.setText(input);
                } else {
                    comboBox.hidePopup();
                }
            }
        });
    }

    // On ajoute l'action dans les paramètres de la méthode
    public static void preparerTable(JTable table, TableActionListener action) {
        table.setShowVerticalLines(false);
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);

        // Appel correct (on passe juste la variable 'action')
        UtilGuiControlleur.configurerTable(table, action);
    }

    public static void afficherEnteteOrdonnance(PrincipalDocteurFrame frame, String num, String nom, String date) {
        if (frame == null) {
            return;
        }

        // On accède directement aux composants de la frame
        // Note : Tes JTextField doivent être en "public" ou avoir des getters
        frame.getTxtNumOrdonnance().setText(num);
        frame.getTxtNomPatient().setText(nom);
        frame.getTxtDateCreation().setText(date);
        // Tu peux même changer l'onglet directement ici si besoin
        // frame.getjTabbedPane1().setSelectedIndex(2);
    }

}
