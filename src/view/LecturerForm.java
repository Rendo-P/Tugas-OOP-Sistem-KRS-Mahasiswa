/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;
import java.sql.SQLException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Lecturer;
import controller.LecturerController;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author Pongo
 */
public class LecturerForm extends javax.swing.JFrame {
    
private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LecturerForm.class.getName());
private String selectedNIDN;
    LecturerController controller = new LecturerController();
    final String[] Expertise={"OOP","Web","English","Mobile"};
    final DefaultComboBoxModel comboModelExpert= new DefaultComboBoxModel(Expertise);
    
    public LecturerForm() throws SQLException {
        initComponents();
        loadLecturerData();
    }
   
    @SuppressWarnings("unchecked")
    private void loadLecturerData() throws SQLException{
        List<Lecturer> lecturer = controller.getLecturers();
        String[][] data = new String[lecturer.size()][5];
        
        for(int i=0; i < lecturer.size(); i++){
           data[i][0] = String.valueOf(lecturer.get(i).getidCard());
           data[i][1] = lecturer.get(i).getName();
           data[i][2] = lecturer.get(i).getNIDN();
           data[i][3] = lecturer.get(i).getExpertise();
        }
        String[] columnName = {"NIK", "Nama", "NIDN", "Keahlian"};
        tabelHasil.setModel(new javax.swing.table.DefaultTableModel(data, columnName));  
    }
    
     private void clearForm(){
        inNama.setText("");
        inNIK.setText("");
        inNIDN.setText("");
        inNIDN.setEditable(true);
     }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Judul = new javax.swing.JLabel();
        InpPanel = new javax.swing.JPanel();
        lblName = new javax.swing.JLabel();
        lblNIM = new javax.swing.JLabel();
        lblNIK = new javax.swing.JLabel();
        inNama = new javax.swing.JTextField();
        inNIDN = new javax.swing.JTextField();
        inNIK = new javax.swing.JTextField();
        lblProdi = new javax.swing.JLabel();
        pilihExpert = new javax.swing.JComboBox<>();
        Batal = new javax.swing.JButton();
        Hapus = new javax.swing.JButton();
        Simpan = new javax.swing.JButton();
        inSearch = new javax.swing.JTextField();
        tmblCari = new javax.swing.JButton();
        panelTabel = new javax.swing.JScrollPane();
        tabelHasil = new javax.swing.JTable();
        tmblKembali = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Judul.setText("MASTER LECTURER");

        InpPanel.setBorder(javax.swing.BorderFactory.createTitledBorder("Input Data"));

        lblName.setText("Nama");

        lblNIM.setText("NIDN");

        lblNIK.setText("NIK");

        inNama.addActionListener(this::inNamaActionPerformed);

        inNIDN.addActionListener(this::inNIDNActionPerformed);

        inNIK.addActionListener(this::inNIKActionPerformed);

        lblProdi.setText("Keahlian");

        pilihExpert.setModel(comboModelExpert);
        pilihExpert.setSelectedItem(comboModelExpert);
        pilihExpert.addActionListener(this::pilihExpertActionPerformed);

        Batal.setText("Batal");
        Batal.addActionListener(this::BatalActionPerformed);

        Hapus.setForeground(new java.awt.Color(255, 0, 0));
        Hapus.setText("Delete");
        Hapus.addActionListener(this::HapusActionPerformed);

        Simpan.setText("Simpan");
        Simpan.addActionListener(this::SimpanActionPerformed);

        javax.swing.GroupLayout InpPanelLayout = new javax.swing.GroupLayout(InpPanel);
        InpPanel.setLayout(InpPanelLayout);
        InpPanelLayout.setHorizontalGroup(
            InpPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(InpPanelLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(InpPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(InpPanelLayout.createSequentialGroup()
                        .addGroup(InpPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(InpPanelLayout.createSequentialGroup()
                                .addComponent(lblNIK, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(inNIK))
                            .addGroup(InpPanelLayout.createSequentialGroup()
                                .addComponent(lblName, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(inNama, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(63, 63, 63)
                        .addGroup(InpPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(InpPanelLayout.createSequentialGroup()
                                .addComponent(Batal)
                                .addGap(18, 18, 18)
                                .addComponent(Hapus)
                                .addGap(18, 18, 18)
                                .addComponent(Simpan))
                            .addGroup(InpPanelLayout.createSequentialGroup()
                                .addComponent(lblProdi, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(pilihExpert, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(12, 12, 12)))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(InpPanelLayout.createSequentialGroup()
                        .addComponent(lblNIM, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(inNIDN, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(376, 376, 376))))
        );
        InpPanelLayout.setVerticalGroup(
            InpPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(InpPanelLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(InpPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblName)
                    .addComponent(inNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(InpPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblProdi)
                        .addComponent(pilihExpert, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(InpPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNIM)
                    .addComponent(inNIDN, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(InpPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(InpPanelLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(InpPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblNIK)
                            .addComponent(inNIK, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, InpPanelLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(InpPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Batal)
                            .addComponent(Hapus)
                            .addComponent(Simpan))
                        .addGap(29, 29, 29))))
        );

        inSearch.setText("Pencarian");

        tmblCari.setText("Cari");
        tmblCari.addActionListener(this::tmblCariActionPerformed);

        tabelHasil.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nama", "NIM", "NIK", "Prodi"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        tabelHasil.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabelHasilMouseClicked(evt);
            }
        });
        panelTabel.setViewportView(tabelHasil);

        tmblKembali.setText("Kembali Ke Dashboard");
        tmblKembali.addActionListener(this::tmblKembaliActionPerformed);

        jLabel1.setText("Cari Berdasarkan Nama/NIDN");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(tmblKembali)
                        .addGap(75, 75, 75)
                        .addComponent(Judul)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(InpPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(panelTabel)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(inSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(tmblCari)))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Judul, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tmblKembali))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(InpPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(inSearch, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(tmblCari))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(panelTabel, javax.swing.GroupLayout.DEFAULT_SIZE, 105, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void inNamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inNamaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_inNamaActionPerformed

    private void inNIDNActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inNIDNActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_inNIDNActionPerformed

    private void inNIKActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_inNIKActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_inNIKActionPerformed

    private void pilihExpertActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pilihExpertActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_pilihExpertActionPerformed

    private void BatalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BatalActionPerformed
        // TODO add your handling code here:
        clearForm();
    }//GEN-LAST:event_BatalActionPerformed

    private void HapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_HapusActionPerformed
        // TODO add your handling code here:
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this Lecturer?",
            "Delete Confirmation",
            JOptionPane.YES_NO_OPTION
        );

        if(confirm == JOptionPane.YES_OPTION) {
            // Proses delete
            try {
                controller.delete(selectedNIDN);
                JOptionPane.showMessageDialog(this,"Lecturer deleted successfully!");
                this.selectedNIDN=null;
                this.clearForm();
                loadLecturerData();
            } catch (SQLException e) {
                Logger.getLogger(LecturerForm.class.getName()).log(Level.SEVERE, null, e);
                JOptionPane.showMessageDialog(this, e);
            }
        }
    }//GEN-LAST:event_HapusActionPerformed

    private void SimpanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SimpanActionPerformed
        // TODO add your handling code here:
        String name= inNama.getText();
        String idCard= inNIK.getText();
        String NIDN= inNIDN.getText();
        String Keahlian= pilihExpert.getSelectedItem().toString();

        if(name.isEmpty() || idCard.isEmpty() || Keahlian.isEmpty()){
            JOptionPane.showMessageDialog(this, "Please fill in all fields ", "Input Error", JOptionPane.ERROR_MESSAGE);
        }else {
            Lecturer lecturer = new Lecturer(idCard,name,NIDN,Keahlian);
            try {
                //kenali apakah update atau data baru, bisa dilihat dari selectedNIDN
                int res;
                if(selectedNIDN != null){
                    //jika selectedNIDN tidak Null
                    res = controller.update(lecturer,selectedNIDN);
                }else{
                    res = controller.create(lecturer);
                }
                if (res == 1) {
                    JOptionPane.showMessageDialog(this, "User created successfully ", "Success", JOptionPane.INFORMATION_MESSAGE);
                    this.selectedNIDN=null;
                    this.clearForm();
                    loadLecturerData();
                }else {
                    JOptionPane.showMessageDialog(this, "Error occurred while inserting ", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (SQLException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_SimpanActionPerformed

    private void tmblCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tmblCariActionPerformed
        // TODO add your handling code here:
    String keyword = inSearch.getText().trim();

    List<Lecturer> lecturers;

    if(keyword.isEmpty()){
        lecturers = controller.getLecturers();
    }else{
        lecturers = controller.search(keyword);
    }
    String[][] data = new String[lecturers.size()][4];

    for(int i = 0; i < lecturers.size(); i++){

        data[i][0] = lecturers.get(i).getidCard();
        data[i][1] = lecturers.get(i).getNIDN();
        data[i][2] = lecturers.get(i).getName();
        data[i][3] = lecturers.get(i).getExpertise();
    }
    String[] columnName = {
        "NIK",
        "NIDN",
        "Nama",
        "Keahlian"
    };
    tabelHasil.setModel(new DefaultTableModel(data, columnName));
    }//GEN-LAST:event_tmblCariActionPerformed

    private void tabelHasilMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabelHasilMouseClicked
        // TODO add your handling code here:
        int selectedRow =tabelHasil.getSelectedRow();
        if(selectedRow != -1){
            inNIDN.setEditable(true);
            selectedNIDN = tabelHasil.getValueAt(selectedRow, 2).toString();
            inNIK.setText(tabelHasil.getValueAt(selectedRow, 0).toString());
            inNama.setText(tabelHasil.getValueAt(selectedRow, 1).toString());
            inNIDN.setText(tabelHasil.getValueAt(selectedRow, 2).toString());
            pilihExpert.setSelectedItem(tabelHasil.getValueAt(selectedRow, 3).toString());
        }
    }//GEN-LAST:event_tabelHasilMouseClicked

    private void tmblKembaliActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tmblKembaliActionPerformed
        // TODO add your handling code here:
        DashBoard dashboard = new DashBoard();
        dashboard.setVisible(true);

        this.dispose();
    }//GEN-LAST:event_tmblKembaliActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            try {
                new LecturerForm().setVisible(true);
            } catch (SQLException ex) {
                System.getLogger(LecturerForm.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Batal;
    private javax.swing.JButton Hapus;
    private javax.swing.JPanel InpPanel;
    private javax.swing.JLabel Judul;
    private javax.swing.JButton Simpan;
    private javax.swing.JTextField inNIDN;
    private javax.swing.JTextField inNIK;
    private javax.swing.JTextField inNama;
    private javax.swing.JTextField inSearch;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel lblNIK;
    private javax.swing.JLabel lblNIM;
    private javax.swing.JLabel lblName;
    private javax.swing.JLabel lblProdi;
    private javax.swing.JScrollPane panelTabel;
    private javax.swing.JComboBox<String> pilihExpert;
    private javax.swing.JTable tabelHasil;
    private javax.swing.JButton tmblCari;
    private javax.swing.JButton tmblKembali;
    // End of variables declaration//GEN-END:variables
}
