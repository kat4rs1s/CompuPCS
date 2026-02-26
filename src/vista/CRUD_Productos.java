
package vista;

import controlador.ProductoController;
import java.awt.Font;
import java.util.List;
import modelo.Producto;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;


/**
 *
 * @author Franklin
 */
public class CRUD_Productos extends javax.swing.JInternalFrame {
    
    private final ProductoController ctrl = new ProductoController();

    /**
     * Creates new form CRUD_Productos
     */
    public CRUD_Productos() {
        initComponents();
        
        // Propiedades del JInternalFrame
        setClosable(true);     // Permite cerrar
        setIconifiable(true);  // Permite minimizar
        setMaximizable(true);  // Permite maximizar
        setResizable(true);    // Permite redimensionar
        setTitle("Gestión de Productos");
                
        //Desactivar la edicion de celdas
        jTablePRODUCTOS.setDefaultEditor(Object.class, null);                      
        
        cargarTabla();
        // Desactivo el text fiel que tiene el ID
        jTxtID.setEnabled(false);               
    }
    
    // 1) Registrar click en la tabla 
    private void cargarTabla() {        
        List<Producto> lista = ctrl.listarProductos();        
        DefaultTableModel modelo = new DefaultTableModel(                   
                new Object[]{"ID","CATEGORÍA","PRODUCTO","MARCA","UNIDAD","CANTIDAD","PRECIO"}, 0);        
        for (Producto p : lista) {            
            modelo.addRow(new Object[]{                
                p.getID_Producto(),
                p.getCategoria(),
                p.getNombre(),
                p.getMarca(),
                p.getUnidad(),
                p.getCantidad(),
                p.getPrecio()           
            });        
        }        
        jTablePRODUCTOS.setModel(modelo);
                
        // Para que no se pueda mover las columnas en el formulario
        jTablePRODUCTOS.getTableHeader().setReorderingAllowed(false);
        // Ajuste de anchos de columna
        configurarColumnasTabla();
        alinearColumnasDerecha(5, 6); // Índices de "Cantidad" y "Precio"
        centrarEncabezadoTabla();
    }
    
    private void centrarEncabezadoTabla() {        
        javax.swing.table.JTableHeader header = jTablePRODUCTOS.getTableHeader();
        javax.swing.table.DefaultTableCellRenderer renderer = 
        (javax.swing.table.DefaultTableCellRenderer) header.getDefaultRenderer();
        renderer.setHorizontalAlignment(javax.swing.JLabel.CENTER);
        header.repaint();
    }
    
    private void configurarColumnasTabla() {
        jTablePRODUCTOS.setAutoResizeMode(jTablePRODUCTOS.AUTO_RESIZE_OFF);
        // Para cambiar el tamaño de los encabezado de las tablas
        jTablePRODUCTOS.getTableHeader().setFont(new Font("segoe UI", Font.BOLD, 15));
        
        jTablePRODUCTOS.setRowHeight(25); // Agrandar las celdas
        jTablePRODUCTOS.getColumnModel().getColumn(0).setPreferredWidth(60);  // ID
        jTablePRODUCTOS.getColumnModel().getColumn(1).setPreferredWidth(230); // Categoria
        jTablePRODUCTOS.getColumnModel().getColumn(2).setPreferredWidth(377); // Producto
        jTablePRODUCTOS.getColumnModel().getColumn(3).setPreferredWidth(130); // Marca
        jTablePRODUCTOS.getColumnModel().getColumn(4).setPreferredWidth(100);  // Unidad
        jTablePRODUCTOS.getColumnModel().getColumn(5).setPreferredWidth(100);  // Cantidad
        jTablePRODUCTOS.getColumnModel().getColumn(6).setPreferredWidth(100);  // Precio
    }
    
    private void alinearColumnasDerecha(int... columnas) {
        javax.swing.table.DefaultTableCellRenderer derecha = new javax.swing.table.DefaultTableCellRenderer();
        derecha.setHorizontalAlignment(javax.swing.JLabel.RIGHT);

        for (int col : columnas) {
        jTablePRODUCTOS.getColumnModel().getColumn(col).setCellRenderer(derecha);
        }
    }
    
    
    // 2) Método que carga los campos del registro seleccionado
    private void cargarDatosSeleccionados() {
        DefaultTableModel model = (DefaultTableModel) jTablePRODUCTOS.getModel();
        int fila = jTablePRODUCTOS.getSelectedRow();
        if (fila >= 0) {
        jTxtID.setText(model.getValueAt(fila, 0).toString());
        jTxtCATEGORIA.setText(model.getValueAt(fila, 1).toString());
        jTxtNOMBRE.setText(model.getValueAt(fila, 2).toString());
        jTxtMARCA.setText(model.getValueAt(fila, 3).toString());
        jTxtUNIDAD.setText(model.getValueAt(fila, 4).toString());
        jTxtCANTIDAD.setText(model.getValueAt(fila, 5).toString());
        jTxtPRECIO.setText(model.getValueAt(fila, 6).toString());
        }
    }
    
    // 3) Limpia todos los campos (para “Nuevo”)
    private void limpiarCampos() {
        jTxtID.setText("");
        jTxtCATEGORIA.setText("");
        jTxtNOMBRE.setText("");
        jTxtMARCA.setText("");
        jTxtUNIDAD.setText("");
        jTxtCANTIDAD.setText("");
        jTxtPRECIO.setText("");
        jTxtCATEGORIA.requestFocus();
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
        jTxtCATEGORIA = new javax.swing.JTextField();
        jTxtNOMBRE = new javax.swing.JTextField();
        jTxtMARCA = new javax.swing.JTextField();
        jTxtUNIDAD = new javax.swing.JTextField();
        jTxtCANTIDAD = new javax.swing.JTextField();
        jTxtPRECIO = new javax.swing.JTextField();
        jBtnNUEVO = new javax.swing.JButton();
        jBtnGUARDAR = new javax.swing.JButton();
        jBtnMODIFICAR = new javax.swing.JButton();
        jBtnELIMINAR = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTablePRODUCTOS = new javax.swing.JTable();

        setClosable(true);
        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setIconifiable(true);

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Datos Productos", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 0, 18))); // NOI18N

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel1.setText("ID:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel2.setText("Categoria:");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel3.setText("Nombre:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel4.setText("Marca:");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel5.setText("Unidad:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel6.setText("Cantidad:");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jLabel7.setText("Precio:");

        jTxtID.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N

        jTxtCATEGORIA.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jTxtCATEGORIA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTxtCATEGORIAActionPerformed(evt);
            }
        });

        jTxtNOMBRE.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jTxtNOMBRE.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTxtNOMBREActionPerformed(evt);
            }
        });

        jTxtMARCA.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N

        jTxtUNIDAD.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N

        jTxtCANTIDAD.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N

        jTxtPRECIO.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jTxtPRECIO.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTxtPRECIOActionPerformed(evt);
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

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTxtCATEGORIA, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 306, Short.MAX_VALUE)
                            .addComponent(jTxtMARCA, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jTxtPRECIO, javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jTxtUNIDAD)
                            .addComponent(jTxtCANTIDAD)
                            .addComponent(jTxtID)
                            .addComponent(jTxtNOMBRE)))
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
                .addGap(15, 15, 15)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTxtID, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTxtCATEGORIA, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addGap(21, 21, 21)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTxtNOMBRE, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTxtMARCA, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jTxtUNIDAD, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(jTxtCANTIDAD, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jTxtPRECIO, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jBtnNUEVO, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jBtnGUARDAR, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jBtnMODIFICAR, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jBtnELIMINAR, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jTablePRODUCTOS.setFont(new java.awt.Font("Segoe UI", 0, 15)); // NOI18N
        jTablePRODUCTOS.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jTablePRODUCTOS.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTablePRODUCTOSMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTablePRODUCTOS);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 532, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 718, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTablePRODUCTOSMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTablePRODUCTOSMouseClicked
       cargarDatosSeleccionados();
    }//GEN-LAST:event_jTablePRODUCTOSMouseClicked

    private void jBtnELIMINARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnELIMINARActionPerformed
        int id = Integer.parseInt(jTxtID.getText());
        boolean ok = ctrl.eliminarProducto(id);
        JOptionPane.showMessageDialog(this, ok
            ? "Producto eliminado con éxito"
            : "Error al eliminar producto");
        cargarTabla();
        limpiarCampos();

    }//GEN-LAST:event_jBtnELIMINARActionPerformed

    private void jBtnMODIFICARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnMODIFICARActionPerformed
        Producto p = new Producto();
        p.setID_Producto(Integer.parseInt(jTxtID.getText()));
        p.setCategoria(jTxtCATEGORIA.getText());
        p.setNombre(jTxtNOMBRE.getText());
        p.setMarca(jTxtMARCA.getText());
        p.setUnidad(jTxtUNIDAD.getText());
        p.setCantidad(Double.parseDouble(jTxtCANTIDAD.getText()));
        p.setPrecio(Double.parseDouble(jTxtPRECIO.getText()));

        boolean ok = ctrl.actualizarProducto(p);
        JOptionPane.showMessageDialog(this, ok
            ? "Producto modificado con éxito"
            : "Error al modificar producto");
        cargarTabla();
        limpiarCampos();
    }//GEN-LAST:event_jBtnMODIFICARActionPerformed

    private void jBtnGUARDARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnGUARDARActionPerformed
        Producto p = new Producto();
        p.setCategoria(jTxtCATEGORIA.getText());
        p.setNombre(jTxtNOMBRE.getText());
        p.setMarca(jTxtMARCA.getText());
        p.setUnidad(jTxtUNIDAD.getText());
        p.setCantidad(Double.parseDouble(jTxtCANTIDAD.getText()));
        p.setPrecio(Double.parseDouble(jTxtPRECIO.getText()));

        boolean ok = ctrl.crearProducto(p);
        JOptionPane.showMessageDialog(this, ok
            ? "Producto guardado con éxito"
            : "Error al guardar producto");
        cargarTabla();
        limpiarCampos();
    }//GEN-LAST:event_jBtnGUARDARActionPerformed

    private void jBtnNUEVOActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jBtnNUEVOActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_jBtnNUEVOActionPerformed

    private void jTxtPRECIOActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTxtPRECIOActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTxtPRECIOActionPerformed

    private void jTxtNOMBREActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTxtNOMBREActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTxtNOMBREActionPerformed

    private void jTxtCATEGORIAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTxtCATEGORIAActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTxtCATEGORIAActionPerformed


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
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTablePRODUCTOS;
    private javax.swing.JTextField jTxtCANTIDAD;
    private javax.swing.JTextField jTxtCATEGORIA;
    private javax.swing.JTextField jTxtID;
    private javax.swing.JTextField jTxtMARCA;
    private javax.swing.JTextField jTxtNOMBRE;
    private javax.swing.JTextField jTxtPRECIO;
    private javax.swing.JTextField jTxtUNIDAD;
    // End of variables declaration//GEN-END:variables
}
