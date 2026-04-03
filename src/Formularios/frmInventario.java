package Formularios;

import Clases.RegistroInventario;
import ClasesArrayList.ListaRI;
import Especial.ExportarExcel;
import Especial.IngresarLogin;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class frmInventario extends javax.swing.JFrame {

    DefaultTableModel modelo = new DefaultTableModel();
    ListaRI registroList = new ListaRI();
    private int filas;

    public frmInventario() {
        initComponents();
        setLocationRelativeTo(null);
        setTitle("Formulario Inventario");
        cabecera();
        cargarRegistros();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txtDescripcion = new javax.swing.JTextField();
        txtCodigo = new javax.swing.JTextField();
        cbxProducto = new javax.swing.JComboBox<>();
        txtPrecio = new javax.swing.JTextField();
        txtCantidad = new javax.swing.JTextField();
        btnActualizarReverva = new javax.swing.JButton();
        btnExportarExcel = new javax.swing.JButton();
        btnQuitarReservas = new javax.swing.JButton();
        btnGenerarReserva = new javax.swing.JButton();
        btnNuevo = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTablaInventario = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        btnRegresarPrincipal = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos a Guardar:"));

        txtDescripcion.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        txtDescripcion.setBorder(javax.swing.BorderFactory.createTitledBorder("Descripción:"));

        txtCodigo.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        txtCodigo.setBorder(javax.swing.BorderFactory.createTitledBorder("Código:"));

        cbxProducto.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        cbxProducto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SELECCIONAR:", "Sillas", "Mesas", "Mantelería", "Vajilla", "Cubiertos", "Decoraciones", "Luces", "Altavoces", "Microfonía", "Tarimas" }));
        cbxProducto.setBorder(javax.swing.BorderFactory.createTitledBorder("Producto:"));

        txtPrecio.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        txtPrecio.setBorder(javax.swing.BorderFactory.createTitledBorder("Precio:"));
        txtPrecio.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtPrecioKeyTyped(evt);
            }
        });

        txtCantidad.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        txtCantidad.setBorder(javax.swing.BorderFactory.createTitledBorder("Cantidad:"));
        txtCantidad.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCantidadKeyTyped(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cbxProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtDescripcion)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtPrecio, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cbxProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnActualizarReverva.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnActualizarReverva.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/actualizar48px.png"))); // NOI18N
        btnActualizarReverva.setText("ACTUALIZAR");
        btnActualizarReverva.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarRevervaActionPerformed(evt);
            }
        });

        btnExportarExcel.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnExportarExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/excel48px.png"))); // NOI18N
        btnExportarExcel.setText("EXPORTAR EXCEL");
        btnExportarExcel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportarExcelActionPerformed(evt);
            }
        });

        btnQuitarReservas.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnQuitarReservas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/quitar48px.png"))); // NOI18N
        btnQuitarReservas.setText("ELIMINAR");
        btnQuitarReservas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarReservasActionPerformed(evt);
            }
        });

        btnGenerarReserva.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnGenerarReserva.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/generarR48px.png"))); // NOI18N
        btnGenerarReserva.setText("AGREGAR ");
        btnGenerarReserva.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarReservaActionPerformed(evt);
            }
        });

        btnNuevo.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnNuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/nuevo48px.png"))); // NOI18N
        btnNuevo.setText("NUEVO");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Registro de Productos:"));

        tblTablaInventario.setModel(new javax.swing.table.DefaultTableModel(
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
        tblTablaInventario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblTablaInventarioMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblTablaInventario);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 887, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(101, 101, 101))
        );

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 48)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("SISTEMA DE INVENTARIO");

        btnRegresarPrincipal.setBackground(new java.awt.Color(255, 0, 51));
        btnRegresarPrincipal.setFont(new java.awt.Font("Dialog", 1, 36)); // NOI18N
        btnRegresarPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        btnRegresarPrincipal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cerrar48px.png"))); // NOI18N
        btnRegresarPrincipal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarPrincipalActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(169, 169, 169)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnRegresarPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnExportarExcel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 213, Short.MAX_VALUE)
                                    .addComponent(btnActualizarReverva, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnQuitarReservas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnNuevo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnGenerarReserva, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(btnRegresarPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnGenerarReserva, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnActualizarReverva, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnQuitarReservas, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnExportarExcel, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnActualizarRevervaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarRevervaActionPerformed
        int filaSeleccionada = tblTablaInventario.getSelectedRow();
        if (filaSeleccionada >= 0) {

            for (int i = 0; i < registroList.tamaño(); i++) {
                if (registroList.obtener(i).getCodigo().equalsIgnoreCase(getCodigo())) {
                    RegistroInventario in = registroList.obtener(i);

                    in.setCodigo(getCodigo());
                    in.setProducto(getProducto());
                    in.setDescripcion(getDescripcion());
                    in.setPrecio(getPrecio());
                    in.setCantidad(getCantidad());

                    modelo.setValueAt(getCodigo(), filas, 0);
                    modelo.setValueAt(getProducto(), filas, 1);
                    modelo.setValueAt(getDescripcion(), filas, 2);
                    modelo.setValueAt(getPrecio(), filas, 3);
                    modelo.setValueAt(getCantidad(), filas, 4);
                    modelo.setValueAt(in.calcularTotal(), filas, 5);

                    guardarRegistros();
                    JOptionPane.showMessageDialog(null, "Registro actualizado satisfactoriamente");
                    break;
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Por favor ingrese datos a la tabla", "ADVERTENCIA!!!", HEIGHT);
        }
    }//GEN-LAST:event_btnActualizarRevervaActionPerformed

    private void btnExportarExcelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarExcelActionPerformed
        try {
            ExportarExcel.exportarExcel(tblTablaInventario, "Sistema de Inventario");
            JOptionPane.showMessageDialog(null, "Formulario exportado a Excel exitosamente.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }//GEN-LAST:event_btnExportarExcelActionPerformed

    private void btnQuitarReservasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarReservasActionPerformed
        int filaSeleccionada = tblTablaInventario.getSelectedRow();
        if (filaSeleccionada >= 0) {
            RegistroInventario registro = registroList.obtener(filaSeleccionada);
            registroList.eliminar(registro);
            modelo.removeRow(filaSeleccionada);
            guardarRegistros();
            JOptionPane.showMessageDialog(null, "Registro eliminado satisfactoriamente");
        } else {
            JOptionPane.showMessageDialog(null, "SELECCIONES UNA FILA POR FAVOR", "ADVERTENCIA!!!", HEIGHT);
        }
    }//GEN-LAST:event_btnQuitarReservasActionPerformed

    private void btnGenerarReservaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarReservaActionPerformed
        if (verificarCampos().equals("")) {
            int msg = JOptionPane.showConfirmDialog(this, "Deseas Generar Reserva", "RESERVAR", JOptionPane.YES_NO_OPTION);
            if (msg == JOptionPane.YES_OPTION) {
                RegistroInventario inventario = new RegistroInventario(getCodigo(), getProducto(), getDescripcion(), getPrecio(), getCantidad());
                registroList.agregar(inventario);
                listar();
                guardarRegistros();
                JOptionPane.showMessageDialog(this, "Registro grabado satisfactoriamente");
                limpiar();
            }
        } else {
            JOptionPane.showMessageDialog(null, "Verifique campos en " + verificarCampos(), "ADVERTENCIA!!!", HEIGHT);
        }
        txtCodigo.requestFocus();
    }//GEN-LAST:event_btnGenerarReservaActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        limpiar();
        txtCodigo.requestFocus();
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnRegresarPrincipalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarPrincipalActionPerformed
        frmPrincipal principal = new frmPrincipal(IngresarLogin.nombreUsuario);
        principal.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnRegresarPrincipalActionPerformed

    private void tblTablaInventarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblTablaInventarioMouseClicked
        int filaSeleccionada = tblTablaInventario.getSelectedRow();
        txtCodigo.setText(tblTablaInventario.getValueAt(filaSeleccionada, 0).toString());
        cbxProducto.setSelectedItem(tblTablaInventario.getValueAt(filaSeleccionada, 1));
        txtDescripcion.setText(tblTablaInventario.getValueAt(filaSeleccionada, 2).toString());
        txtPrecio.setText(tblTablaInventario.getValueAt(filaSeleccionada, 3).toString());
        txtCantidad.setText(tblTablaInventario.getValueAt(filaSeleccionada, 4).toString());

        filas = filaSeleccionada;
    }//GEN-LAST:event_tblTablaInventarioMouseClicked

    private void txtPrecioKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPrecioKeyTyped
        int key = evt.getKeyChar();

        boolean numeros = key >= 48 && key <= 57;

        if (!numeros) {
            evt.consume();
        }
    }//GEN-LAST:event_txtPrecioKeyTyped

    private void txtCantidadKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCantidadKeyTyped
        int key = evt.getKeyChar();

        boolean numeros = key >= 48 && key <= 57;

        if (!numeros) {
            evt.consume();
        }
    }//GEN-LAST:event_txtCantidadKeyTyped

    public String verificarCampos() {
        if (getCodigo().equalsIgnoreCase("")) {
            return "Codigo";
        }
        if (getProducto().equalsIgnoreCase("")) {
            return "Producto";
        }
        if (getDescripcion().equalsIgnoreCase("")) {
            return "Descripcion";
        }
        if (getPrecio().toString().equalsIgnoreCase("") || getPrecio() <= 0) {
            return "Precio";
        }
        if (getCantidad().toString().equalsIgnoreCase("") || getCantidad() <= 0) {
            return "Cantidad";
        }
        return "";
    }

    void limpiar() {
        txtCodigo.setText("");
        cbxProducto.setSelectedIndex(0);
        txtDescripcion.setText("");
        txtPrecio.setText("");
        txtCantidad.setText("");
    }

    public void cabecera() {
        String cabecera[] = {"CODIGO", "PRODUCTO", "DESCRIPCION", "PRECIO UNITARIO", "CANTIDAD", "VALOR TOTAL"};
        String data[][] = {};
        modelo = new DefaultTableModel(data, cabecera);
        tblTablaInventario.setModel(modelo);
    }

    public String getCodigo() {
        return txtCodigo.getText();
    }

    public String getProducto() {
        return cbxProducto.getSelectedItem().toString();
    }

    public String getDescripcion() {
        return txtDescripcion.getText();
    }

    public Double getPrecio() {
        return Double.valueOf(txtPrecio.getText());
    }

    public Integer getCantidad() {
        return Integer.valueOf(txtCantidad.getText());
    }

    void listar() {
        modelo.setRowCount(0);
        for (int i = 0; i < registroList.tamaño(); i++) {
            Object vec[] = new Object[7];
            vec[0] = registroList.obtener(i).getCodigo();
            vec[1] = registroList.obtener(i).getProducto();
            vec[2] = registroList.obtener(i).getDescripcion();
            vec[3] = registroList.obtener(i).getPrecio();
            vec[4] = registroList.obtener(i).getCantidad();
            vec[5] = registroList.obtener(i).calcularTotal();
            modelo.addRow(vec);
        }
        tblTablaInventario.setModel(modelo);
    }

    private void guardarRegistros() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("registros_inventario.txt"))) {
            for (int i = 0; i < registroList.tamaño(); i++) {
                RegistroInventario rh = registroList.obtener(i);
                bw.write(rh.getCodigo() + ","
                        + rh.getProducto() + ","
                        + rh.getDescripcion() + ","
                        + rh.getPrecio() + ","
                        + rh.getCantidad() + ","
                        + rh.calcularTotal());
                bw.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar los registros: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarRegistros() {
        try (BufferedReader br = new BufferedReader(new FileReader("registros_inventario.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 6) {
                    RegistroInventario rh = new RegistroInventario(datos[0], datos[1], datos[2], Double.parseDouble(datos[3]), Integer.parseInt(datos[4]));
                    registroList.agregar(rh);
                }
            }
            listar(); // Actualizar la tabla después de cargar los registros
        } catch (IOException | NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar los registros: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizarReverva;
    private javax.swing.JButton btnExportarExcel;
    private javax.swing.JButton btnGenerarReserva;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnQuitarReservas;
    private javax.swing.JButton btnRegresarPrincipal;
    private javax.swing.JComboBox<String> cbxProducto;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblTablaInventario;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtDescripcion;
    private javax.swing.JTextField txtPrecio;
    // End of variables declaration//GEN-END:variables
}
