/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package mx.itson.terminalautobuses.vistas;

import java.util.ArrayList;
import javax.swing.JOptionPane;
import mx.itson.terminalautobuses.controladores.AutobusController;
//import mx.itson.terminalautobuses.controladores.TerminalController;
import mx.itson.terminalautobuses.entidades.Autobus;
import mx.itson.terminalautobuses.enums.Ciudad;

/**
 *
 * @author dag13
 */
public class AutobusForm extends javax.swing.JDialog {
    
    // ------------------ // VARIABLES GLOBALES // ------------------
    
    //Se crea instancia para el controlador:
    AutobusController controlador = new AutobusController();
    
    //Se declara variable que tomará el valor del parámetro del constructor:
    Autobus autobus;
    
    //CIUDADES ES UN ENUM, SE PUEDE LISTAR POR SÍ MISMO
    //ArrayList<Ciudad> listaTerminales = new TerminalController().listar();

    // ------------------ // CONSTRUCTORES // ------------------

    public AutobusForm(java.awt.Frame parent, boolean modal) {
        //super(parent, modal);
        //initComponents();
    }
    
    public AutobusForm(java.awt.Frame parent, boolean modal, Autobus autobus) {
        super(parent, modal);
        initComponents();
        
        //Variable toma valor del argumento pasado al parámetro
        this.autobus = autobus;
        
        if(autobus == null){
            btnEliminar.setVisible(false);
        } else{
            tfModelo.setText(autobus.getModelo());
            tfTerminal.setText(autobus.getTerminal());
            //cbTerminal.getSelectedItem(autobus.getTerminal());
        }
    }

    // ------------------ // MÉTODOS // ------------------

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        lblAutobus = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        tfModelo = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        tfTerminal = new javax.swing.JTextField();
        jMenuBar1 = new javax.swing.JMenuBar();
        btnGuardar = new javax.swing.JMenu();
        btnEliminar = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));

        lblAutobus.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblAutobus.setForeground(new java.awt.Color(0, 0, 0));
        lblAutobus.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAutobus.setText("Autobús");

        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Modelo:");

        tfModelo.setBackground(new java.awt.Color(255, 255, 255));
        tfModelo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel9.setForeground(new java.awt.Color(0, 0, 0));
        jLabel9.setText("Terminal:");

        tfTerminal.setBackground(new java.awt.Color(255, 255, 255));
        tfTerminal.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(67, 67, 67)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(tfModelo, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9)
                            .addComponent(tfTerminal, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addComponent(lblAutobus, javax.swing.GroupLayout.PREFERRED_SIZE, 278, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 69, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblAutobus, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tfModelo, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tfTerminal, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(214, Short.MAX_VALUE))
        );

        btnGuardar.setText("Guardar");
        btnGuardar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnGuardarMouseClicked(evt);
            }
        });
        jMenuBar1.add(btnGuardar);

        btnEliminar.setText("Eliminar");
        btnEliminar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnEliminarMouseClicked(evt);
            }
        });
        jMenuBar1.add(btnEliminar);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // ------------------ // MÉTODOS DE EVENTOS // ------------------

    
    private void btnGuardarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnGuardarMouseClicked
        //Se pasa el valor ingresado a los componentes al constructor de PasajeroBD
        Autobus autobus = new Autobus(
                tfModelo.getText(),
                tfTerminal.getText()
        );
        
        //Si valor de PasajeroBD es null, se está creando un nuevo pasajero
        if(this.autobus == null){
            
            if(controlador.crear(autobus)){
                this.setVisible(false);
            }else{
                JOptionPane.showMessageDialog(this, "Ocurrió un error al intentar agregar al pasajero!");
            }
        } else{
            //Se pasa el ID de variable "pasajero"
            autobus.setId(this.autobus.getId());
            
            if(controlador.editar(autobus)){
                this.setVisible(false);
            }else{
                JOptionPane.showMessageDialog(this, "Ocurrió un error al intentar editar el pasajero!");
            }
        }
    }//GEN-LAST:event_btnGuardarMouseClicked

    private void btnEliminarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEliminarMouseClicked
        if(controlador.eliminar(autobus)){
            JOptionPane.showMessageDialog(this, "Pasajero eliminado exitosamente!");
            this.setVisible(false);
        } else{
            JOptionPane.showMessageDialog(this, "Ocurrió un error al intentar eliminar al pasajero!");
            this.setVisible(false);
        }
    }//GEN-LAST:event_btnEliminarMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(AutobusForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AutobusForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AutobusForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AutobusForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                AutobusForm dialog = new AutobusForm(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenu btnEliminar;
    private javax.swing.JMenu btnGuardar;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lblAutobus;
    private javax.swing.JTextField tfModelo;
    private javax.swing.JTextField tfTerminal;
    // End of variables declaration//GEN-END:variables
}
