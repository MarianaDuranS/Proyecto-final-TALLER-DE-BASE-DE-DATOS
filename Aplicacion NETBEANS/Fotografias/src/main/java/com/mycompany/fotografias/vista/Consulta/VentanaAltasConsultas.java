/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.fotografias.vista.Consulta;

import com.mycompany.fotografias.controlador.ConsultaDAO;
import com.mycompany.fotografias.modelo.Consulta;
import java.sql.Time;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import javax.swing.JOptionPane;
import javax.swing.SwingWorker;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author maria
 */
public class VentanaAltasConsultas extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaAltasConsultas.class.getName());

    public VentanaAltasConsultas() {
        initComponents();
        configurarCamposFormato();
        cargarCatalogos();
        configurarTabulacion();
        cargarTablaConsultas();
        actualizarEstimacion();

        combo_paquete.addActionListener(e -> actualizarEstimacion());
        btn_guardar.addActionListener(e -> guardarConsulta());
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
        combo_cliente = new javax.swing.JComboBox();
        combo_servicio = new javax.swing.JComboBox();
        caja_locacion = new javax.swing.JTextField();
        combo_fotografo = new javax.swing.JComboBox();
        combo_paquete = new javax.swing.JComboBox();
        caja_fecha_consulta = new javax.swing.JFormattedTextField();
        caja_fecha_evento = new javax.swing.JFormattedTextField();
        jSpinner1 = new javax.swing.JSpinner();
        jSpinner2 = new javax.swing.JSpinner();
        jSpinner3 = new javax.swing.JSpinner();
        caja_estimacion = new javax.swing.JFormattedTextField();
        jPanel4 = new javax.swing.JPanel();
        btn_guardar = new javax.swing.JButton();
        btn_restablecer = new javax.swing.JButton();
        btn_regresar = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabla_consultas = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 204, 255));
        jPanel2.setBackground(new java.awt.Color(204, 255, 204));
        jLabel1.setFont(new java.awt.Font("Back To School", 1, 36));
        jLabel1.setForeground(new java.awt.Color(0, 153, 0));
        jLabel1.setText("AGREGAR CONSULTA");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(200, 200, 200)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabel1)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel3.setBackground(new java.awt.Color(153, 204, 255));
        jLabel2.setFont(new java.awt.Font("Back To School", 0, 18));
        jLabel2.setText("Fecha de consulta (dd/mm/aaaa):");
        jLabel3.setFont(new java.awt.Font("Back To School", 0, 18));
        jLabel3.setText("Cliente:");
        jLabel4.setFont(new java.awt.Font("Back To School", 0, 18));
        jLabel4.setText("Servicio solicitado:");
        jLabel5.setFont(new java.awt.Font("Back To School", 0, 18));
        jLabel5.setText("Fecha del evento (dd/mm/aaaa):");
        jLabel6.setFont(new java.awt.Font("Back To School", 0, 18));
        jLabel6.setText("Hora del evento (HH:mm):");
        jLabel7.setFont(new java.awt.Font("Back To School", 0, 18));
        jLabel7.setText("Locación:");
        jLabel8.setFont(new java.awt.Font("Back To School", 0, 18));
        jLabel8.setText("Fotógrafo:");
        jLabel9.setFont(new java.awt.Font("Back To School", 0, 18));
        jLabel9.setText("Paquete:");
        jLabel10.setFont(new java.awt.Font("Back To School", 0, 18));
        jLabel10.setText("Estimación:");
        combo_cliente.setFont(new java.awt.Font("Back To School", 0, 18));
        combo_servicio.setFont(new java.awt.Font("Back To School", 0, 18));
        combo_fotografo.setFont(new java.awt.Font("Back To School", 0, 18));
        combo_paquete.setFont(new java.awt.Font("Back To School", 0, 18));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel2).addComponent(jLabel3).addComponent(jLabel4).addComponent(jLabel5)
                    .addComponent(jLabel6).addComponent(jLabel7).addComponent(jLabel8).addComponent(jLabel9).addComponent(jLabel10))
                .addGap(18, 18, 18)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(caja_fecha_consulta, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(combo_cliente, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(combo_servicio, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(caja_fecha_evento, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(caja_locacion, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(combo_fotografo, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(combo_paquete, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(caja_estimacion, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSpinner2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSpinner3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(18, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2).addComponent(caja_fecha_consulta, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3).addComponent(combo_cliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4).addComponent(combo_servicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5).addComponent(caja_fecha_evento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6).addComponent(jSpinner1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jSpinner2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jSpinner3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7).addComponent(caja_locacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8).addComponent(combo_fotografo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9).addComponent(combo_paquete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10).addComponent(caja_estimacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(153, 204, 255));
        btn_guardar.setBackground(new java.awt.Color(204, 204, 0));
        btn_guardar.setFont(new java.awt.Font("Agency FB", 1, 18));
        btn_guardar.setText("GUARDAR");
        btn_restablecer.setBackground(new java.awt.Color(204, 204, 0));
        btn_restablecer.setFont(new java.awt.Font("Agency FB", 1, 18));
        btn_restablecer.setText("RESTABLECER");
        btn_regresar.setBackground(new java.awt.Color(204, 204, 0));
        btn_regresar.setFont(new java.awt.Font("Agency FB", 1, 18));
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
            .addGroup(jPanel4Layout.createSequentialGroup().addGap(40, 40, 40)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btn_guardar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_restablecer, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_regresar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup().addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btn_guardar, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(18, 18, 18)
                .addComponent(btn_restablecer, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(18, 18, 18)
                .addComponent(btn_regresar, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(153, 204, 255));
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
            boolean[] canEdit = new boolean [] { false, false, false, false, false, false, false, false, false, false };
            public boolean isCellEditable(int rowIndex, int columnIndex) { return canEdit [columnIndex]; }
        });
        jScrollPane1.setViewportView(tabla_consultas);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel5Layout.createSequentialGroup().addContainerGap().addComponent(jScrollPane1).addContainerGap()));
        jPanel5Layout.setVerticalGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(jPanel5Layout.createSequentialGroup().addContainerGap().addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE).addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(jPanel1Layout.createSequentialGroup().addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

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
        java.awt.EventQueue.invokeLater(() -> new VentanaAltasConsultas().setVisible(true));
    }

    private void configurarTabulacion() {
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
        tabla_consultas.setNextFocusableComponent(caja_fecha_consulta);
        javax.swing.SwingUtilities.invokeLater(() -> caja_fecha_consulta.requestFocus());
    }

    private void configurarCamposFormato() {
        caja_fecha_consulta.setFormatterFactory(null);
        caja_fecha_evento.setFormatterFactory(null);
        caja_estimacion.setFormatterFactory(null);
        caja_fecha_consulta.setFocusLostBehavior(javax.swing.JFormattedTextField.PERSIST);
        caja_fecha_evento.setFocusLostBehavior(javax.swing.JFormattedTextField.PERSIST);
        caja_estimacion.setFocusLostBehavior(javax.swing.JFormattedTextField.PERSIST);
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

    private void actualizarEstimacion() {
        int idPaquete = CatalogoConsultas.idSeleccionado(combo_paquete);
        if (idPaquete <= 0) {
            caja_estimacion.setText("");
            return;
        }
        Double precio = new ConsultaDAO().obtenerPrecioPaquete(idPaquete);
        if (precio != null) {
            caja_estimacion.setText(String.format(Locale.US, "%.2f", precio));
        } else {
            caja_estimacion.setText("");
        }
    }

    private void cargarTablaConsultas() {
        SwingWorker<DefaultTableModel, Void> hilo = new SwingWorker<>() {
            @Override
            protected DefaultTableModel doInBackground() throws Exception {
                DefaultTableModel modelo = new DefaultTableModel(
                        new String[]{"ID", "Fecha consulta", "Cliente", "Servicio",
                            "Fecha evento", "Hora", "Locación", "Fotógrafo",
                            "Paquete", "Estimación"}, 0) {
                    @Override
                    public boolean isCellEditable(int row, int column) {
                        return false;
                    }
                };
                SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
                List<Object[]> filas = new ConsultaDAO().obtenerConsultasDetalle();
                for (Object[] fila : filas) {
                    Object[] filaModelo = fila.clone();
                    if (filaModelo[1] instanceof Date) {
                        filaModelo[1] = formato.format((Date) filaModelo[1]);
                    }
                    if (filaModelo[4] instanceof Date) {
                        filaModelo[4] = formato.format((Date) filaModelo[4]);
                    }
                    modelo.addRow(filaModelo);
                }
                return modelo;
            }

            @Override
            protected void done() {
                try {
                    tabla_consultas.setModel(get());
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(VentanaAltasConsultas.this,
                            "No se pudo cargar la agenda de consultas.");
                }
            }
        };
        hilo.execute();
    }

    private Date convertirFecha(String texto) throws ParseException {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        formato.setLenient(false);
        return formato.parse(texto.trim());
    }

    private Time obtenerHora() {
        int hora = (Integer) jSpinner1.getValue();
        int minuto = (Integer) jSpinner2.getValue();
        String amPm = String.valueOf(jSpinner3.getValue());
        if ("PM".equals(amPm) && hora != 12) {
            hora += 12;
        }
        if ("AM".equals(amPm) && hora == 12) {
            hora = 0;
        }
        return Time.valueOf(String.format("%02d:%02d:00", hora, minuto));
    }

    private void guardarConsulta() {
        int idCliente = CatalogoConsultas.idSeleccionado(combo_cliente);
        int idFotografo = CatalogoConsultas.idSeleccionado(combo_fotografo);
        int idPaquete = CatalogoConsultas.idSeleccionado(combo_paquete);
        String servicio = String.valueOf(combo_servicio.getSelectedItem());
        String locacion = caja_locacion.getText().trim();

        if (idCliente <= 0 || idFotografo <= 0 || idPaquete <= 0
                || locacion.isEmpty()
                || caja_fecha_consulta.getText().trim().isEmpty()
                || caja_fecha_evento.getText().trim().isEmpty()
                || caja_estimacion.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa los campos obligatorios.");
            return;
        }

        Date fechaConsulta;
        Date fechaEvento;
        double estimacion;
        Time hora;
        try {
            fechaConsulta = convertirFecha(caja_fecha_consulta.getText());
            fechaEvento = convertirFecha(caja_fecha_evento.getText());
            hora = obtenerHora();
            String textoEstimacion = caja_estimacion.getText().replace("$", "").replace(" ", "");
            if (textoEstimacion.contains(",") && textoEstimacion.contains(".")) {
                textoEstimacion = textoEstimacion.replace(",", "");
            } else {
                textoEstimacion = textoEstimacion.replace(",", ".");
            }
            estimacion = Double.parseDouble(textoEstimacion);
        } catch (ParseException | NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Revisa las fechas y la estimacion.");
            return;
        }

        if (fechaEvento.before(fechaConsulta)) {
            JOptionPane.showMessageDialog(this,
                    "La fecha del evento no puede ser anterior a la fecha de consulta.");
            return;
        }

        if (estimacion <= 0) {
            JOptionPane.showMessageDialog(this, "La estimacion debe ser mayor que cero.");
            return;
        }

        Consulta consulta = new Consulta();
        consulta.setFechaConsulta(new java.sql.Date(fechaConsulta.getTime()));
        consulta.setIdCliente(idCliente);
        consulta.setServicioSolicitado(servicio);
        consulta.setFechaEventoSolicitado(new java.sql.Date(fechaEvento.getTime()));
        consulta.setHoraEventoSolicitado(hora);
        consulta.setLocacion(locacion);
        consulta.setIdFotografoTentativo(idFotografo);
        consulta.setIdPaqueteTentativo(idPaquete);
        consulta.setEstimacion(estimacion);

        boolean guardado = new ConsultaDAO().agregarConsultaEvento(consulta);

        if (guardado) {
            JOptionPane.showMessageDialog(this, "Consulta guardada correctamente.");
            limpiarCampos();
            cargarTablaConsultas();
        } else {
            JOptionPane.showMessageDialog(this,
                    "No se pudo guardar. Revisa que el fotografo este disponible en esa fecha y hora.");
        }
    }

    private void limpiarCampos() {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        caja_fecha_consulta.setText(formato.format(new Date()));
        caja_fecha_evento.setText("");
        caja_locacion.setText("");
        caja_estimacion.setText("");

        combo_cliente.setSelectedIndex(-1);

        if (combo_servicio.getItemCount() > 0) {
            combo_servicio.setSelectedIndex(0);
        }

        combo_fotografo.setSelectedIndex(-1);
        combo_paquete.setSelectedIndex(-1);

        jSpinner1.setValue(12);
        jSpinner2.setValue(0);
        jSpinner3.setValue("AM");

        caja_fecha_consulta.requestFocus();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_guardar;
    private javax.swing.JButton btn_regresar;
    private javax.swing.JButton btn_restablecer;
    private javax.swing.JFormattedTextField caja_estimacion;
    private javax.swing.JFormattedTextField caja_fecha_consulta;
    private javax.swing.JFormattedTextField caja_fecha_evento;
    private javax.swing.JTextField caja_locacion;
    private javax.swing.JComboBox combo_cliente;
    private javax.swing.JComboBox combo_fotografo;
    private javax.swing.JComboBox combo_paquete;
    private javax.swing.JComboBox combo_servicio;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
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
