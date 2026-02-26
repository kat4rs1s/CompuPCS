
package vista;

import controlador.EmpleadoController;
import modelo.Empleado;


import java.awt.Font;
import java.util.List;

import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;




/**
 *
 * @author Franklin
 */
public class CRUD_Empleados extends javax.swing.JFrame {
    
    private final EmpleadoController ctrl = new EmpleadoController();
    
    
    /**
     * Creates new form CRUD_Productos
     */
    public CRUD_Empleados() {
        initComponents();        
        
        //Desactivar la edicion de celdas
        jTableEMPLEADOS.setDefaultEditor(Object.class, null);
        
        
        cargarTabla();
        // Desactivo el text fiel que tiene el ID producto
        jTxtID.setEnabled(false);               
    }
    
    // 1) Registrar click en la tabla 
    private void cargarTabla() {        
        List<Empleado> lista = ctrl.listarEmpleados();        
        DefaultTableModel modelo = new DefaultTableModel(                   
                new Object[]{"ID","NOMBRES","APELLIDOS","DNI","CARGO","TELEFONO","SUELDO","SUCURSAL"}, 0);        
        for (Empleado em : lista) {            
            modelo.addRow(new Object[]{                
                em.getID_Empleado(),
                em.getNombres(),
                em.getApellidos(),
                em.getDNI(),
                em.getCargo(),
                em.getTelefono(),
                em.getSueldo(),
                em.getID_Sucursal()
            });        
        }        
        jTableEMPLEADOS.setModel(modelo);
                
        // Para que no se pueda mover las columnas en el formulario
        jTableEMPLEADOS.getTableHeader().setReorderingAllowed(false);
        // Ajuste de anchos de columna
        configurarColumnasTabla();
        alinearColumnasDerecha(6, 7); // Índices de "Cantidad" y "Precio"
        centrarEncabezadoTabla();
    }
    
    private void centrarEncabezadoTabla() {        
        javax.swing.table.JTableHeader header = jTableEMPLEADOS.getTableHeader();
        javax.swing.table.DefaultTableCellRenderer renderer = 
        (javax.swing.table.DefaultTableCellRenderer) header.getDefaultRenderer();
        renderer.setHorizontalAlignment(javax.swing.JLabel.CENTER);
        header.repaint();
    }
    
    private void configurarColumnasTabla() {
        jTableEMPLEADOS.setAutoResizeMode(jTableEMPLEADOS.AUTO_RESIZE_OFF);
        // Para cambiar el tamaño de los encabezado de las tablas
        jTableEMPLEADOS.getTableHeader().setFont(new Font("segoe UI", Font.BOLD, 15));
        
        jTableEMPLEADOS.setRowHeight(25); // Agrandar las celdas
        jTableEMPLEADOS.getColumnModel().getColumn(0).setPreferredWidth(60);  // ID
        jTableEMPLEADOS.getColumnModel().getColumn(1).setPreferredWidth(185); // Nombres
        jTableEMPLEADOS.getColumnModel().getColumn(2).setPreferredWidth(185); // Apellidos
        jTableEMPLEADOS.getColumnModel().getColumn(3).setPreferredWidth(120); // DNI
        jTableEMPLEADOS.getColumnModel().getColumn(4).setPreferredWidth(220);  // CARGO
        jTableEMPLEADOS.getColumnModel().getColumn(5).setPreferredWidth(120);  // TELEFONO
        jTableEMPLEADOS.getColumnModel().getColumn(6).setPreferredWidth(120);  // SUELDO
        jTableEMPLEADOS.getColumnModel().getColumn(7).setPreferredWidth(90);  // ID SUCURSAL
    }
    
    private void alinearColumnasDerecha(int... columnas) {
        javax.swing.table.DefaultTableCellRenderer derecha = new javax.swing.table.DefaultTableCellRenderer();
        derecha.setHorizontalAlignment(javax.swing.JLabel.RIGHT);

        for (int col : columnas) {
        jTableEMPLEADOS.getColumnModel().getColumn(col).setCellRenderer(derecha);
        }
    }
    
    
    // 2) Método que carga los campos del registro seleccionado
    private void cargarDatosSeleccionados() {
        DefaultTableModel model = (DefaultTableModel) jTableEMPLEADOS.getModel();
        int fila = jTableEMPLEADOS.getSelectedRow();
        if (fila >= 0) {
        jTxtID.setText(model.getValueAt(fila, 0).toString());
        jTxtNOMBRES.setText(model.getValueAt(fila, 1).toString());
        jTxtAPELLIDOS.setText(model.getValueAt(fila, 2).toString());
        jTxtDNI.setText(model.getValueAt(fila, 3).toString());
        jTxtCARGO.setText(model.getValueAt(fila, 4).toString());
        jTxtTELEFONO.setText(model.getValueAt(fila, 5).toString());
        jTxtSUELDO.setText(model.getValueAt(fila, 6).toString());
        jTxtSUCURSAL.setText(model.getValueAt(fila, 7).toString());
        }
    }
    
    // 3) Limpia todos los campos (para “Nuevo”)
    private void limpiarCampos() {
        jTxtID.setText("");
        jTxtNOMBRES.setText("");
        jTxtAPELLIDOS.setText("");
        jTxtDNI.setText("");
        jTxtCARGO.setText("");
        jTxtTELEFONO.setText("");
        jTxtSUELDO.setText("");
        jTxtSUCURSAL.setText("");
        jTxtNOMBRES.requestFocus();
    }
    
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jTxtID = new javax.swing.JTextField();
        jTxtNOMBRES = new javax.swing.JTextField();
        jTxtAPELLIDOS = new javax.swing.JTextField();
        jTxtDNI = new javax.swing.JTextField();
        jTxtCARGO = new javax.swing.JTextField();
        jTxtTELEFONO = new javax.swing.JTextField();
        jTxtSUELDO = new javax.swing.JTextField();
        jBtnNUEVO = new javax.swing.JButton();
        jBtnGUARDAR = new javax.swing.JButton();
        jBtnMODIFICAR = new javax.swing.JButton();
        jBtnELIMINAR = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        jTxtSUCURSAL = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableEMPLEADOS = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Datos Empleados", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18))); // NOI18N

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel1.setText("ID:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel2.setText("Nombres:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel3.setText("Apellidos:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel4.setText("DNI:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel5.setText("Cargo:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel6.setText("Telefono:");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel7.setText("Sucursal:");

        jTxtID.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N

        jTxtNOMBRES.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jTxtNOMBRES.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTxtNOMBRESActionPerformed(evt);
            }
        });

        jTxtAPELLIDOS.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jTxtAPELLIDOS.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTxtAPELLIDOSActionPerformed(evt);
            }
        });

        jTxtDNI.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N

        jTxtCARGO.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N

        jTxtTELEFONO.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N

        jTxtSUELDO.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jTxtSUELDO.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTxtSUELDOActionPerformed(evt);
            }
        });

        jBtnNUEVO.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jBtnNUEVO.setText("Nuevo");
        jBtnNUEVO.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnNUEVOActionPerformed(evt);
            }
        });

        jBtnGUARDAR.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jBtnGUARDAR.setText("Guardar");
        jBtnGUARDAR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnGUARDARActionPerformed(evt);
            }
        });

        jBtnMODIFICAR.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jBtnMODIFICAR.setText("Modificar");
        jBtnMODIFICAR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnMODIFICARActionPerformed(evt);
            }
        });

        jBtnELIMINAR.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jBtnELIMINAR.setText("Eliminar");
        jBtnELIMINAR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jBtnELIMINARActionPerformed(evt);
            }
        });

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel8.setText("Sueldo");

        jTxtSUCURSAL.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jTxtSUCURSAL.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTxtSUCURSALActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTxtNOMBRES, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 306, Short.MAX_VALUE)
                            .addComponent(jTxtDNI, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jTxtSUELDO, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jTxtCARGO)
                            .addComponent(jTxtTELEFONO)
                            .addComponent(jTxtID)
                            .addComponent(jTxtAPELLIDOS)
                            .addComponent(jTxtSUCURSAL, javax.swing.GroupLayout.Alignment.TRAILING)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jBtnELIMINAR, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jBtnNUEVO, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jBtnGUARDAR, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jBtnMODIFICAR, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap())))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTxtID, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTxtNOMBRES, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(21, 21, 21)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTxtAPELLIDOS, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTxtDNI, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jTxtCARGO, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jTxtTELEFONO, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTxtSUELDO, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTxtSUCURSAL, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jBtnNUEVO, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jBtnGUARDAR, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jBtnMODIFICAR, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jBtnELIMINAR, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jTableEMPLEADOS.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jTableEMPLEADOS.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jTableEMPLEADOS.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableEMPLEADOSMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTableEMPLEADOS);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 535, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 729, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jBtnNUEVOActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnNUEVOActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_jBtnNUEVOActionPerformed

    private void jTxtSUELDOActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTxtSUELDOActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTxtSUELDOActionPerformed

    private void jTableEMPLEADOSMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableEMPLEADOSMouseClicked
       cargarDatosSeleccionados();
    }//GEN-LAST:event_jTableEMPLEADOSMouseClicked

    private void jBtnGUARDARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnGUARDARActionPerformed
        Empleado em = new Empleado();
        em.setNombres(jTxtNOMBRES.getText());
        em.setApellidos(jTxtAPELLIDOS.getText());
        em.setDNI(jTxtDNI.getText());
        em.setCargo(jTxtCARGO.getText());
        em.setTelefono(jTxtTELEFONO.getText());
        em.setSueldo(Double.parseDouble(jTxtSUELDO.getText()));
        em.setID_Sucursal(Integer.parseInt(jTxtSUCURSAL.getText()));

        boolean ok = ctrl.crearEmpleado(em);
        JOptionPane.showMessageDialog(this, ok 
            ? "Empleado guardado con éxito" 
            : "Error al guardar empleado");
        cargarTabla();
        limpiarCampos();
    }//GEN-LAST:event_jBtnGUARDARActionPerformed

    private void jBtnMODIFICARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnMODIFICARActionPerformed
        Empleado em = new Empleado();
        em.setID_Empleado(Integer.parseInt(jTxtID.getText()));
        em.setNombres(jTxtNOMBRES.getText());
        em.setApellidos(jTxtAPELLIDOS.getText());
        em.setDNI(jTxtDNI.getText());
        em.setCargo(jTxtCARGO.getText());
        em.setTelefono(jTxtTELEFONO.getText());
        em.setSueldo(Double.parseDouble(jTxtSUELDO.getText()));
        em.setID_Sucursal(Integer.parseInt(jTxtSUCURSAL.getText()));
        
        boolean ok = ctrl.actualizarEmpleado(em);
        JOptionPane.showMessageDialog(this, ok 
            ? "Empleado modificado con éxito" 
            : "Error al modificar empleado");
        cargarTabla();
        limpiarCampos();
    }//GEN-LAST:event_jBtnMODIFICARActionPerformed

    private void jBtnELIMINARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnELIMINARActionPerformed
        int id = Integer.parseInt(jTxtID.getText());
        boolean ok = ctrl.eliminarEmpleado(id);
        JOptionPane.showMessageDialog(this, ok 
            ? "Empleado eliminado con éxito" 
            : "Error al eliminar empleado");
        cargarTabla();
        limpiarCampos();
        
    }//GEN-LAST:event_jBtnELIMINARActionPerformed

    private void jTxtNOMBRESActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTxtNOMBRESActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTxtNOMBRESActionPerformed

    private void jTxtAPELLIDOSActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTxtAPELLIDOSActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTxtAPELLIDOSActionPerformed

    private void jTxtSUCURSALActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTxtSUCURSALActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTxtSUCURSALActionPerformed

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
            java.util.logging.Logger.getLogger(CRUD_Empleados.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(CRUD_Empleados.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(CRUD_Empleados.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(CRUD_Empleados.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new CRUD_Empleados().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jBtnELIMINAR;
    private javax.swing.JButton jBtnGUARDAR;
    private javax.swing.JButton jBtnMODIFICAR;
    private javax.swing.JButton jBtnNUEVO;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableEMPLEADOS;
    private javax.swing.JTextField jTxtAPELLIDOS;
    private javax.swing.JTextField jTxtCARGO;
    private javax.swing.JTextField jTxtDNI;
    private javax.swing.JTextField jTxtID;
    private javax.swing.JTextField jTxtNOMBRES;
    private javax.swing.JTextField jTxtSUCURSAL;
    private javax.swing.JTextField jTxtSUELDO;
    private javax.swing.JTextField jTxtTELEFONO;
    // End of variables declaration//GEN-END:variables
}
