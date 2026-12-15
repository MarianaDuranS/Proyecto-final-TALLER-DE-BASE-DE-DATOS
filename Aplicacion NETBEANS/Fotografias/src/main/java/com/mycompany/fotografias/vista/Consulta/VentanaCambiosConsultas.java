package com.mycompany.fotografias.vista.Consulta;

import com.mycompany.fotografias.controlador.ConsultaDAO;
import com.mycompany.fotografias.modelo.Consulta;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import javax.swing.JFormattedTextField;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class VentanaCambiosConsultas extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaCambiosConsultas.class.getName());
    private Consulta consultaEncontrada;
    
    public VentanaCambiosConsultas() {
        initComponents();
        configurarCamposFormato();
        cargarCatalogos();
        configurarTabulacion();
        habilitarCampos(false);
        cargarTablaConsultas();

        btn_buscar.addActionListener(e -> buscarConsulta());
        btn_guardar.addActionListener(e -> guardarCambios());
        btn_restablecer.addActionListener(e -> limpiarCampos());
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
        caja_id_consulta = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla_consultas = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        btn_buscar = new javax.swing.JButton();
        btn_restablecer = new javax.swing.JButton();
        btn_guardar = new javax.swing.JButton();
        btn_regresar = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 204, 255));

        jPanel2.setBackground(new java.awt.Color(255, 255, 204));

        jLabel1.setFont(new java.awt.Font("Back To School", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(204, 204, 0));
        jLabel1.setText("MODIFICAR CONSULTA");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(196, 196, 196)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1)
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(153, 204, 255));

        jLabel2.setFont(new java.awt.Font("Back To School", 0, 18)); // NOI18N
        jLabel2.setText("ID Consulta:");

        jLabel3.setFont(new java.awt.Font("Back To School", 0, 18)); // NOI18N
        jLabel3.setText("Fecha de consulta (dd/mm/aaaa):");

        jLabel4.setFont(new java.awt.Font("Back To School", 0, 18)); // NOI18N
        jLabel4.setText("ID Cliente:");

        jLabel5.setFont(new java.awt.Font("Back To School", 0, 18)); // NOI18N
        jLabel5.setText("Servicio solicitado:");

        jLabel6.setFont(new java.awt.Font("Back To School", 0, 18)); // NOI18N
        jLabel6.setText("Fecha del evento (dd/mm/aaaa):");

        jLabel7.setFont(new java.awt.Font("Back To School", 0, 18)); // NOI18N
        jLabel7.setText("Hora del evento (HH:mm):");

        jLabel8.setFont(new java.awt.Font("Back To School", 0, 18)); // NOI18N
        jLabel8.setText("Locación:");

        jLabel9.setFont(new java.awt.Font("Back To School", 0, 18)); // NOI18N
        jLabel9.setText("ID Fotógrafo:");

        jLabel10.setFont(new java.awt.Font("Back To School", 0, 18)); // NOI18N
        jLabel10.setText("ID Paquete:");

        jLabel11.setFont(new java.awt.Font("Back To School", 0, 18)); // NOI18N
        jLabel11.setText("Estimación:");

        combo_cliente.setFont(new java.awt.Font("Back To School", 0, 18)); // NOI18N

        combo_servicio.setFont(new java.awt.Font("Back To School", 0, 18)); // NOI18N

        combo_fotografo.setFont(new java.awt.Font("Back To School", 0, 18)); // NOI18N

        combo_paquete.setFont(new java.awt.Font("Back To School", 0, 18)); // NOI18N

        tabla_consultas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "ID Consulta", "Fecha Consulta", "ID Cliente", "Servicio", "Fecha Evento", "Hora Evento", "Locacion", "ID Fotografo", "ID Paquete", "Estimacion"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tabla_consultas);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8)
                    .addComponent(jLabel9)
                    .addComponent(jLabel10)
                    .addComponent(jLabel11))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jSpinner2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jSpinner3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(caja_id_consulta, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(combo_cliente, javax.swing.GroupLayout.Alignment.LEADING, 0, 220, Short.MAX_VALUE)
                            .addComponent(combo_servicio, javax.swing.GroupLayout.Alignment.LEADING, 0, 220, Short.MAX_VALUE)
                            .addComponent(caja_locacion, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 220, Short.MAX_VALUE)
                            .addComponent(combo_fotografo, javax.swing.GroupLayout.Alignment.LEADING, 0, 220, Short.MAX_VALUE)
                            .addComponent(combo_paquete, javax.swing.GroupLayout.Alignment.LEADING, 0, 220, Short.MAX_VALUE)
                            .addComponent(caja_estimacion, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(caja_fecha_consulta, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(caja_fecha_evento, javax.swing.GroupLayout.Alignment.LEADING))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 870, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(caja_id_consulta, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel3)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(caja_fecha_consulta, javax.swing.GroupLayout.DEFAULT_SIZE, 31, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(combo_cliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(combo_servicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel6))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(caja_fecha_evento, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jSpinner2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jSpinner3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(caja_locacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(combo_fotografo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(combo_paquete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(caja_estimacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel4.setBackground(new java.awt.Color(153, 204, 255));

        btn_buscar.setBackground(new java.awt.Color(204, 204, 0));
        btn_buscar.setFont(new java.awt.Font("Agency FB", 1, 18)); // NOI18N
        btn_buscar.setText("BUSCAR");

        btn_restablecer.setBackground(new java.awt.Color(204, 204, 0));
        btn_restablecer.setFont(new java.awt.Font("Agency FB", 1, 18)); // NOI18N
        btn_restablecer.setText("RESTABLECER");

        btn_guardar.setBackground(new java.awt.Color(204, 204, 0));
        btn_guardar.setFont(new java.awt.Font("Agency FB", 1, 18)); // NOI18N
        btn_guardar.setText("GUARDAR");

        btn_regresar.setBackground(new java.awt.Color(204, 204, 0));
        btn_regresar.setFont(new java.awt.Font("Agency FB", 1, 18)); // NOI18N
        btn_regresar.setText("REGRESAR");
        btn_regresar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_regresarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.CENTER, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER, false)
                    .addComponent(btn_regresar, javax.swing.GroupLayout.PREFERRED_SIZE, 137, Short.MAX_VALUE)
                    .addComponent(btn_guardar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btn_restablecer, javax.swing.GroupLayout.PREFERRED_SIZE, 137, Short.MAX_VALUE)
                    .addComponent(btn_buscar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(57, 57, 57))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btn_buscar, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btn_restablecer, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btn_guardar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btn_regresar, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(99, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(153, 204, 255));

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1076, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 16, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(81, 81, 81))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 685, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 6, Short.MAX_VALUE))
        );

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
        caja_id_consulta.setNextFocusableComponent(btn_buscar);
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
        tabla_consultas.setNextFocusableComponent(caja_id_consulta);
        javax.swing.SwingUtilities.invokeLater(() -> caja_id_consulta.requestFocus());
    }

    private void configurarCamposFormato() {
        caja_fecha_consulta.setFormatterFactory(null);
        caja_fecha_evento.setFormatterFactory(null);

        caja_fecha_consulta.setFocusLostBehavior(JFormattedTextField.PERSIST);
        caja_fecha_evento.setFocusLostBehavior(JFormattedTextField.PERSIST);

        jSpinner1.setModel(new javax.swing.SpinnerNumberModel(12, 1, 12, 1));
        jSpinner2.setModel(new javax.swing.SpinnerNumberModel(0, 0, 59, 1));
        jSpinner3.setModel(new javax.swing.SpinnerListModel(new String[]{"AM", "PM"}));
    }

    private void cargarCatalogos() {
        CatalogoConsultas.cargarClientes(combo_cliente);
        CatalogoConsultas.cargarServicios(combo_servicio);
        CatalogoConsultas.cargarFotografos(combo_fotografo);
        CatalogoConsultas.cargarPaquetes(combo_paquete);
    }
    
    private void habilitarCampos(boolean habilitar) {
        caja_fecha_consulta.setEditable(habilitar);
        caja_fecha_evento.setEditable(habilitar);
        caja_locacion.setEditable(habilitar);
        caja_estimacion.setEditable(habilitar);

        combo_cliente.setEnabled(habilitar);
        combo_servicio.setEnabled(habilitar);
        combo_fotografo.setEnabled(habilitar);
        combo_paquete.setEnabled(habilitar);

        jSpinner1.setEnabled(habilitar);
        jSpinner2.setEnabled(habilitar);
        jSpinner3.setEnabled(habilitar);

        btn_guardar.setEnabled(habilitar);
        caja_id_consulta.setEditable(!habilitar);
    }

    private void buscarConsulta() {
        int idConsulta;

        try {
            idConsulta = Integer.parseInt(caja_id_consulta.getText().trim());

            if (idConsulta <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Escribe un ID de consulta válido.");
            caja_id_consulta.requestFocus();
            return;
        }

        consultaEncontrada = new ConsultaDAO()
                .obtenerConsultaEventoPorId(idConsulta);

        if (consultaEncontrada == null) {
            limpiarDatosConsulta();
            habilitarCampos(false);
            JOptionPane.showMessageDialog(this,
                    "No se encontró una consulta con ese ID.");
            return;
        }

        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        caja_fecha_consulta.setText(
                formato.format(consultaEncontrada.getFechaConsulta()));
        caja_fecha_evento.setText(
                formato.format(consultaEncontrada.getFechaEventoSolicitado()));

        CatalogoConsultas.seleccionarPorId(combo_cliente,
                consultaEncontrada.getIdCliente());
        combo_servicio.setSelectedItem(
                consultaEncontrada.getServicioSolicitado());
        CatalogoConsultas.seleccionarPorId(combo_fotografo,
                consultaEncontrada.getIdFotografoTentativo());
        CatalogoConsultas.seleccionarPorId(combo_paquete,
                consultaEncontrada.getIdPaqueteTentativo());

        mostrarHora(consultaEncontrada.getHoraEventoSolicitado());
        caja_locacion.setText(consultaEncontrada.getLocacion());
        caja_estimacion.setText(String.format(Locale.US, "%.2f",
                consultaEncontrada.getEstimacion()));

        habilitarCampos(true);
        caja_fecha_consulta.requestFocus();
    }

    private void mostrarHora(java.sql.Time hora) {
        String[] partes = hora.toString().split(":");
        int hora24 = Integer.parseInt(partes[0]);
        int minuto = Integer.parseInt(partes[1]);

        String amPm = hora24 >= 12 ? "PM" : "AM";
        int hora12 = hora24 % 12;

        if (hora12 == 0) {
            hora12 = 12;
        }

        jSpinner1.setValue(hora12);
        jSpinner2.setValue(minuto);
        jSpinner3.setValue(amPm);
    }

    private java.sql.Date convertirFecha(String texto) {
        try {
            SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
            formato.setLenient(false);
            return new java.sql.Date(formato.parse(texto).getTime());
        } catch (ParseException e) {
            return null;
        }
    }

    private java.sql.Time obtenerHora() {
        int hora = (Integer) jSpinner1.getValue();
        int minuto = (Integer) jSpinner2.getValue();
        String amPm = String.valueOf(jSpinner3.getValue());

        if ("PM".equals(amPm) && hora < 12) {
            hora += 12;
        } else if ("AM".equals(amPm) && hora == 12) {
            hora = 0;
        }

        return java.sql.Time.valueOf(
                String.format("%02d:%02d:00", hora, minuto));
    }

    private void guardarCambios() {
        if (consultaEncontrada == null) {
            JOptionPane.showMessageDialog(this,
                    "Primero busca la consulta que quieres modificar.");
            return;
        }

        java.sql.Date fechaConsulta = convertirFecha(
                caja_fecha_consulta.getText().trim());
        java.sql.Date fechaEvento = convertirFecha(
                caja_fecha_evento.getText().trim());

        int idCliente = CatalogoConsultas.idSeleccionado(combo_cliente);
        int idFotografo = CatalogoConsultas.idSeleccionado(combo_fotografo);
        int idPaquete = CatalogoConsultas.idSeleccionado(combo_paquete);
        String servicio = String.valueOf(combo_servicio.getSelectedItem());
        String locacion = caja_locacion.getText().trim();

        if (fechaConsulta == null || fechaEvento == null) {
            JOptionPane.showMessageDialog(this,
                    "Escribe las fechas con formato dd/mm/aaaa.");
            return;
        }

        if (fechaEvento.before(fechaConsulta)) {
            JOptionPane.showMessageDialog(this,
                    "La fecha del evento no puede ser anterior a la fecha de consulta.");
            return;
        }

        if (idCliente <= 0 || idFotografo <= 0 || idPaquete <= 0
                || combo_servicio.getSelectedIndex() < 0
                || locacion.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Completa todos los campos.");
            return;
        }

        double estimacion;

        try {
            estimacion = Double.parseDouble(
                    caja_estimacion.getText().trim().replace(",", "."));

            if (estimacion <= 0) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "La estimación debe ser un número mayor que cero.");
            caja_estimacion.requestFocus();
            return;
        }

        Consulta consulta = new Consulta();
        consulta.setIdConsulta(consultaEncontrada.getIdConsulta());
        consulta.setFechaConsulta(fechaConsulta);
        consulta.setIdCliente(idCliente);
        consulta.setServicioSolicitado(servicio);
        consulta.setFechaEventoSolicitado(fechaEvento);
        consulta.setHoraEventoSolicitado(obtenerHora());
        consulta.setLocacion(locacion);
        consulta.setIdFotografoTentativo(idFotografo);
        consulta.setIdPaqueteTentativo(idPaquete);
        consulta.setEstimacion(estimacion);

        boolean modificado = new ConsultaDAO()
                .modificarConsultaEvento(consulta);

        if (modificado) {
            JOptionPane.showMessageDialog(this,
                    "Consulta modificada correctamente.");
            limpiarCampos();
            cargarTablaConsultas();
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo modificar. Revisa que el fotografo est}e disponible en esa fecha y hora.");
        }
    }

    private void limpiarDatosConsulta() {
        caja_fecha_consulta.setText("");
        caja_fecha_evento.setText("");
        caja_locacion.setText("");
        caja_estimacion.setText("");

        if (combo_cliente.getItemCount() > 0) {
            combo_cliente.setSelectedIndex(0);
        }
        if (combo_servicio.getItemCount() > 0) {
            combo_servicio.setSelectedIndex(0);
        }
        if (combo_fotografo.getItemCount() > 0) {
            combo_fotografo.setSelectedIndex(0);
        }
        if (combo_paquete.getItemCount() > 0) {
            combo_paquete.setSelectedIndex(0);
        }

        jSpinner1.setValue(12);
        jSpinner2.setValue(0);
        jSpinner3.setValue("AM");
    }

    private void limpiarCampos() {
        consultaEncontrada = null;
        caja_id_consulta.setText("");
        limpiarDatosConsulta();
        habilitarCampos(false);
        caja_id_consulta.requestFocus();
    }

    private void cargarTablaConsultas() {
        DefaultTableModel modelo = new DefaultTableModel(
                new String[]{"ID Consulta", "Fecha Consulta", "Cliente",
                    "Servicio", "Fecha Evento", "Hora Evento", "Locacion",
                    "Fotografo", "Paquete", "Estimacion"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        List<Object[]> consultas = new ConsultaDAO().obtenerConsultasDetalle();

        for (Object[] fila : consultas) {
            Object[] filaModelo = fila.clone();

            if (filaModelo[1] instanceof Date) {
                filaModelo[1] = formato.format((Date) filaModelo[1]);
            }
            if (filaModelo[4] instanceof Date) {
                filaModelo[4] = formato.format((Date) filaModelo[4]);
            }
            if (filaModelo[9] instanceof Number) {
                filaModelo[9] = String.format(Locale.US, "%.2f",
                        ((Number) filaModelo[9]).doubleValue());
            }

            modelo.addRow(filaModelo);
        }

        tabla_consultas.setModel(modelo);
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_buscar;
    private javax.swing.JButton btn_guardar;
    private javax.swing.JButton btn_regresar;
    private javax.swing.JButton btn_restablecer;
    private javax.swing.JTextField caja_estimacion;
    private javax.swing.JFormattedTextField caja_fecha_consulta;
    private javax.swing.JFormattedTextField caja_fecha_evento;
    private javax.swing.JTextField caja_id_consulta;
    private javax.swing.JTextField caja_locacion;
    private javax.swing.JComboBox combo_cliente;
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
