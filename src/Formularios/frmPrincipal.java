package Formularios;

public class frmPrincipal extends javax.swing.JFrame {

    public frmPrincipal(String nombre) {
        initComponents();
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        jMenu1.setText(nombre);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        btnCerrarSesion = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        btnAgregarHospedaje = new javax.swing.JMenuItem();
        jMenu3 = new javax.swing.JMenu();
        btnAgregarInventario = new javax.swing.JMenuItem();
        jMenu4 = new javax.swing.JMenu();
        btnAgregarEmpleados = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/fondoMenu1.jpg"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(55, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(44, 44, 44))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addContainerGap())
        );

        jMenu1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/user24px.png"))); // NOI18N
        jMenu1.setText("Su name");
        jMenu1.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N

        btnCerrarSesion.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnCerrarSesion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cerrar24px.png"))); // NOI18N
        btnCerrarSesion.setText("Cerrar Sesion");
        btnCerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarSesionActionPerformed(evt);
            }
        });
        jMenu1.add(btnCerrarSesion);

        jMenuBar1.add(jMenu1);

        jMenu2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/hotel32px.png"))); // NOI18N
        jMenu2.setText("Hospedaje");
        jMenu2.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N

        btnAgregarHospedaje.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnAgregarHospedaje.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/registarFrm24px.png"))); // NOI18N
        btnAgregarHospedaje.setText("Registrar");
        btnAgregarHospedaje.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarHospedajeActionPerformed(evt);
            }
        });
        jMenu2.add(btnAgregarHospedaje);

        jMenuBar1.add(jMenu2);

        jMenu3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/inventario 32px.png"))); // NOI18N
        jMenu3.setText("Inventario ");
        jMenu3.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N

        btnAgregarInventario.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnAgregarInventario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/registarFrm24px.png"))); // NOI18N
        btnAgregarInventario.setText("Registrar ");
        btnAgregarInventario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarInventarioActionPerformed(evt);
            }
        });
        jMenu3.add(btnAgregarInventario);

        jMenuBar1.add(jMenu3);

        jMenu4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/empleado32px.png"))); // NOI18N
        jMenu4.setText("Empleados");
        jMenu4.setFont(new java.awt.Font("Times New Roman", 1, 18)); // NOI18N

        btnAgregarEmpleados.setFont(new java.awt.Font("Dialog", 1, 14)); // NOI18N
        btnAgregarEmpleados.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/registarFrm24px.png"))); // NOI18N
        btnAgregarEmpleados.setText("Registrar ");
        btnAgregarEmpleados.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarEmpleadosActionPerformed(evt);
            }
        });
        jMenu4.add(btnAgregarEmpleados);

        jMenuBar1.add(jMenu4);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarSesionActionPerformed
        frmLogin loggin = new frmLogin();
        loggin.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnCerrarSesionActionPerformed

    private void btnAgregarHospedajeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarHospedajeActionPerformed
        frmHotel registro = new frmHotel();
        registro.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnAgregarHospedajeActionPerformed

    private void btnAgregarInventarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarInventarioActionPerformed
        frmInventario inve = new frmInventario();
        inve.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnAgregarInventarioActionPerformed

    private void btnAgregarEmpleadosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarEmpleadosActionPerformed
        frmEmpleados emple = new frmEmpleados();
        emple.setVisible(true);
        dispose();
    }//GEN-LAST:event_btnAgregarEmpleadosActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem btnAgregarEmpleados;
    private javax.swing.JMenuItem btnAgregarHospedaje;
    private javax.swing.JMenuItem btnAgregarInventario;
    private javax.swing.JMenuItem btnCerrarSesion;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
