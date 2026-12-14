package com.mycompany.fotografias.vista.Consulta;

public class VentanaBusquedaConsultasEventos extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaBusquedaConsultasEventos.class.getName());

    public VentanaBusquedaConsultasEventos() {
        initComponents();
        configurarCamposFormato();
        cargarCatalogos();
        configurarTabulacion();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        rbtn_id_consulta = new javax.swing.JRadioButton();
        rbtn_fecha_consulta = new javax.swing.JRadioButton();
        rbtn_id_cliente = new javax.swing.JRadioButton();
        rbtn_servicio = new javax.swing.JRadioButton();
        rbtn_fecha_evento = new javax.swing.JRadioButton();
        rbtn_hora_evento = new javax.swing.JRadioButton();
        rbtn_locacion = new javax.swing.JRadioButton();
        rbtn_id_fotografo = new javax.swing.JRadioButton();
        rbtn_id_paquete = new javax.swing.JRadioButton();
        rbtn_estimacion = new javax.swing.JRadioButton();
        radiobtn_mostrar_todos = new javax.swing.JRadioButton();
        caja_id_consulta = new javax.swing.JTextField();
        combo_cliente = new javax.swing.JComboBox();
        combo_servicio = new javax.swing.JComboBox();
        caja_locacion = new javax.swing.JTextField();
        combo_fotografo = new javax.swing.JComboBox();
        combo_paquete = new javax.swing.JComboBox();
        caja_fecha_consulta = new javax.swing.JFormattedTextField();
        caja_fecha_evento = new javax.swing.JFormattedTextField();
        caja_estimacion = new javax.swing.JFormattedTextField();
        jSpinner1 = new javax.swing.JSpinner();
        jSpinner2 = new javax.swing.JSpinner();
        jSpinner3 = new javax.swing.JSpinner();
        jPanel4 = new javax.swing.JPanel();
        btn_buscar = new javax.swing.JButton();
        btn_restablecer = new javax.swing.JButton();
        btn_regresar = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla_consultas = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        jPanel1.setBackground(new java.awt.Color(153, 204, 255));
        jPanel2.setBackground(new java.awt.Color(102, 204, 255));
        jLabel1.setFont(new java.awt.Font("Back To School", 1, 36));
        jLabel1.setForeground(new java.awt.Color(0, 0, 255));
        jLabel1.setText("BUSCAR CONSULTA");
        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel2Layout.createSequentialGroup().addGap(241,241,241).addComponent(jLabel1).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
        jPanel2Layout.setVerticalGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel2Layout.createSequentialGroup().addGap(20,20,20).addComponent(jLabel1).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));

        jPanel3.setBackground(new java.awt.Color(153, 204, 255));
        rbtn_id_consulta.setFont(new java.awt.Font("Back To School", 0, 18)); rbtn_id_consulta.setText("ID Consulta");
        rbtn_fecha_consulta.setFont(new java.awt.Font("Back To School", 0, 18)); rbtn_fecha_consulta.setText("Fecha Consulta");
        rbtn_id_cliente.setFont(new java.awt.Font("Back To School", 0, 18)); rbtn_id_cliente.setText("Cliente");
        rbtn_servicio.setFont(new java.awt.Font("Back To School", 0, 18)); rbtn_servicio.setText("Servicio");
        rbtn_fecha_evento.setFont(new java.awt.Font("Back To School", 0, 18)); rbtn_fecha_evento.setText("Fecha Evento");
        rbtn_hora_evento.setFont(new java.awt.Font("Back To School", 0, 18)); rbtn_hora_evento.setText("Hora Evento");
        rbtn_locacion.setFont(new java.awt.Font("Back To School", 0, 18)); rbtn_locacion.setText("Locación");
        rbtn_id_fotografo.setFont(new java.awt.Font("Back To School", 0, 18)); rbtn_id_fotografo.setText("Fotógrafo");
        rbtn_id_paquete.setFont(new java.awt.Font("Back To School", 0, 18)); rbtn_id_paquete.setText("Paquete");
        rbtn_estimacion.setFont(new java.awt.Font("Back To School", 0, 18)); rbtn_estimacion.setText("Estimación");
        radiobtn_mostrar_todos.setFont(new java.awt.Font("Back To School", 0, 18)); radiobtn_mostrar_todos.setText("Mostrar todos");
        combo_cliente.setFont(new java.awt.Font("Back To School", 0, 18));
        combo_servicio.setFont(new java.awt.Font("Back To School", 0, 18));
        combo_fotografo.setFont(new java.awt.Font("Back To School", 0, 18));
        combo_paquete.setFont(new java.awt.Font("Back To School", 0, 18));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel3Layout.createSequentialGroup().addContainerGap().addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(rbtn_id_consulta).addComponent(rbtn_fecha_consulta).addComponent(rbtn_id_cliente).addComponent(rbtn_servicio).addComponent(rbtn_fecha_evento)).addGap(18,18,18).addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false).addComponent(caja_id_consulta, javax.swing.GroupLayout.PREFERRED_SIZE,180,javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(caja_fecha_consulta, javax.swing.GroupLayout.PREFERRED_SIZE,180,javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(combo_cliente, 0,220,Short.MAX_VALUE).addComponent(combo_servicio, 0,220,Short.MAX_VALUE).addComponent(caja_fecha_evento, javax.swing.GroupLayout.PREFERRED_SIZE,180,javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(30,30,30).addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(rbtn_hora_evento).addComponent(rbtn_locacion).addComponent(rbtn_id_fotografo).addComponent(rbtn_id_paquete).addComponent(rbtn_estimacion)).addGap(18,18,18).addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false).addGroup(jPanel3Layout.createSequentialGroup().addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE,60,javax.swing.GroupLayout.PREFERRED_SIZE).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(jSpinner2, javax.swing.GroupLayout.PREFERRED_SIZE,60,javax.swing.GroupLayout.PREFERRED_SIZE).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(jSpinner3, javax.swing.GroupLayout.PREFERRED_SIZE,70,javax.swing.GroupLayout.PREFERRED_SIZE)).addComponent(caja_locacion, javax.swing.GroupLayout.PREFERRED_SIZE,220,javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(combo_fotografo, 0,220,Short.MAX_VALUE).addComponent(combo_paquete, 0,220,Short.MAX_VALUE).addComponent(caja_estimacion, javax.swing.GroupLayout.PREFERRED_SIZE,180,javax.swing.GroupLayout.PREFERRED_SIZE)).addGap(18,18,18).addComponent(radiobtn_mostrar_todos).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));
        jPanel3Layout.setVerticalGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel3Layout.createSequentialGroup().addContainerGap().addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(rbtn_id_consulta).addComponent(caja_id_consulta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(rbtn_hora_evento).addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(jSpinner2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(jSpinner3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(radiobtn_mostrar_todos)).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(rbtn_fecha_consulta).addComponent(caja_fecha_consulta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(rbtn_locacion).addComponent(caja_locacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(rbtn_id_cliente).addComponent(combo_cliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(rbtn_id_fotografo).addComponent(combo_fotografo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(rbtn_servicio).addComponent(combo_servicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(rbtn_id_paquete).addComponent(combo_paquete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(rbtn_fecha_evento).addComponent(caja_fecha_evento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addComponent(rbtn_estimacion).addComponent(caja_estimacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));

        jPanel4.setBackground(new java.awt.Color(153, 204, 255));
        btn_buscar.setBackground(new java.awt.Color(204, 204, 0)); btn_buscar.setFont(new java.awt.Font("Agency FB", 0, 18)); btn_buscar.setText("BUSCAR");
        btn_restablecer.setBackground(new java.awt.Color(204, 204, 0)); btn_restablecer.setFont(new java.awt.Font("Agency FB", 0, 18)); btn_restablecer.setText("RESTABLECER");
        btn_regresar.setBackground(new java.awt.Color(204, 204, 0)); btn_regresar.setFont(new java.awt.Font("Agency FB", 0, 18)); btn_regresar.setText("REGRESAR");
        btn_regresar.addActionListener(new java.awt.event.ActionListener() { public void actionPerformed(java.awt.event.ActionEvent evt) { btn_regresarActionPerformed(evt); } });
        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel4Layout.createSequentialGroup().addGap(41,41,41).addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false).addComponent(btn_restablecer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(btn_regresar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addComponent(btn_buscar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)).addGap(52,52,Short.MAX_VALUE)));
        jPanel4Layout.setVerticalGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel4Layout.createSequentialGroup().addGap(12,12,12).addComponent(btn_buscar, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addComponent(btn_restablecer).addGap(18,18,18).addComponent(btn_regresar).addContainerGap(22, Short.MAX_VALUE)));

        jPanel5.setBackground(new java.awt.Color(153, 204, 255));
        tabla_consultas.setModel(new javax.swing.table.DefaultTableModel(new Object [][] {{null,null,null,null,null,null,null,null,null,null},{null,null,null,null,null,null,null,null,null,null},{null,null,null,null,null,null,null,null,null,null},{null,null,null,null,null,null,null,null,null,null}}, new String [] {"ID Consulta", "Fecha Consulta", "ID Cliente", "Servicio", "Fecha Evento", "Hora Evento", "Locacion", "ID Fotografo", "ID Paquete", "Estimacion"}) { boolean[] canEdit = new boolean [] {false,false,false,false,false,false,false,false,false,false}; public boolean isCellEditable(int rowIndex, int columnIndex) { return canEdit [columnIndex]; } });
        jScrollPane1.setViewportView(tabla_consultas);
        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel5Layout.createSequentialGroup().addContainerGap().addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 844, Short.MAX_VALUE).addContainerGap()));
        jPanel5Layout.setVerticalGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel5Layout.createSequentialGroup().addContainerGap().addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 234, Short.MAX_VALUE).addContainerGap()));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addGroup(jPanel1Layout.createSequentialGroup().addGap(12,12,12).addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)).addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE));
        jPanel1Layout.setVerticalGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel1Layout.createSequentialGroup().addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED).addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addGroup(jPanel1Layout.createSequentialGroup().addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0,0,Short.MAX_VALUE))).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE).addContainerGap()));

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
        java.awt.EventQueue.invokeLater(() -> new VentanaBusquedaConsultasEventos().setVisible(true));
    }

    private void configurarTabulacion() {
        caja_id_consulta.setNextFocusableComponent(caja_fecha_consulta);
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
        caja_estimacion.setNextFocusableComponent(radiobtn_mostrar_todos);
        radiobtn_mostrar_todos.setNextFocusableComponent(btn_buscar);
        btn_buscar.setNextFocusableComponent(btn_restablecer);
        btn_restablecer.setNextFocusableComponent(btn_regresar);
        btn_regresar.setNextFocusableComponent(tabla_consultas);
        tabla_consultas.setNextFocusableComponent(caja_id_consulta);
        javax.swing.SwingUtilities.invokeLater(() -> caja_id_consulta.requestFocus());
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
        CatalogoConsultas.cargarClientes(combo_cliente);
        CatalogoConsultas.cargarServicios(combo_servicio);
        CatalogoConsultas.cargarFotografos(combo_fotografo);
        CatalogoConsultas.cargarPaquetes(combo_paquete);
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_buscar;
    private javax.swing.JButton btn_regresar;
    private javax.swing.JButton btn_restablecer;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JFormattedTextField caja_estimacion;
    private javax.swing.JFormattedTextField caja_fecha_consulta;
    private javax.swing.JFormattedTextField caja_fecha_evento;
    private javax.swing.JTextField caja_id_consulta;
    private javax.swing.JTextField caja_locacion;
    private javax.swing.JComboBox combo_cliente;
    private javax.swing.JComboBox combo_fotografo;
    private javax.swing.JComboBox combo_paquete;
    private javax.swing.JComboBox combo_servicio;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSpinner jSpinner1;
    private javax.swing.JSpinner jSpinner2;
    private javax.swing.JSpinner jSpinner3;
    private javax.swing.JRadioButton radiobtn_mostrar_todos;
    private javax.swing.JRadioButton rbtn_estimacion;
    private javax.swing.JRadioButton rbtn_fecha_consulta;
    private javax.swing.JRadioButton rbtn_fecha_evento;
    private javax.swing.JRadioButton rbtn_hora_evento;
    private javax.swing.JRadioButton rbtn_id_cliente;
    private javax.swing.JRadioButton rbtn_id_consulta;
    private javax.swing.JRadioButton rbtn_id_fotografo;
    private javax.swing.JRadioButton rbtn_id_paquete;
    private javax.swing.JRadioButton rbtn_locacion;
    private javax.swing.JRadioButton rbtn_servicio;
    private javax.swing.JTable tabla_consultas;
    // End of variables declaration//GEN-END:variables
}
