package Formularios;

import ClasesArrayList.ListaRH;
import Especial.ExportarExcel;
import Clases.RegistroHotel;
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

public class frmHotel extends javax.swing.JFrame {

    DefaultTableModel modelo = new DefaultTableModel();
    ListaRH registroList = new ListaRH();

    private int filas;
    Calendar fecha = new GregorianCalendar();

    public static void main(String[] args) {
        // Usamos invokeLater para asegurar que la creación de la GUI se realice en el hilo de eventos de Swing
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new frmHotel().setVisible(true);
            }
        });
    }

    public frmHotel() {
        initComponents();
        this.setLocationRelativeTo(null);
        this.setTitle("FORMULARIO HOTEL");
        cabeceras();
        cabeceraTarifa();
        jCalendar.setCalendar(fecha);
        this.setResizable(false);
        cargarRegistros();
    }

    final void cabeceras() {
        String cabecera[] = {"APELLIDO", "NOMBRE", "DNI", "TIPO DE ESTANCIA", "DIAS", "TIPO DE PAGO", "TOTAL"};
        String data[][] = {};
        modelo = new DefaultTableModel(data, cabecera);
        tblTablaRegistroCliente.setModel(modelo);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        TipoPago = new javax.swing.ButtonGroup();
        jPanel2 = new javax.swing.JPanel();
        txtNombre = new javax.swing.JTextField();
        txtDni = new javax.swing.JTextField();
        txtApellido = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        cbxEstancia = new javax.swing.JComboBox<>();
        txtDia = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        rdbEfectivo = new javax.swing.JRadioButton();
        rdbTarjeta = new javax.swing.JRadioButton();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        jtblTarifaas = new javax.swing.JTable();
        btnNuevo = new javax.swing.JButton();
        btnGenerarReserva = new javax.swing.JButton();
        jCalendar = new com.toedter.calendar.JDateChooser();
        btnRegresarPrincipal = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        tblTablaRegistroCliente = new javax.swing.JTable();
        jPanel7 = new javax.swing.JPanel();
        btnGenerarVoucher = new javax.swing.JButton();
        btnActualizarReverva = new javax.swing.JButton();
        btnExportarExcel = new javax.swing.JButton();
        btnQuitarReservas = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del Cliente:"));

        txtNombre.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        txtNombre.setBorder(javax.swing.BorderFactory.createTitledBorder("Nombre:"));
        txtNombre.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtNombreKeyTyped(evt);
            }
        });

        txtDni.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        txtDni.setBorder(javax.swing.BorderFactory.createTitledBorder("DNI:"));
        txtDni.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtDniKeyTyped(evt);
            }
        });

        txtApellido.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        txtApellido.setBorder(javax.swing.BorderFactory.createTitledBorder("Apellido:"));
        txtApellido.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtApellidoKeyTyped(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(12, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDni, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos del Hotel:"));

        cbxEstancia.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        cbxEstancia.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "-----SELECCIONAR-----", "Económica", "Estándar", "Confort", "Superior", "De Lujo", "Suite Junior", "Suite Ejecutiva", "Suite Presidencial", "Clásica", "Moderna", "Elegante", "Temática" }));
        cbxEstancia.setBorder(javax.swing.BorderFactory.createTitledBorder("Tipo de Estancia:"));

        txtDia.setFont(new java.awt.Font("Dialog", 0, 18)); // NOI18N
        txtDia.setBorder(javax.swing.BorderFactory.createTitledBorder("Dias:"));
        txtDia.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtDiaKeyTyped(evt);
            }
        });

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Descuentos:"));

        jLabel1.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel1.setText("5%        +  2 Días ");

        jLabel2.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel2.setText("10%      +  4 Días");

        jLabel4.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel4.setText("15%      +  8 Días");

        jLabel5.setFont(new java.awt.Font("Dialog", 1, 18)); // NOI18N
        jLabel5.setText("20%      +10 Días");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(jLabel2)
                    .addComponent(jLabel1)
                    .addComponent(jLabel4))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder("Tipo de Pago:"));

        TipoPago.add(rdbEfectivo);
        rdbEfectivo.setText("EFECTIVO");
        rdbEfectivo.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        TipoPago.add(rdbTarjeta);
        rdbTarjeta.setText("TARJETA");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(rdbEfectivo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(rdbTarjeta, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(rdbEfectivo)
                .addComponent(rdbTarjeta))
        );

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder("Tarifas de Habitaciones:"));

        jtblTarifaas.setFont(new java.awt.Font("Dialog", 0, 14)); // NOI18N
        jtblTarifaas.setModel(new javax.swing.table.DefaultTableModel(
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
        jtblTarifaas.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jtblTarifaas.setEnabled(false);
        jScrollPane3.setViewportView(jtblTarifaas);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 384, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cbxEstancia, 0, 243, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtDia))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel5, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(txtDia, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(cbxEstancia, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 26, Short.MAX_VALUE)))
                .addContainerGap())
        );

        btnNuevo.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnNuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/nuevo48px.png"))); // NOI18N
        btnNuevo.setText("NUEVA RESERVA");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });

        btnGenerarReserva.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnGenerarReserva.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/generarR48px.png"))); // NOI18N
        btnGenerarReserva.setText("GENERAR RESERVA");
        btnGenerarReserva.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarReservaActionPerformed(evt);
            }
        });

        jCalendar.setBorder(javax.swing.BorderFactory.createTitledBorder("Fecha:"));
        jCalendar.setDateFormatString("yyyy/MM/dd HH:mm:ss");
        jCalendar.setFont(new java.awt.Font("Dialog", 1, 24)); // NOI18N

        btnRegresarPrincipal.setBackground(new java.awt.Color(255, 0, 51));
        btnRegresarPrincipal.setFont(new java.awt.Font("Dialog", 1, 36)); // NOI18N
        btnRegresarPrincipal.setForeground(new java.awt.Color(255, 255, 255));
        btnRegresarPrincipal.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cerrar48px.png"))); // NOI18N
        btnRegresarPrincipal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegresarPrincipalActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 48)); // NOI18N
        jLabel3.setText("SISTEMA DE RESERVACIONES");

        tblTablaRegistroCliente.setModel(new javax.swing.table.DefaultTableModel(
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
        tblTablaRegistroCliente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblTablaRegistroClienteMouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(tblTablaRegistroCliente);

        btnGenerarVoucher.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnGenerarVoucher.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/generar48px.png"))); // NOI18N
        btnGenerarVoucher.setText("GENERAR VOUCHER");
        btnGenerarVoucher.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarVoucherActionPerformed(evt);
            }
        });

        btnActualizarReverva.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnActualizarReverva.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/actualizar48px.png"))); // NOI18N
        btnActualizarReverva.setText("ACTUALIZAR RESERVA");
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
        btnQuitarReservas.setText("QUITAR RESERVA");
        btnQuitarReservas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQuitarReservasActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnActualizarReverva, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnGenerarVoucher, javax.swing.GroupLayout.PREFERRED_SIZE, 232, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnExportarExcel, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnQuitarReservas, javax.swing.GroupLayout.PREFERRED_SIZE, 226, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnActualizarReverva, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnGenerarVoucher, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnExportarExcel, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnQuitarReservas, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jCalendar, javax.swing.GroupLayout.PREFERRED_SIZE, 302, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnRegresarPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnGenerarReserva, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnNuevo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane4)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(19, 19, 19)
                                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel3)
                .addGap(198, 198, 198))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(btnRegresarPrincipal, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jCalendar, javax.swing.GroupLayout.PREFERRED_SIZE, 85, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(btnGenerarReserva, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(16, 16, 16))
        );

        setSize(new java.awt.Dimension(1128, 702));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnGenerarReservaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarReservaActionPerformed
        if (verificarDatos().equals("")) {
            int msg = JOptionPane.showConfirmDialog(this, "Deseas Generar Reserva", "RESERVAR", JOptionPane.YES_NO_OPTION);
            if (msg == JOptionPane.YES_OPTION) {
                RegistroHotel registro = new RegistroHotel(getApellido(), getNombre(), getDNI(), getTipoEstancia(), getDias(), getTipoPago());
                registroList.agregar(registro);
                listar();
                guardarRegistros();
                JOptionPane.showMessageDialog(this, "Registro grabado satisfactoriamente");
                limpiar();
            }
        } else {
            JOptionPane.showMessageDialog(null, "Verifique campos en " + verificarDatos(), "ADVERTENCIA!!!", HEIGHT);
        }
        txtApellido.requestFocus();
    }//GEN-LAST:event_btnGenerarReservaActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        limpiar();
        txtApellido.requestFocus();
    }//GEN-LAST:event_btnNuevoActionPerformed


    private void txtApellidoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtApellidoKeyTyped
        int key = evt.getKeyChar();
        //true -  false
        //ABC
        //5156++´{*/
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

    private void txtDniKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDniKeyTyped
        int key = evt.getKeyChar();

        boolean numeros = key >= 48 && key <= 57;

        if (!numeros) {
            evt.consume();
        }
        if (getDNI().length() >= 8) {
            evt.consume();
        }
    }//GEN-LAST:event_txtDniKeyTyped

    private void txtDiaKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDiaKeyTyped
        int key = evt.getKeyChar();

        boolean numeros = key >= 48 && key <= 57;

        if (!numeros) {
            evt.consume();
        }
    }//GEN-LAST:event_txtDiaKeyTyped

    private void btnRegresarPrincipalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarPrincipalActionPerformed
        frmPrincipal principal = new frmPrincipal(IngresarLogin.nombreUsuario);
        principal.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnRegresarPrincipalActionPerformed

    private void tblTablaRegistroClienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblTablaRegistroClienteMouseClicked
        int filaSeleccionada = tblTablaRegistroCliente.getSelectedRow();

        txtApellido.setText(tblTablaRegistroCliente.getValueAt(filaSeleccionada, 0).toString());
        txtNombre.setText(tblTablaRegistroCliente.getValueAt(filaSeleccionada, 1).toString());
        txtDni.setText(tblTablaRegistroCliente.getValueAt(filaSeleccionada, 2).toString());
        cbxEstancia.setSelectedItem(tblTablaRegistroCliente.getValueAt(filaSeleccionada, 3).toString());
        txtDia.setText(tblTablaRegistroCliente.getValueAt(filaSeleccionada, 4).toString());
        String metodoPago = tblTablaRegistroCliente.getValueAt(filaSeleccionada, 5).toString();
        if (metodoPago.equalsIgnoreCase("Efectivo")) {
            rdbEfectivo.setSelected(true);
        } else if (metodoPago.equalsIgnoreCase("Tarjeta")) {
            rdbTarjeta.setSelected(true);
        }

        filas = filaSeleccionada;
    }//GEN-LAST:event_tblTablaRegistroClienteMouseClicked

    private void btnGenerarVoucherActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarVoucherActionPerformed
        int filaSeleccionada = tblTablaRegistroCliente.getSelectedRow();
        if (filaSeleccionada >= 0) {
            String dni = tblTablaRegistroCliente.getValueAt(filaSeleccionada, 2).toString();
            for (int j = 0; j < registroList.tamaño(); j++) {
                if (registroList.obtener(j).getDni().equalsIgnoreCase(dni)) {
                    frmVoucher voucher = new frmVoucher(registroList.obtener(j));
                    voucher.setVisible(true);
                    break;
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Por favor seleccione una reserva para generar el voucher", "ADVERTENCIA!!!", HEIGHT);
        }
    }//GEN-LAST:event_btnGenerarVoucherActionPerformed

    private void btnActualizarRevervaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarRevervaActionPerformed
        int filaSeleccionada = tblTablaRegistroCliente.getSelectedRow();
        if (filaSeleccionada >= 0) {
            for (int i = 0; i < registroList.tamaño(); i++) {
                if (registroList.obtener(i).getDni().equalsIgnoreCase(getDNI())) {
                    RegistroHotel rh = registroList.obtener(i);
                    rh.setApellido(getApellido());
                    rh.setNombre(getNombre());
                    rh.setDni(getDNI());
                    rh.setTipoEstancia(getTipoEstancia());
                    rh.setTipoPago(getTipoPago());
                    rh.setDias(getDias());

                    // Actualiza los valores en la tabla
                    modelo.setValueAt(getApellido(), filas, 0);
                    modelo.setValueAt(getNombre(), filas, 1);
                    modelo.setValueAt(getDNI(), filas, 2);
                    modelo.setValueAt(getTipoEstancia(), filas, 3);
                    modelo.setValueAt(getDias(), filas, 4);
                    modelo.setValueAt(getTipoPago(), filas, 5);
                    modelo.setValueAt(rh.calcularNeto(), filas, 6);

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
            ExportarExcel.exportarExcel(tblTablaRegistroCliente, "Sistema de Reservaciones");
            JOptionPane.showMessageDialog(null, "Formulario exportado a Excel exitosamente.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, ex);
        }
    }//GEN-LAST:event_btnExportarExcelActionPerformed

    private void btnQuitarReservasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuitarReservasActionPerformed
        int filaSeleccionada = tblTablaRegistroCliente.getSelectedRow();
        if (filaSeleccionada >= 0) {
            RegistroHotel registro = registroList.obtener(filaSeleccionada);
            registroList.eliminar(registro);
            modelo.removeRow(filaSeleccionada);

            guardarRegistros();
            JOptionPane.showMessageDialog(null, "Registro eliminado satisfactoriamente");
        } else {
            JOptionPane.showMessageDialog(null, "SELECCIONES UNA FILA POR FAVOR", "ADVERTENCIA!!!", HEIGHT);
        }
    }//GEN-LAST:event_btnQuitarReservasActionPerformed

    final void cabeceraTarifa() {
        String[] mostrar = {"Categoría", "Precio por Noche"};
        String data[][] = {{"Económica", "S/ 50.0"},
        {"Estándar", "S/ 80.0"},
        {"Confort", "S/ 100.0"},
        {"Superior", "S/ 130.0"},
        {"De Lujo", "S/ 180.0"},
        {"Suite Junior", "S/ 250.0"},
        {"Suite Ejecutiva", "S/ 350.0"},
        {"Suite Presidencial", "S/ 500.0"},
        {"Clásica", "S/ 90.0"},
        {"Moderna", "S/ 120.0"},
        {"Elegante", "S/ 200.0"},
        {"Temática", "S/ 150.0"}
        };
        DefaultTableModel modelo2 = new DefaultTableModel(data, mostrar);
        jtblTarifaas.setModel(modelo2);
    }

    void limpiar() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtDia.setText("");
        txtDni.setText("");
        cbxEstancia.setSelectedIndex(0);
        TipoPago.clearSelection();
    }

    public String verificarDatos() {
        if (getApellido().equalsIgnoreCase("")) {
            return "Apellido";
        }
        if (getNombre().equalsIgnoreCase("")) {
            return "Nombre";
        }
        if (getDNI().equalsIgnoreCase("") || getDNI().length() != 8) {
            return "DNI";
        }
        if (getTipoEstancia().equalsIgnoreCase("") || getTipoEstancia().equalsIgnoreCase("-----SELECCIONAR-----")) {
            return "Tipo de Estancia";
        }
        if (getTipoPago().equalsIgnoreCase("")) {
            return "Tipo de Pago";
        }
        if (getDias() <= 0 || getDias().toString().equalsIgnoreCase("")) {
            return "Dia";
        }
        return "";
    }

    public String getTipoPago() {
        if (rdbTarjeta.isSelected()) {
            return "TARJETA";
        }
        if (rdbEfectivo.isSelected()) {
            return "EFECTIVO";
        }
        return "";
    }

    public String getNombre() {
        return txtNombre.getText();
    }

    public String getApellido() {
        return txtApellido.getText();
    }

    public String getDNI() {
        return txtDni.getText();
    }

    public String getTipoEstancia() {
        return cbxEstancia.getSelectedItem().toString();
    }

    public Integer getDias() {
        return Integer.valueOf(txtDia.getText());
    }

    void listar() {
        modelo.setRowCount(0);
        for (int i = 0; i < registroList.tamaño(); i++) {
            Object vec[] = new Object[7];
            vec[0] = registroList.obtener(i).getApellido();
            vec[1] = registroList.obtener(i).getNombre();
            vec[2] = registroList.obtener(i).getDni();
            vec[3] = registroList.obtener(i).getTipoEstancia();
            vec[4] = registroList.obtener(i).getDias();
            vec[5] = registroList.obtener(i).getTipoPago();
            vec[6] = registroList.obtener(i).calcularNeto();
            modelo.addRow(vec);
        }
        tblTablaRegistroCliente.setModel(modelo);
    }

    private void guardarRegistros() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("registros_hotel.txt"))) {
            for (int i = 0; i < registroList.tamaño(); i++) {
                RegistroHotel rh = registroList.obtener(i);
                bw.write(rh.getApellido() + ","
                        + rh.getNombre() + ","
                        + rh.getDni() + ","
                        + rh.getTipoEstancia() + ","
                        + rh.getDias() + ","
                        + rh.getTipoPago() + ","
                        + rh.calcularNeto());
                bw.newLine();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar los registros: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarRegistros() {
        try (BufferedReader br = new BufferedReader(new FileReader("registros_hotel.txt"))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length == 7) {
                    RegistroHotel rh = new RegistroHotel(datos[0], datos[1], datos[2], datos[3], Integer.parseInt(datos[4]), datos[5]);
                    registroList.agregar(rh);
                }
            }
            listar(); // Actualizar la tabla después de cargar los registros
        } catch (IOException | NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error al cargar los registros: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup TipoPago;
    private javax.swing.JButton btnActualizarReverva;
    private javax.swing.JButton btnExportarExcel;
    private javax.swing.JButton btnGenerarReserva;
    private javax.swing.JButton btnGenerarVoucher;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnQuitarReservas;
    private javax.swing.JButton btnRegresarPrincipal;
    private javax.swing.JComboBox<String> cbxEstancia;
    private com.toedter.calendar.JDateChooser jCalendar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTable jtblTarifaas;
    private javax.swing.JRadioButton rdbEfectivo;
    private javax.swing.JRadioButton rdbTarjeta;
    private javax.swing.JTable tblTablaRegistroCliente;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtDia;
    private javax.swing.JTextField txtDni;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
