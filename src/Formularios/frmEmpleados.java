package Formularios;

import Clases.RegistroEmpleado;
import ClasesArrayList.ListaRE;
import Especial.ExportarExcel;
import Especial.IngresarLogin;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Calendar;
import java.util.GregorianCalendar;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class frmEmpleados extends javax.swing.JFrame {

    DefaultTableModel modelo = new DefaultTableModel();
    ListaRE registroList = new ListaRE();
    private int filas;
    Calendar fecha = new GregorianCalendar();

    public frmEmpleados() {
        initComponents();
        this.setLocationRelativeTo(null);
        setTitle("FORMULARIO EMPLEADO");
        cabeceras();
        this.setResizable(false);
        jcalendar.setCalendar(fecha);
        cargarRegistros();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Turno = new javax.swing.ButtonGroup();
        jPanel3 = new javax.swing.JPanel();
        txtID = new javax.swing.JTextField();
        txtApellido = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        cbxCargo = new javax.swing.JComboBox<>();
        cbxFechaSalida = new javax.swing.JComboBox<>();
        cbxFechaEntrada = new javax.swing.JComboBox<>();
        jPanel1 = new javax.swing.JPanel();
        rdbTurnoMañana = new javax.swing.JRadioButton();
        rdbTurnoNoche = new javax.swing.JRadioButton();
        btnRegistrar = new javax.swing.JButton();
        btnNuevo = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnQuitar = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblTablaRegistro = new javax.swing.JTable();
        jcalendar = new com.toedter.calendar.JDateChooser();
        btnExportarExcel = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        btnRegresarPrincipal = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del Empleado:"));

        txtID.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        txtID.setBorder(javax.swing.BorderFactory.createTitledBorder("ID:"));
        txtID.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtIDKeyTyped(evt);
            }
        });

        txtApellido.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        txtApellido.setBorder(javax.swing.BorderFactory.createTitledBorder("Apellido:"));
        txtApellido.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtApellidoKeyTyped(evt);
            }
        });

        txtNombre.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        txtNombre.setBorder(javax.swing.BorderFactory.createTitledBorder("Nombre:"));
        txtNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreActionPerformed(evt);
            }
        });
        txtNombre.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtNombreKeyTyped(evt);
            }
        });

        cbxCargo.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        cbxCargo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "----SELECCIONAR----", "GERENTE", "ASISTENTE", "SUPERVISOR", "OPERADOR", "RECEPCIONNISTA" }));
        cbxCargo.setBorder(javax.swing.BorderFactory.createTitledBorder("Cargo:"));

        cbxFechaSalida.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        cbxFechaSalida.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SELECCIONAR:", "01:00:00am", "02:00:00am", "03:00:00am", "04:00:00am", "05:00:00am", "06:00:00am", "07:00:00am", "08:00:00am", "09:00:00am", "10:00:00am", "11:00:00am", "12:00:00pm", "13:00:00pm", "14:00:00pm", "15:00:00pm", "16:00:00pm", "17:00:00pm", "18:00:00pm", "19:00:00pm", "20:00:00pm", "21:00:00pm", "22:00:00pm", "23:00:00pm", "24:00:00am" }));
        cbxFechaSalida.setBorder(javax.swing.BorderFactory.createTitledBorder("Hora Salida:"));

        cbxFechaEntrada.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        cbxFechaEntrada.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "SELECCIONAR:", "01:00:00am", "02:00:00am", "03:00:00am", "04:00:00am", "05:00:00am", "06:00:00am", "07:00:00am", "08:00:00am", "09:00:00am", "10:00:00am", "11:00:00am", "12:00:00pm", "13:00:00pm", "14:00:00pm", "15:00:00pm", "16:00:00pm", "17:00:00pm", "18:00:00pm", "19:00:00pm", "20:00:00pm", "21:00:00pm", "22:00:00pm", "23:00:00pm", "24:00:00am" }));
        cbxFechaEntrada.setBorder(javax.swing.BorderFactory.createTitledBorder("Hora Entrada:"));

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Turno:"));

        Turno.add(rdbTurnoMañana);
        rdbTurnoMañana.setText("Turno Mañana");

        Turno.add(rdbTurnoNoche);
        rdbTurnoNoche.setText("Turno Noche");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(rdbTurnoMañana)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(rdbTurnoNoche)
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rdbTurnoMañana)
                    .addComponent(rdbTurnoNoche))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtNombre))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(cbxFechaEntrada, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(cbxFechaSalida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbxCargo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtID, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(cbxFechaSalida, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cbxFechaEntrada, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cbxCargo, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnRegistrar.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnRegistrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/generarR48px.png"))); // NOI18N
        btnRegistrar.setText("REGISTRAR EMPLEADO");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        btnNuevo.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnNuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/nuevo48px.png"))); // NOI18N
        btnNuevo.setText("NUEVO REGISTRO");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });

        btnActualizar.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnActualizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/actualizar48px.png"))); // NOI18N
        btnActualizar.setText("ACTUALIZAR REGISTRO");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        btnQuitar.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnQuitar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/quitar48px.png"))); // NOI18N
        btnQuitar.setText("QUITAR REGISTRO");
        btnQuitar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarActionPerformed(evt);
            }
        });

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder("Registro de Datos:"));

        tblTablaRegistro.setModel(new javax.swing.table.DefaultTableModel(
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
        tblTablaRegistro.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblTablaRegistroMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblTablaRegistro);
        if (tblTablaRegistro.getColumnModel().getColumnCount() > 0) {
            tblTablaRegistro.getColumnModel().getColumn(0).setPreferredWidth(10);
        }

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 1213, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 6, Short.MAX_VALUE))
        );

        jcalendar.setBorder(javax.swing.BorderFactory.createTitledBorder("Fecha:"));
        jcalendar.setDateFormatString("yyyy/MM/dd HH:mm:ss");
        jcalendar.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N

        btnExportarExcel.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnExportarExcel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/excel48px.png"))); // NOI18N
        btnExportarExcel.setText("EXPORTAR EXCEL");
        btnExportarExcel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportarExcelActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 48)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("SISTEMA DE REGISTRO");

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
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnQuitar, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jcalendar, javax.swing.GroupLayout.PREFERRED_SIZE, 282, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnRegresarPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 0, Short.MAX_VALUE))
                                    .addComponent(btnExportarExcel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(layout.createSequentialGroup()
                .addGap(323, 323, 323)
                .addComponent(jLabel3)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jcalendar, javax.swing.GroupLayout.PREFERRED_SIZE, 81, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(btnRegresarPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                        .addComponent(btnExportarExcel, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnQuitar, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        if (verificarCampos().equals("")) {
            int msg = JOptionPane.showConfirmDialog(this, "Deseas Generar Reserva", "RESERVAR", JOptionPane.YES_NO_OPTION);
            if (msg == JOptionPane.YES_OPTION) {
                RegistroEmpleado registro = new RegistroEmpleado(getID(), getApellido(), getNombre(), getTurno(), getCargo(), getFechaEntrada(), getFechaSalida());
                registroList.agregar(registro);
                guardarRegistros();
                listar();
                JOptionPane.showMessageDialog(this, "Registro grabado satisfactoriamente");
                limpiar();

            }
        } else {
            JOptionPane.showMessageDialog(null, "Verifique campos en " + verificarCampos(), "ADVERTENCIA!!!", HEIGHT);
        }
        txtApellido.requestFocus();
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        limpiar();
        txtApellido.requestFocus();
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        int filaSeleccionada = tblTablaRegistro.getSelectedRow();

        if (filaSeleccionada >= 0) {
            String id = tblTablaRegistro.getValueAt(filaSeleccionada, 0).toString();
            
            for (int i = 0; i < registroList.tamaño(); i++) {
                if (registroList.obtener(i).getId().equalsIgnoreCase(id)) {
                    RegistroEmpleado re = registroList.obtener(i);

                    re.setId(getID());
                    re.setApellido(getApellido());
                    re.setNombre(getNombre());
                    re.setCargo(getCargo());
                    re.setTurno(getTurno());
                    re.setFechaEntrada(getFechaEntrada());
                    re.setFechaSalida(getFechaSalida());

                    // Actualiza los valores en la tabla
                    modelo.setValueAt(getID(), filas, 0);
                    modelo.setValueAt(getApellido(), filas, 1);
                    modelo.setValueAt(getNombre(), filas, 2);
                    modelo.setValueAt(getTurno(), filas, 3);
                    modelo.setValueAt(getCargo(), filas, 4);
                    modelo.setValueAt(getFechaEntrada(), filas, 5);
                    modelo.setValueAt(getFechaSalida(), filas, 6);
                    modelo.setValueAt(re.calcularHorasExtras(), filas, 7);
                    modelo.setValueAt(re.calcularHorasTotales(), filas, 8);

                    guardarRegistros();
                    JOptionPane.showMessageDialog(null, "Registro actualizado satisfactoriamente");
                    break;
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Por favor ingrese datos a la tabla", "ADVERTENCIA!!!", HEIGHT);
        }
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnQuitarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarActionPerformed
        int filaSeleccionada = tblTablaRegistro.getSelectedRow();
        if (filaSeleccionada >= 0) {
            RegistroEmpleado registro = registroList.obtener(filaSeleccionada);
            registroList.eliminar(registro);
            modelo.removeRow(filaSeleccionada);

            guardarRegistros();
            JOptionPane.showMessageDialog(null, "Registro eliminado satisfactoriamente");
        } else {
            JOptionPane.showMessageDialog(null, "SELECCIONES UNA FILA POR FAVOR", "ADVERTENCIA!!!", HEIGHT);
        }
    }//GEN-LAST:event_btnQuitarActionPerformed

    private void tblTablaRegistroMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblTablaRegistroMouseClicked
        int filaSeleccionada = tblTablaRegistro.getSelectedRow();
        txtID.setText(tblTablaRegistro.getValueAt(filaSeleccionada, 0).toString());
        txtApellido.setText(tblTablaRegistro.getValueAt(filaSeleccionada, 1).toString());
        txtNombre.setText(tblTablaRegistro.getValueAt(filaSeleccionada, 2).toString());
        String turno = tblTablaRegistro.getValueAt(filaSeleccionada, 3).toString();

        cbxCargo.setSelectedItem(tblTablaRegistro.getValueAt(filaSeleccionada, 4).toString());
        cbxFechaEntrada.setSelectedItem(tblTablaRegistro.getValueAt(filaSeleccionada, 5).toString());
        cbxFechaSalida.setSelectedItem(tblTablaRegistro.getValueAt(filaSeleccionada, 6).toString());
        if (turno.equalsIgnoreCase("Turno Mañana")) {
            rdbTurnoMañana.setSelected(true);
        } else if (turno.equalsIgnoreCase("Turno Noche")) {
            rdbTurnoNoche.setSelected(true);
        }
        filas = filaSeleccionada;
    }//GEN-LAST:event_tblTablaRegistroMouseClicked

    private void txtApellidoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtApellidoKeyTyped
        int key = evt.getKeyChar();

        boolean mayuscula = key >= 65 && key <= 90;
        boolean minuscula = key >= 97 && key <= 122;
        boolean letra = key == 'Ñ' || key == 'ñ';
        boolean espacio = key == 32;
        if (!(minuscula || mayuscula || espacio || letra)) {
            evt.consume();
        }
    }//GEN-LAST:event_txtApellidoKeyTyped

    private void txtNombreKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNombreKeyTyped
        int key = evt.getKeyChar();

        boolean mayuscula = key >= 65 && key <= 90;
        boolean minuscula = key >= 97 && key <= 122;
        boolean letra = key == 'Ñ' || key == 'ñ';
        boolean espacio = key == 32;
        if (!(minuscula || mayuscula || espacio || letra)) {
            evt.consume();
        }
    }//GEN-LAST:event_txtNombreKeyTyped

    private void txtIDKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtIDKeyTyped
        int key = evt.getKeyChar();

        boolean numeros = key >= 48 && key <= 57;

        if (!numeros) {
            evt.consume();
        }
    }//GEN-LAST:event_txtIDKeyTyped

    private void txtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreActionPerformed

    private void btnExportarExcelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportarExcelActionPerformed

        try {
            ExportarExcel.exportarExcel(tblTablaRegistro,"Sistema de Registro");
            JOptionPane.showMessageDialog(null, "Formulario exportado a Excel exitosamente.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }//GEN-LAST:event_btnExportarExcelActionPerformed

    private void btnRegresarPrincipalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarPrincipalActionPerformed
        frmPrincipal principal = new frmPrincipal(IngresarLogin.nombreUsuario);
        principal.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnRegresarPrincipalActionPerformed

    final void cabeceras() {
        String cabecera[] = {"ID", "APELLIDO", "NOMBRE", "TURNO", "CARGO", "ENTRADA", "SALIDA", "HORAS EXTRAS", "HORAS TOTALES"};
        String data[][] = {};
        modelo = new DefaultTableModel(data, cabecera);
        tblTablaRegistro.setModel(modelo);
    }

    void limpiar() {
        txtID.setText("");
        txtApellido.setText("");
        txtNombre.setText("");
        Turno.clearSelection();
        cbxCargo.setSelectedIndex(0);
        cbxFechaEntrada.setSelectedIndex(0);
        cbxFechaSalida.setSelectedIndex(0);
    }

    public String verificarCampos() {
        if (getID().equalsIgnoreCase("")) {
            return "ID";
        }
        if (getApellido().equalsIgnoreCase("")) {
            return "Apellido";
        }
        if (getNombre().equalsIgnoreCase("")) {
            return "Nombre";
        }
        if (getCargo().equalsIgnoreCase("") || getCargo().equalsIgnoreCase("-----SELECCIONAR-----")) {
            return "Cargo";
        }
        if (getFechaEntrada().equalsIgnoreCase("") || getCargo().equalsIgnoreCase("SELECCIONAR:")) {
            return "Fecha Entrada";
        }
        if (getFechaSalida().equalsIgnoreCase("") || getCargo().equalsIgnoreCase("SELECCIONAR:")) {
            return "Fecha Salida";
        }
        if (getTurno().equalsIgnoreCase("")) {
            return "Turno";
        }
        return "";
    }

    public String getID() {
        return txtID.getText();
    }

    public String getFechaEntrada() {
        return cbxFechaEntrada.getSelectedItem().toString();
    }

    public String getFechaSalida() {
        return cbxFechaSalida.getSelectedItem().toString();
    }

    public String getNombre() {
        return txtNombre.getText();
    }

    public String getApellido() {
        return txtApellido.getText();
    }

    public String getCargo() {
        return cbxCargo.getSelectedItem().toString();
    }

    public String getFecha() {
        return "";
    }

    public String getTurno() {
        if (rdbTurnoMañana.isSelected()) {
            return "Turno Mañana";
        }
        if (rdbTurnoNoche.isSelected()) {
            return "Turno Noche";
        }
        return "";
    }

    void listar() {
        modelo.setRowCount(0);
        for (int i = 0; i < registroList.tamaño(); i++) {
            Object vec[] = new Object[9];
            vec[0] = registroList.obtener(i).getId();
            vec[1] = registroList.obtener(i).getApellido();
            vec[2] = registroList.obtener(i).getNombre();
            vec[3] = registroList.obtener(i).getTurno();
            vec[4] = registroList.obtener(i).getCargo();
            vec[5] = registroList.obtener(i).getFechaEntrada();
            vec[6] = registroList.obtener(i).getFechaSalida();
            vec[7] = registroList.obtener(i).calcularHorasExtras();
            vec[8] = registroList.obtener(i).calcularHorasTotales();
            modelo.addRow(vec);
        }
        tblTablaRegistro.setModel(modelo);
    }

    private void guardarRegistros() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("registros_empleados.txt"))) {
            for (int i = 0; i < registroList.tamaño(); i++) {
                RegistroEmpleado rh = registroList.obtener(i);
                bw.write(rh.getId() + ","
                        + rh.getApellido() + ","
                        + rh.getNombre() + ","
                        + rh.getTurno() + ","
                        + rh.getCargo() + ","
                        + rh.getFechaEntrada() + ","
                        + rh.getFechaSalida() + ","
                        + rh.calcularHorasExtras() + ","
                        + rh.calcularHorasTotales());
                bw.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar los registros: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarRegistros() {
        try (BufferedReader br = new BufferedReader(new FileReader("registros_empleados.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 9) {
                    RegistroEmpleado rh = new RegistroEmpleado(datos[0], datos[1], datos[2], datos[3], datos[4], datos[5], datos[6]);
                    registroList.agregar(rh);
                }
            }
            listar(); 
        } catch (IOException | NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar los registros: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup Turno;
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnExportarExcel;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnQuitar;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnRegresarPrincipal;
    private javax.swing.JComboBox<String> cbxCargo;
    private javax.swing.JComboBox<String> cbxFechaEntrada;
    private javax.swing.JComboBox<String> cbxFechaSalida;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private com.toedter.calendar.JDateChooser jcalendar;
    private javax.swing.JRadioButton rdbTurnoMañana;
    private javax.swing.JRadioButton rdbTurnoNoche;
    private javax.swing.JTable tblTablaRegistro;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtID;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
