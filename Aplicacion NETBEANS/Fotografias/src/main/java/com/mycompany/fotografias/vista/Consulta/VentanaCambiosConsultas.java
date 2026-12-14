package com.mycompany.fotografias.vista.Consulta;

public class VentanaCambiosConsultas extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaCambiosConsultas.class.getName());

    public VentanaCambiosConsultas() {
        initComponents();
        configurarCamposFormato();
        cargarCatalogos();
        configurarTabulacion();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        combo_consulta = new javax.swing.JComboBox();
        combo_cliente = new javax.swing.JComboBox();
        combo_servicio = new javax.swing.JComboBox();
        caja_locacion = new javax.swing.JTextField();
        combo_fotografo = new javax.swing.JComboBox();
        combo_paquete = new javax.swing.JComboBox();
        caja_estimacion = new javax.swing.JTextField();
        caja_fecha_consulta = new javax.swing.JFormattedTextField();
        caja_fecha_evento = new javax.swing.JFormattedTextField();
        jSpinner1 = new javax.swing.JSpinner();
        jSpinner2 = new javax.swing.JSpinner();
        jSpinner3 = new javax.swing.JSpinner();
        jPanel4 = new javax.swing.JPanel();
        btn_buscar = new javax.swing.JButton();
        btn_restablecer = new javax.swing.JButton();
        btn_guardar = new javax.swing.JButton();
        btn_regresar = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla_consultas = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        jPanel1.setBackground(new java.awt.Color(153, 204, 255));
        jPanel2.setBackground(new java.awt.Color(204, 204, 255));
        jLabel1.setFont(new java.awt.Font("Back To School", 1, 36));
        jLabel1.setForeground(new java.awt.Color(102, 0, 102));
        jLabel1.setText("EDITAR CONSULTA");
        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel2Layout.createSequentialGroup().addGap(247,247,247).addComponent(jLabel1).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
        jPanel2Layout.setVerticalGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel2Layout.createSequentialGroup().addGap(20,20,20).addComponent(jLabel1).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));

        jPanel3.setBackground(new java.awt.Color(153, 204, 255));
        jLabel2.setFont(new java.awt.Font("Back To School", 0, 18)); jLabel2.setText("ID Consulta:");
        jLabel3.setFont(new java.awt.Font("Back To School", 0, 18)); jLabel3.setText("Fecha de consulta (dd/mm/aaaa):");
        jLabel4.setFont(new java.awt.Font("Back To School", 0, 18)); jLabel4.setText("Cliente:");
        jLabel5.setFont(new java.awt.Font("Back To School", 0, 18)); jLabel5.setText("Servicio solicitado:");
        jLabel6.setFont(new java.awt.Font("Back To School", 0, 18)); jLabel6.setText("Fecha del evento (dd/mm/aaaa):");
        jLabel7.setFont(new java.awt.Font("Back To School", 0, 18)); jLabel7.setText("Hora del evento (HH:mm):");
        jLabel8.setFont(new java.awt.Font("Back To School", 0, 18)); jLabel8.setText("Locación:");
        jLabel9.setFont(new java.awt.Font("Back To School", 0, 18)); jLabel9.setText("Fotógrafo:");
        jLabel10.setFont(new java.awt.Font("Back To School", 0, 18)); jLabel10.setText("Paquete:");
        jLabel11.setFont(new java.awt.Font("Back To School", 0, 18)); jLabel11.setText("Estimación:");
        combo_consulta.setFont(new java.awt.Font("Back To School", 0, 18));
        combo_cliente.setFont(new java.awt.Font("Back To School", 0, 18));
        combo_servicio.setFont(new java.awt.Font("Back To School", 0, 18));
        combo_fotografo.setFont(new java.awt.Font("Back To School", 0, 18));
        combo_paquete.setFont(new java.awt.Font("Back To School", 0, 18));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel3Layout.createSequentialGroup().addContainerGap().addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false).addComponent(jLabel2).addComponent(jLabel3).addComponent(jLabel4).addComponent(jLabel5).addComponent(jLabel6).addComponent(jLabel7).addComponent(jLabel8).addComponent(jLabel9).addComponent(jLabel10).addComponent(jLabel11)).addGap(18,18,18).addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false).addComponent(combo_consulta, javax.swing.GroupLayout.PREFERRED_SIZE,220,javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(caja_fecha_consulta, javax.swing.GroupLayout.PREFERRED_SIZE,140,javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(combo_cliente, javax.swing.GroupLayout.PREFERRED_SIZE,220,javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(combo_servicio, javax.swing.GroupLayout.PREFERRED_SIZE,220,javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(caja_fecha_evento, javax.swing.GroupLayout.PREFERRED_SIZE,140,javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(caja_locacion, javax.swing.GroupLayout.PREFERRED_SIZE,220,javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(combo_fotografo, javax.swing.GroupLayout.PREFERRED_SIZE,220,javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(combo_paquete, javax.swing.GroupLayout.PREFERRED_SIZE,220,javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(caja_estimacion, javax.swing.GroupLayout.PREFERRED_SIZE,140,javax.swing.GroupLayout.PREFERRED_SIZE).addGroup(jPanel3Layout.createSequentialGroup().addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(jSpinner2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(jSpinner3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))).addContainerGap(18, Short.MAX_VALUE)));
        jPanel3Layout.setVerticalGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel3Layout.createSequentialGroup().addContainerGap().addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel2).addComponent(combo_consulta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel3).addComponent(caja_fecha_consulta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel4).addComponent(combo_cliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel5).addComponent(combo_servicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel6).addComponent(caja_fecha_evento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel7).addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(jSpinner2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(jSpinner3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel8).addComponent(caja_locacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel9).addComponent(combo_fotografo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel10).addComponent(combo_paquete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(jLabel11).addComponent(caja_estimacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));

        jPanel4.setBackground(new java.awt.Color(153, 204, 255));
        btn_buscar.setBackground(new java.awt.Color(204, 204, 0)); btn_buscar.setFont(new java.awt.Font("Agency FB", 1, 18)); btn_buscar.setText("BUSCAR");
        btn_restablecer.setBackground(new java.awt.Color(204, 204, 0)); btn_restablecer.setFont(new java.awt.Font("Agency FB", 1, 18)); btn_restablecer.setText("RESTABLECER");
        btn_guardar.setBackground(new java.awt.Color(204, 204, 0)); btn_guardar.setFont(new java.awt.Font("Agency FB", 1, 18)); btn_guardar.setText("GUARDAR CAMBIOS");
        btn_regresar.setBackground(new java.awt.Color(204, 204, 0)); btn_regresar.setFont(new java.awt.Font("Agency FB", 1, 18)); btn_regresar.setText("REGRESAR");
        btn_regresar.addActionListener(new java.awt.event.ActionListener() { public void actionPerformed(java.awt.event.ActionEvent evt) { btn_regresarActionPerformed(evt); } });
        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel4Layout.createSequentialGroup().addContainerGap(23, Short.MAX_VALUE).addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(btn_buscar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(btn_restablecer, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(btn_guardar, javax.swing.GroupLayout.Alignment.TRAILING).addComponent(btn_regresar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)).addContainerGap()));
        jPanel4Layout.setVerticalGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel4Layout.createSequentialGroup().addGap(35,35,35).addComponent(btn_buscar, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(18,18,18).addComponent(btn_guardar).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(btn_restablecer, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(18,18,18).addComponent(btn_regresar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(12,12,12)));

        jPanel5.setBackground(new java.awt.Color(153, 204, 255));
        tabla_consultas.setModel(new javax.swing.table.DefaultTableModel(new Object [][] {{null,null,null,null,null,null,null,null,null,null},{null,null,null,null,null,null,null,null,null,null},{null,null,null,null,null,null,null,null,null,null},{null,null,null,null,null,null,null,null,null,null}}, new String [] {"ID Consulta", "Fecha Consulta", "ID Cliente", "Servicio", "Fecha Evento", "Hora Evento", "Locacion", "ID Fotografo", "ID Paquete", "Estimacion"}) { boolean[] canEdit = new boolean [] {false,false,false,false,false,false,false,false,false,false}; public boolean isCellEditable(int rowIndex, int columnIndex) { return canEdit [columnIndex]; } });
        jScrollPane1.setViewportView(tabla_consultas);
        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel5Layout.createSequentialGroup().addContainerGap().addComponent(jScrollPane1).addContainerGap()));
        jPanel5Layout.setVerticalGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel5Layout.createSequentialGroup().addContainerGap().addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE).addContainerGap(38, Short.MAX_VALUE)));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addGroup(jPanel1Layout.createSequentialGroup().addContainerGap().addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel1Layout.createSequentialGroup().addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)).addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)).addContainerGap()));
        jPanel1Layout.setVerticalGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel1Layout.createSequentialGroup().addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false).addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addContainerGap()));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_regresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_regresarActionPerformed
        com.mycompany.fotografias.vista.VentanaInicio ventanaMenu = new com.mycompany.fotografias.vista.VentanaInicio();
        ventanaMenu.setVisible(true);
        ventanaMenu.setLocationRelativeTo(null);
        this.dispose();
    }//GEN-LAST:event_btn_regresarActionPerformed

    public static void main(String args[]) {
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
        java.awt.EventQueue.invokeLater(() -> new VentanaCambiosConsultas().setVisible(true));
    }

    private void configurarTabulacion() {
        combo_consulta.setNextFocusableComponent(btn_buscar);
        btn_buscar.setNextFocusableComponent(caja_fecha_consulta);
        caja_fecha_consulta.setNextFocusableComponent(combo_cliente);
        combo_cliente.setNextFocusableComponent(combo_servicio);
        combo_servicio.setNextFocusableComponent(caja_fecha_evento);
        caja_fecha_evento.setNextFocusableComponent(jSpinner1);
        jSpinner1.setNextFocusableComponent(jSpinner2);
        jSpinner2.setNextFocusableComponent(jSpinner3);
        jSpinner3.setNextFocusableComponent(caja_locacion);
        caja_locacion.setNextFocusableComponent(combo_fotografo);
        combo_fotografo.setNextFocusableComponent(combo_paquete);
        combo_paquete.setNextFocusableComponent(caja_estimacion);
        caja_estimacion.setNextFocusableComponent(btn_guardar);
        btn_guardar.setNextFocusableComponent(btn_restablecer);
        btn_restablecer.setNextFocusableComponent(btn_regresar);
        btn_regresar.setNextFocusableComponent(tabla_consultas);
        tabla_consultas.setNextFocusableComponent(combo_consulta);
        javax.swing.SwingUtilities.invokeLater(() -> combo_consulta.requestFocus());
    }

    private void configurarCamposFormato() {
        try {
            caja_fecha_consulta.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.DateFormatter(new java.text.SimpleDateFormat("dd/MM/yyyy"))));
            caja_fecha_evento.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.DateFormatter(new java.text.SimpleDateFormat("dd/MM/yyyy"))));
        } catch (Exception ex) {
        }
        jSpinner1.setModel(new javax.swing.SpinnerNumberModel(12, 1, 12, 1));
        jSpinner2.setModel(new javax.swing.SpinnerNumberModel(0, 0, 59, 1));
        jSpinner3.setModel(new javax.swing.SpinnerListModel(new String[] {"AM", "PM"}));
    }

    private void cargarCatalogos() {
        CatalogoConsultas.cargarConsultas(combo_consulta);
        CatalogoConsultas.cargarClientes(combo_cliente);
        CatalogoConsultas.cargarServicios(combo_servicio);
        CatalogoConsultas.cargarFotografos(combo_fotografo);
        CatalogoConsultas.cargarPaquetes(combo_paquete);
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_buscar;
    private javax.swing.JButton btn_guardar;
    private javax.swing.JButton btn_regresar;
    private javax.swing.JButton btn_restablecer;
    private javax.swing.JTextField caja_estimacion;
    private javax.swing.JFormattedTextField caja_fecha_consulta;
    private javax.swing.JFormattedTextField caja_fecha_evento;
    private javax.swing.JTextField caja_locacion;
    private javax.swing.JComboBox combo_cliente;
    private javax.swing.JComboBox combo_consulta;
    private javax.swing.JComboBox combo_fotografo;
    private javax.swing.JComboBox combo_paquete;
    private javax.swing.JComboBox combo_servicio;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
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
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSpinner jSpinner1;
    private javax.swing.JSpinner jSpinner2;
    private javax.swing.JSpinner jSpinner3;
    private javax.swing.JTable tabla_consultas;
    // End of variables declaration//GEN-END:variables
}
