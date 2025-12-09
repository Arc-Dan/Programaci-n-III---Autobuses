 
package mx.itson.terminalautobuses.vistas;

import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import mx.itson.terminalautobuses.controladores.PasajeroController;
import mx.itson.terminalautobuses.entidades.PasajeroBD;

 
public class PasajeroView extends javax.swing.JDialog {
    
    // ------------------ // VARIABLES GLOBALES // ------------------

    //Se crea una nueva instancia de PasajeroController
    PasajeroController  pasajeroController = new PasajeroController();
    ArrayList<PasajeroBD> lista;
    int pasajeroSeleccionado;
    
    // ------------------ // CONSTRUCTOR // ------------------

    public PasajeroView(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        
        this.llenarTabla();
        btnEditar.setVisible(false);
    } 
    
    // ------------------ // MÉTODOS // ------------------

    public void llenarTabla(){  
       lista = pasajeroController.listar();
       
      //Modelo: crear columnas y filas
       DefaultTableModel model = new DefaultTableModel();
       //model.addColumn("ID");
       model.addColumn("Nombre");
       model.addColumn("Apellido");
       model.addColumn("Edad");
       
      //Llenar tabla
      for(PasajeroBD p : lista ){ 
       model.addRow( new Object[]{
         p.getNombre(),
         p.getApellido(),
         p.getEdad()
       }); 
      } 
      //Agregar modelo a la tabla
      tblPasajeros.setModel(model);
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblPasajeros = new javax.swing.JTable();
        jMenuBar1 = new javax.swing.JMenuBar();
        btnAgregar = new javax.swing.JMenu();
        btnEditar = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 204, 204));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel1.setText("PASAJEROS");

        tblPasajeros.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tblPasajeros.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblPasajerosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblPasajeros);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 499, Short.MAX_VALUE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(16, 16, 16))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 302, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jMenuBar1.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        btnAgregar.setBackground(new java.awt.Color(255, 255, 255));
        btnAgregar.setText("Agregar");
        btnAgregar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnAgregar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnAgregarMouseClicked(evt);
            }
        });
        jMenuBar1.add(btnAgregar);

        btnEditar.setText("Editar");
        btnEditar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnEditar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnEditarMouseClicked(evt);
            }
        });
        jMenuBar1.add(btnEditar);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // ------------------ // MÉTODOS DE EVENTOS // ------------------

    private void btnAgregarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnAgregarMouseClicked
        //Se crea y se hace visible la ventana de PasajeroForm
        PasajeroForm form = new PasajeroForm(null,true,null);
        form.setVisible(true);
        
        //Se actualiza la tabla una vez cerrada la ventana de PasajeroForm
        this.llenarTabla();
    }//GEN-LAST:event_btnAgregarMouseClicked

    private void btnEditarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnEditarMouseClicked
        PasajeroBD n = lista.get(pasajeroSeleccionado );

        //Se crea y se hace visible la ventana de PasajeroForm
        PasajeroForm form = new PasajeroForm(null, true, n);
        form.setVisible(true);
        
        //Se actualiza la tabla una vez cerrada la ventana de PasajeroForm
        this.llenarTabla();
        
        /*
        if (lista == null || lista.isEmpty()) {
            System.out.println("Lista vacía");
            return;
        }
        if (pasajeroSeleccionado < 0 || pasajeroSeleccionado >= lista.size()) {
            System.out.println("Índice seleccionado inválido: " + pasajeroSeleccionado);
            return;
        }

        PasajeroBD n = lista.get(pasajeroSeleccionado);
        System.out.println("btnEditarMouseClicked - Nombre: " + n.getNombre() + " ID: " + n.getId());
        
        PasajeroForm form = new PasajeroForm(null, true, n);
        form.setVisible(true);
        this.llenarTabla();
        */
    }//GEN-LAST:event_btnEditarMouseClicked

    private void tblPasajerosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblPasajerosMouseClicked
        pasajeroSeleccionado = tblPasajeros.getSelectedRow();
        
        //Se hace visible el botón para editar pasajero
        btnEditar.setVisible(true);
        
        //Imprime el index de la lista del pasajero seleccionado
        //System.out.println(pasajeroSeleccionado);
        
        /*
        int viewRow = tblPasajeros.getSelectedRow();
        if (viewRow == -1) return; // nada seleccionado

        // Convierte índice de vista a índice de modelo (necesario si hay sorter)
        int modelRow = tblPasajeros.convertRowIndexToModel(viewRow);
        pasajeroSeleccionado = modelRow;

        btnEditar.setVisible(true);
        System.out.println("fila vista: " + viewRow + " fila modelo: " + modelRow);
        */
    }//GEN-LAST:event_tblPasajerosMouseClicked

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
            java.util.logging.Logger.getLogger(PasajeroView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PasajeroView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PasajeroView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PasajeroView.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                PasajeroView dialog = new PasajeroView(new javax.swing.JFrame(), true);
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
    private javax.swing.JMenu btnAgregar;
    private javax.swing.JMenu btnEditar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblPasajeros;
    // End of variables declaration//GEN-END:variables
}
