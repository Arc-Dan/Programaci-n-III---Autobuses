/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package mx.itson.terminalautobuses.vistas;

import java.util.ArrayList;
import javax.swing.JOptionPane;
import mx.itson.terminalautobuses.controladores.AutobusController;
import mx.itson.terminalautobuses.controladores.BoletoController;
import mx.itson.terminalautobuses.controladores.PasajeroController;
import mx.itson.terminalautobuses.entidades.Autobus;
import mx.itson.terminalautobuses.entidades.PasajeroBD;
import mx.itson.terminalautobuses.entidades.Boleto;
import mx.itson.terminalautobuses.enums.Ciudad;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author dag13
 */
public class BoletoForm extends javax.swing.JDialog {
    
    // ------------------ // VARIABLES GLOBALES // ------------------
    
    //Se crea instancia para el controlador:
    BoletoController controlador = new BoletoController();
    
    //Se declara variable que tomará el valor del parámetro del constructor:
    Boleto boleto;
    String origen;
    String destino;
    //Se crea instancia de LocalDateTime para guardar la fecha de compra del boleto:
    LocalDateTime fechaActual;
    
    //Se declaran listas para los combobox
    ArrayList<PasajeroBD> listaPasajeros = new PasajeroController().listar();
    ArrayList<Autobus> listaAutobuses = new AutobusController().listar();

    // ------------------ // CONSTRUCTORES // ------------------

    public BoletoForm(java.awt.Frame parent, boolean modal) {
        //super(parent, modal);
        //initComponents();
    }
    
    public BoletoForm(java.awt.Frame parent, boolean modal, Boleto boleto) {
        super(parent, modal);
        initComponents();
        
        //Variable toma valor del argumento pasado al parámetro
        this.boleto = boleto;
        
        //Se iteran elementos de "listaPasajeros", "listaAutobuses" y enumerador "Ciudad" para agregar al Combobox
        for(PasajeroBD p: listaPasajeros){
            cbPasajero.addItem(p.getNombre());
        }
        
        for(Autobus a: listaAutobuses){
            cbAutobus.addItem(a.getModelo());
        }
        
        for(Ciudad c: Ciudad.values()){
            cbOrigen.addItem(c+"");
            cbDestino.addItem(c+"");
        }
                
        if(boleto == null){
         btnEliminar.setVisible(false);
        }else{
            lblBoleto.setText("Boleto: " + boleto.getId());
            cbPasajero.setSelectedItem(boleto.getPasajero().getNombre());
            cbAutobus.setSelectedItem(boleto.getAutobus().getModelo());
            cbOrigen.setSelectedItem(boleto.getOrigen());
            cbDestino.setSelectedItem(boleto.getDestino());
            tfPrecio.setText(boleto.getPrecio()+"");
        }
    }

    // ------------------ // MÉTODOS // ------------------

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        lblBoleto = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        cbPasajero = new javax.swing.JComboBox<>();
        cbOrigen = new javax.swing.JComboBox<>();
        cbAutobus = new javax.swing.JComboBox<>();
        cbDestino = new javax.swing.JComboBox<>();
        jLabel7 = new javax.swing.JLabel();
        tfPrecio = new javax.swing.JTextField();
        jMenuBar1 = new javax.swing.JMenuBar();
        btnGuardar = new javax.swing.JMenu();
        btnEliminar = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel2.setBackground(new java.awt.Color(204, 204, 204));

        lblBoleto.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblBoleto.setForeground(new java.awt.Color(0, 0, 0));
        lblBoleto.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblBoleto.setText("Boleto");

        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Pasajero:");

        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Origen:");

        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Autobús:");

        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Destino:");

        cbPasajero.setBackground(new java.awt.Color(255, 255, 255));
        cbPasajero.setForeground(new java.awt.Color(0, 0, 0));

        cbOrigen.setBackground(new java.awt.Color(255, 255, 255));
        cbOrigen.setForeground(new java.awt.Color(0, 0, 0));

        cbAutobus.setBackground(new java.awt.Color(255, 255, 255));
        cbAutobus.setForeground(new java.awt.Color(0, 0, 0));

        cbDestino.setBackground(new java.awt.Color(255, 255, 255));
        cbDestino.setForeground(new java.awt.Color(0, 0, 0));

        jLabel7.setForeground(new java.awt.Color(0, 0, 0));
        jLabel7.setText("Precio:");

        tfPrecio.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(58, 58, 58)
                        .addComponent(lblBoleto, javax.swing.GroupLayout.PREFERRED_SIZE, 278, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(cbPasajero, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 156, Short.MAX_VALUE)
                        .addComponent(jLabel6)
                        .addGap(153, 153, 153))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 155, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cbOrigen, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel4))
                        .addGap(26, 26, 26))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(cbAutobus, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(cbDestino, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26))))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(178, 178, 178)
                        .addComponent(jLabel7))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(111, 111, 111)
                        .addComponent(tfPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(lblBoleto, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbPasajero, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbOrigen, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(32, 32, 32)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(cbAutobus, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbDestino, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING))
                .addGap(47, 47, 47)
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(tfPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(91, Short.MAX_VALUE))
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
        PasajeroBD pasajeroSeleccionado = null;
        Autobus autobusSeleccionado = null;
        
        //Se asigna el valor de la hora actual:
        this.fechaActual = LocalDateTime.now();
        
        //Se formatea según patrón compatible con la base de datos:
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        //Se declara variable "fechaCompra" y se asigna el valor formateado de fecha y hora actual
        String fechaCompra = fechaActual.format(formatter);

        //Se obtienen los items seleccionados en el Combobox y se guardan en variables "pasajeroSeleccionado" y "autobusSeleccionado":
        for(PasajeroBD p : listaPasajeros){
            if(p.getNombre().equals(cbPasajero.getSelectedItem()+"")){
                pasajeroSeleccionado = p;
            }
        }
        
        for(Autobus a : listaAutobuses){
            if(a.getModelo().equals(cbAutobus.getSelectedItem()+"")){
                autobusSeleccionado = a;
            }
        }
        
        //Se asigna a variables String el texto del elemento del enumerador seleccionado en el Combobox
        this.origen = cbOrigen.getSelectedItem()+"";
        this.destino = cbDestino.getSelectedItem()+"";
        
        //Se crea nueva instancia de clase Boleto y se asignan los valores a sus atributos:
        Boleto boleto = new Boleto(
                pasajeroSeleccionado,
                autobusSeleccionado,
                Double.parseDouble(tfPrecio.getText()),
                fechaCompra,
                this.origen,
                this.destino
        );
        
        //Si valor del boleto es null, se está creando un nuevo boleto
        if(this.boleto == null){
            
            if(controlador.crear(boleto)){
                this.setVisible(false);
            }else{
                JOptionPane.showMessageDialog(this, "Ocurrió un error al intentar agregar el boleto!");
            }
        } else{
            //Se pasa el ID de variable "boleto"
            boleto.setId(this.boleto.getId());
            
            if(controlador.editar(boleto)){
                this.setVisible(false);
            }else{
                JOptionPane.showMessageDialog(this, "Ocurrió un error al intentar editar el boleto!");
            }
        }
    }//GEN-LAST:event_btnGuardarMouseClicked

    private void btnEliminarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEliminarMouseClicked
        if(controlador.eliminar(boleto)){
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
            java.util.logging.Logger.getLogger(BoletoForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(BoletoForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(BoletoForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(BoletoForm.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                BoletoForm dialog = new BoletoForm(new javax.swing.JFrame(), true);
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
    private javax.swing.JComboBox<String> cbAutobus;
    private javax.swing.JComboBox<String> cbDestino;
    private javax.swing.JComboBox<String> cbOrigen;
    private javax.swing.JComboBox<String> cbPasajero;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JLabel lblBoleto;
    private javax.swing.JTextField tfPrecio;
    // End of variables declaration//GEN-END:variables
}
