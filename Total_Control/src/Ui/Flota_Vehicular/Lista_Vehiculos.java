/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package Ui.Flota_Vehicular;

import Clases_DAO.DAO_Vehiculo;
import Clases_Modelo.Vehiculos;
import java.util.List;

/**
 *
 * @author jonat
 */

public class Lista_Vehiculos extends javax.swing.JDialog {
    
    public void cargarTabla() {
    String[] titulos = {"PLACA", "COD_INT", "CODIGO", "MARCA", "MODELO", "CLASE", "AÑO", "NRO. MOTOR", "NRO. CHASIS"};
    
    javax.swing.table.DefaultTableModel modelo = new javax.swing.table.DefaultTableModel(null, titulos) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    DAO_Vehiculo dao = new DAO_Vehiculo();
    List<Vehiculos> lista = dao.listar();

    for (Vehiculos v : lista) {
        Object[] fila = new Object[9];
        fila[0] = v.getIdVehiculos();
        fila[1] = v.getCodInterno();
        fila[2] = v.getCodigo();
        fila[3] = v.getMarca();
        fila[4] = v.getModelo();
        fila[5] = v.getClase();
        fila[6] = v.getAñoFabricacion();
        fila[7] = v.getNroMotor();
        fila[8] = v.getNroChasis();
        
        modelo.addRow(fila);
    }
    
    tblVehiculos.setModel(modelo);
}
    private Reg_Vehiculo padre;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Lista_Vehiculos.class.getName());

    public Lista_Vehiculos(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.padre = (Reg_Vehiculo) parent;
        
        cargarTabla();
    }
    public void filtrarTabla(String texto) {
        // 1. Definir columnas
        String[] titulos = {"PLACA", "COD_INT", "CODIGO", "MARCA", "MODELO", "CLASE", "AÑO", "NRO. MOTOR", "NRO. CHASIS"};

        javax.swing.table.DefaultTableModel modelo = new javax.swing.table.DefaultTableModel(null, titulos) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        // 2. Llamar al DAO con el texto de búsqueda
        DAO_Vehiculo dao = new DAO_Vehiculo();

        // Si la caja está vacía, trae todo (listar), si tiene texto, busca.
        List<Vehiculos> lista;
        if (texto.trim().isEmpty()) {
            lista = dao.listar(); // Asumiendo que tienes un método listar() que trae todo
        } else {
            lista = dao.buscar(texto); // El método nuevo que acabamos de crear
        }

        // 3. Llenar filas
        for (Vehiculos v : lista) {
            Object[] fila = new Object[9];
            fila[0] = v.getIdVehiculos();
            fila[1] = v.getCodInterno();
            fila[2] = v.getCodigo();
            fila[3] = v.getMarca();
            fila[4] = v.getModelo();
            fila[5] = v.getClase();
            fila[6] = v.getAñoFabricacion();
            fila[7] = v.getNroMotor();
            fila[8] = v.getNroChasis();

            modelo.addRow(fila);
        }

        tblVehiculos.setModel(modelo);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        txtBuscar = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblVehiculos = new javax.swing.JTable();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu2 = new javax.swing.JMenu();
        btnSalirM = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Lista de vehiculos");

        txtBuscar.addActionListener(this::txtBuscarActionPerformed);
        txtBuscar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarKeyReleased(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel1.setText("Buscar:");

        tblVehiculos.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        tblVehiculos.setModel(new javax.swing.table.DefaultTableModel(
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
        tblVehiculos.setShowGrid(false);
        tblVehiculos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblVehiculosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblVehiculos);
        tblVehiculos.getAccessibleContext().setAccessibleName("dtLista_Vehiculos");

        jMenuBar1.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jMenu2.setText("Archivo");

        btnSalirM.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        btnSalirM.setText("Salir");
        btnSalirM.addActionListener(this::btnSalirMActionPerformed);
        jMenu2.add(btnSalirM);

        jMenuBar1.add(jMenu2);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 954, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 303, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void tblVehiculosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblVehiculosMouseClicked
        if (evt.getClickCount() == 2) {
            int fila = tblVehiculos.getSelectedRow();
    
            if (fila == -1) {
                javax.swing.JOptionPane.showMessageDialog(this, "Seleccione un vehículo.");
                return;
            }

            String id = tblVehiculos.getValueAt(fila, 0).toString();
            String codInt = tblVehiculos.getValueAt(fila, 1).toString();
            String cod = tblVehiculos.getValueAt(fila, 2).toString();
            String marca = tblVehiculos.getValueAt(fila, 3).toString();
            String modelo = tblVehiculos.getValueAt(fila, 4).toString();
            String clase = tblVehiculos.getValueAt(fila, 5).toString();
            int anio = Integer.parseInt(tblVehiculos.getValueAt(fila, 6).toString());
            String motor = tblVehiculos.getValueAt(fila, 7).toString();
            String chasis = tblVehiculos.getValueAt(fila, 8).toString();

            Vehiculos v = new Vehiculos(id, codInt, cod, marca, modelo, clase, anio, motor, chasis);

            padre.setDatos(v);

            this.dispose();
        }
        
    }//GEN-LAST:event_tblVehiculosMouseClicked

    private void txtBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarActionPerformed
        
    }//GEN-LAST:event_txtBuscarActionPerformed

    private void txtBuscarKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarKeyReleased
        String busqueda = txtBuscar.getText();
        filtrarTabla(busqueda);        // TODO add your handling code here:
    }//GEN-LAST:event_txtBuscarKeyReleased

    private void btnSalirMActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirMActionPerformed
        this.dispose();// TODO add your handling code here:
    }//GEN-LAST:event_btnSalirMActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                Lista_Vehiculos dialog = new Lista_Vehiculos(new javax.swing.JFrame(), true);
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
    private javax.swing.JMenuItem btnSalirM;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblVehiculos;
    private javax.swing.JTextField txtBuscar;
    // End of variables declaration//GEN-END:variables
}
