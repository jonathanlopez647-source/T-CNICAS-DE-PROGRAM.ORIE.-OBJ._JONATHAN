/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Ui.Flota_Vehicular;
import Clases_Conexion.Conexion;
import Clases_DAO.DAO_Vehiculo;
import Clases_Modelo.Vehiculos;


public class Reg_Vehiculo extends javax.swing.JFrame {
    public void limpiarCampos() {
        txtPlaca.setText("");
        txtCod_interno.setText("");
        txtCodigo.setText("");
        txtMarca.setText("");
        txtModelo.setText("");
        txtClase.setText("");
        txtAño_fabric.setText("");
        txtNum_chasis.setText("");
        txtNum_motor.setText("");
        txtPlaca.requestFocus();
        
        esEdicion = false;
    
        txtPlaca.setEditable(true);
    }
    public void setDatos(Vehiculos v) {
        txtPlaca.setText(v.getIdVehiculos());
        txtCod_interno.setText(v.getCodInterno());
        txtCodigo.setText(v.getCodigo());
        txtMarca.setText(v.getMarca());
        txtModelo.setText(v.getModelo());
        txtClase.setText(v.getClase());
        txtAño_fabric.setText(String.valueOf(v.getAñoFabricacion())); // Convertir int a String
        txtNum_chasis.setText(v.getNroMotor());
        txtNum_motor.setText(v.getNroChasis());
        esEdicion = true;
    
        txtPlaca.setEditable(false);
    }
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Reg_Vehiculo.class.getName());
    private boolean esEdicion = false;
    public Reg_Vehiculo() {
        initComponents();
        limpiarCampos();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        txtAño_fabric = new javax.swing.JTextField();
        txtPlaca = new javax.swing.JTextField();
        txtMarca = new javax.swing.JTextField();
        txtModelo = new javax.swing.JTextField();
        txtClase = new javax.swing.JTextField();
        txtNum_motor = new javax.swing.JTextField();
        txtNum_chasis = new javax.swing.JTextField();
        txtCod_interno = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        btnSalir = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnNuevo = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Vehiculos");
        setResizable(false);

        jPanel2.setBackground(javax.swing.UIManager.getDefaults().getColor("Button.background"));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 1, 12))); // NOI18N
        jPanel2.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel1.setText("Codigo:");

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel2.setText("Marca:");

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel3.setText("Modelo:");

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel4.setText("Codigo interno:");

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel5.setText("Clase:");

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel6.setText("Año de fabricacion:");

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel7.setText("Placa:");

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel8.setText("Nro. Motor:");

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel9.setText("Nro. Chasis:");

        txtCodigo.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        txtAño_fabric.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        txtPlaca.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        txtMarca.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        txtModelo.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        txtClase.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        txtNum_motor.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        txtNum_chasis.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        txtCod_interno.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel9)
                    .addComponent(jLabel6)
                    .addComponent(jLabel8)
                    .addComponent(jLabel7)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtMarca, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNum_chasis, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNum_motor, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtAño_fabric, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPlaca, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(txtModelo, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtClase, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(txtCod_interno, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtCod_interno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7)
                    .addComponent(txtPlaca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtMarca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(txtModelo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5)
                    .addComponent(txtClase, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtAño_fabric, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtNum_motor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtNum_chasis, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        txtCodigo.getAccessibleContext().setAccessibleName("txtCodigo");
        txtAño_fabric.getAccessibleContext().setAccessibleName("txtAño");
        txtAño_fabric.getAccessibleContext().setAccessibleDescription("");
        txtPlaca.getAccessibleContext().setAccessibleName("txtPlaca");
        txtMarca.getAccessibleContext().setAccessibleName("txtMarca");
        txtModelo.getAccessibleContext().setAccessibleName("txtModelo");
        txtClase.getAccessibleContext().setAccessibleName("txtClase");
        txtNum_motor.getAccessibleContext().setAccessibleName("txtNum_Motor");
        txtNum_chasis.getAccessibleContext().setAccessibleName("txtNum_Chasis");
        txtCod_interno.getAccessibleContext().setAccessibleName("txtCod_Interno");

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        btnSalir.setIcon(new javax.swing.ImageIcon("D:\\TÉCNICAS DE PROGRAM.ORIE. OBJ\\PROYECTO FINAL\\Total_Control\\Recursos\\iconos\\salir.png")); // NOI18N
        btnSalir.setToolTipText("Salir");

        btnGuardar.setIcon(new javax.swing.ImageIcon("D:\\TÉCNICAS DE PROGRAM.ORIE. OBJ\\PROYECTO FINAL\\Total_Control\\Recursos\\iconos\\guardar.png")); // NOI18N
        btnGuardar.setToolTipText("Guardar");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);

        btnNuevo.setIcon(new javax.swing.ImageIcon("D:\\TÉCNICAS DE PROGRAM.ORIE. OBJ\\PROYECTO FINAL\\Total_Control\\Recursos\\iconos\\nuevo.png")); // NOI18N
        btnNuevo.setToolTipText("Nuevo");

        btnEliminar.setIcon(new javax.swing.ImageIcon("D:\\TÉCNICAS DE PROGRAM.ORIE. OBJ\\PROYECTO FINAL\\Total_Control\\Recursos\\iconos\\eliminar.png")); // NOI18N
        btnEliminar.setToolTipText("Eliminar");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        btnBuscar.setIcon(new javax.swing.ImageIcon("D:\\TÉCNICAS DE PROGRAM.ORIE. OBJ\\PROYECTO FINAL\\Total_Control\\Recursos\\iconos\\buscar.png")); // NOI18N
        btnBuscar.setToolTipText("Buscar");
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnNuevo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSalir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnGuardar, javax.swing.GroupLayout.DEFAULT_SIZE, 45, Short.MAX_VALUE)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnEliminar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        btnSalir.getAccessibleContext().setAccessibleName("btnSalir");
        btnGuardar.getAccessibleContext().setAccessibleName("btnGuardar");
        btnNuevo.getAccessibleContext().setAccessibleName("btnNuevo");
        btnEliminar.getAccessibleContext().setAccessibleName("btnEliminar");
        btnBuscar.getAccessibleContext().setAccessibleName("btnBuscar");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(15, 15, 15))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        Lista_Vehiculos dialog = new Lista_Vehiculos(this, true); 
    
        dialog.setLocationRelativeTo(this);

        dialog.setVisible(true);
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        /*if (txtPlaca.getText().isEmpty() || txtMarca.getText().isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Por favor complete al menos el ID y la Marca.");
        return;
        }

        String id = txtPlaca.getText();
        String codInt = txtCod_interno.getText();
        String cod = txtCodigo.getText();
        String marca = txtMarca.getText();
        String modelo = txtModelo.getText();
        String clase = txtClase.getText();
        String motor = txtNum_motor.getText();
        String chasis = txtNum_motor.getText();

        int anio = 0;
        try {
            anio = Integer.parseInt(txtAño_fabric.getText());
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "El campo Año debe ser un número válido.");
            return; // Detenemos si el año está mal
        }
        Vehiculos v = new Vehiculos(id, codInt, cod, marca, modelo, clase, anio, motor, chasis);

        DAO_Vehiculo dao = new DAO_Vehiculo();

        if (dao.registrar(v)) {
            javax.swing.JOptionPane.showMessageDialog(this, "¡Vehículo registrado correctamente!");

            limpiarCampos(); 
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Error al guardar.\nVerifique que el ID no esté duplicado.");
        }*/
        
        // 1. Validaciones básicas (Igual que antes)
        if (txtPlaca.getText().isEmpty() || txtMarca.getText().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Complete los campos obligatorios.");
            return;
        }

        // Validar año
        int año = 0;
        try {
            año = Integer.parseInt(txtAño_fabric.getText());
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "El año debe ser un número.");
            return;
        }

        // 2. Crear el objeto con los datos de las cajas
        Vehiculos v = new Vehiculos(
            txtPlaca.getText(),
            txtCod_interno.getText(),
            txtCodigo.getText(),
            txtMarca.getText(),
            txtModelo.getText(),
            txtClase.getText(),
            año,
            txtNum_chasis.getText(),
            txtNum_motor.getText()
        );

        DAO_Vehiculo dao = new DAO_Vehiculo();
        boolean resultado = false;

        if (esEdicion) {
            resultado = dao.modificar(v); 

            if (resultado) {
                javax.swing.JOptionPane.showMessageDialog(this, "¡Datos actualizados correctamente!");
                limpiarCampos(); // Vuelve a estado "Nuevo"
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Error al actualizar.");
            }

        } else {
            resultado = dao.registrar(v);

            if (resultado) {
                javax.swing.JOptionPane.showMessageDialog(this, "¡Vehículo registrado exitosamente!");
                limpiarCampos();
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Error al registrar. Verifique si el ID ya existe.");
            }
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        if (txtPlaca.getText().isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Primero debe buscar y cargar un vehículo para poder eliminarlo.");
        return;
    }

    String idParaBorrar = txtPlaca.getText();

    int confirmacion = javax.swing.JOptionPane.showConfirmDialog(this, 
            "¿Está seguro de eliminar el registro con ID: " + idParaBorrar + "?\nEsta acción no se puede deshacer.", 
            "Confirmar Eliminación", 
            javax.swing.JOptionPane.YES_NO_OPTION);

    // 4. EJECUTAR ELIMINACIÓN
    if (confirmacion == javax.swing.JOptionPane.YES_OPTION) {
        
        DAO_Vehiculo dao = new DAO_Vehiculo();
        
        if (dao.eliminar(idParaBorrar)) {
            javax.swing.JOptionPane.showMessageDialog(this, "Registro eliminado correctamente.");
            
            limpiarCampos(); 
            
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Error al eliminar. Verifique que el vehículo no tenga registros asociados.");
        }
    }
    }//GEN-LAST:event_btnEliminarActionPerformed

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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Reg_Vehiculo().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnSalir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField txtAño_fabric;
    private javax.swing.JTextField txtClase;
    private javax.swing.JTextField txtCod_interno;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtMarca;
    private javax.swing.JTextField txtModelo;
    private javax.swing.JTextField txtNum_chasis;
    private javax.swing.JTextField txtNum_motor;
    private javax.swing.JTextField txtPlaca;
    // End of variables declaration//GEN-END:variables
}
