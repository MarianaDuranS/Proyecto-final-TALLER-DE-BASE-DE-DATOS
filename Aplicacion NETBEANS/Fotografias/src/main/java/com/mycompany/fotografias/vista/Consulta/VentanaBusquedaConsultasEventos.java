package com.mycompany.fotografias.vista.Consulta;
import com.mycompany.fotografias.controlador.ConsultaDAO;
import com.mycompany.fotografias.modelo.Consulta;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.JFormattedTextField;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class VentanaBusquedaConsultasEventos extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VentanaBusquedaConsultasEventos.class.getName());

    public VentanaBusquedaConsultasEventos() {
        initComponents();
        configurarCamposFormato();
        cargarCatalogos();
        configurarTabulacion();
        configurarRadios();
        cargarTablaConsultas(
                new ConsultaDAO().obtenerTodasLasConsultasEventos());

        btn_buscar.addActionListener(e -> buscarConsultas());
        btn_restablecer.addActionListener(e -> limpiarCampos());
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
        caja_fecha_consulta.setFormatterFactory(null);
        caja_fecha_evento.setFormatterFactory(null);
        caja_estimacion.setFormatterFactory(null);

        caja_fecha_consulta.setFocusLostBehavior(JFormattedTextField.PERSIST);
        caja_fecha_evento.setFocusLostBehavior(JFormattedTextField.PERSIST);
        caja_estimacion.setFocusLostBehavior(JFormattedTextField.PERSIST);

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
    
    private void configurarRadios() {
        buttonGroup1.add(rbtn_id_consulta);
        buttonGroup1.add(rbtn_fecha_consulta);
        buttonGroup1.add(rbtn_id_cliente);
        buttonGroup1.add(rbtn_servicio);
        buttonGroup1.add(rbtn_fecha_evento);
        buttonGroup1.add(rbtn_hora_evento);
        buttonGroup1.add(rbtn_locacion);
        buttonGroup1.add(rbtn_id_fotografo);
        buttonGroup1.add(rbtn_id_paquete);
        buttonGroup1.add(rbtn_estimacion);
        buttonGroup1.add(radiobtn_mostrar_todos);

        rbtn_id_consulta.addActionListener(e -> actualizarCampos());
        rbtn_fecha_consulta.addActionListener(e -> actualizarCampos());
        rbtn_id_cliente.addActionListener(e -> actualizarCampos());
        rbtn_servicio.addActionListener(e -> actualizarCampos());
        rbtn_fecha_evento.addActionListener(e -> actualizarCampos());
        rbtn_hora_evento.addActionListener(e -> actualizarCampos());
        rbtn_locacion.addActionListener(e -> actualizarCampos());
        rbtn_id_fotografo.addActionListener(e -> actualizarCampos());
        rbtn_id_paquete.addActionListener(e -> actualizarCampos());
        rbtn_estimacion.addActionListener(e -> actualizarCampos());
        radiobtn_mostrar_todos.addActionListener(e -> actualizarCampos());

        radiobtn_mostrar_todos.setSelected(true);
        actualizarCampos();
    }

    private void actualizarCampos() {
        caja_id_consulta.setEditable(rbtn_id_consulta.isSelected());
        caja_fecha_consulta.setEditable(rbtn_fecha_consulta.isSelected());
        combo_cliente.setEnabled(rbtn_id_cliente.isSelected());
        combo_servicio.setEnabled(rbtn_servicio.isSelected());
        caja_fecha_evento.setEditable(rbtn_fecha_evento.isSelected());

        jSpinner1.setEnabled(rbtn_hora_evento.isSelected());
        jSpinner2.setEnabled(rbtn_hora_evento.isSelected());
        jSpinner3.setEnabled(rbtn_hora_evento.isSelected());

        caja_locacion.setEditable(rbtn_locacion.isSelected());
        combo_fotografo.setEnabled(rbtn_id_fotografo.isSelected());
        combo_paquete.setEnabled(rbtn_id_paquete.isSelected());
        caja_estimacion.setEditable(rbtn_estimacion.isSelected());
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

    private void buscarConsultas() {
        List<Consulta> todas = new ConsultaDAO()
                .obtenerTodasLasConsultasEventos();
        List<Consulta> resultados = new ArrayList<>();

        if (radiobtn_mostrar_todos.isSelected()) {
            cargarTablaConsultas(todas);
            return;
        }

        if (rbtn_id_consulta.isSelected()) {
            int idConsulta;

            try {
                idConsulta = Integer.parseInt(
                        caja_id_consulta.getText().trim());

                if (idConsulta <= 0) {
                    throw new NumberFormatException();
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this,
                        "Escribe un ID de consulta válido.");
                caja_id_consulta.requestFocus();
                return;
            }

            for (Consulta c : todas) {
                if (c.getIdConsulta() == idConsulta) {
                    resultados.add(c);
                }
            }

        } else if (rbtn_fecha_consulta.isSelected()) {
            java.sql.Date fecha = convertirFecha(
                    caja_fecha_consulta.getText().trim());

            if (fecha == null) {
                JOptionPane.showMessageDialog(this,
                        "Escribe la fecha de consulta con formato dd/mm/aaaa.");
                caja_fecha_consulta.requestFocus();
                return;
            }

            for (Consulta c : todas) {
                if (fecha.equals(c.getFechaConsulta())) {
                    resultados.add(c);
                }
            }

        } else if (rbtn_id_cliente.isSelected()) {
            int idCliente = CatalogoConsultas.idSeleccionado(combo_cliente);

            if (idCliente <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Selecciona un cliente.");
                return;
            }

            for (Consulta c : todas) {
                if (c.getIdCliente() == idCliente) {
                    resultados.add(c);
                }
            }

        } else if (rbtn_servicio.isSelected()) {
            if (combo_servicio.getSelectedIndex() < 0) {
                JOptionPane.showMessageDialog(this,
                        "Selecciona un servicio.");
                return;
            }

            String servicio = String.valueOf(
                    combo_servicio.getSelectedItem());

            for (Consulta c : todas) {
                if (servicio.equals(c.getServicioSolicitado())) {
                    resultados.add(c);
                }
            }

        } else if (rbtn_fecha_evento.isSelected()) {
            java.sql.Date fecha = convertirFecha(
                    caja_fecha_evento.getText().trim());

            if (fecha == null) {
                JOptionPane.showMessageDialog(this,
                        "Escribe la fecha del evento con formato dd/mm/aaaa.");
                caja_fecha_evento.requestFocus();
                return;
            }

            for (Consulta c : todas) {
                if (fecha.equals(c.getFechaEventoSolicitado())) {
                    resultados.add(c);
                }
            }

        } else if (rbtn_hora_evento.isSelected()) {
            java.sql.Time hora = obtenerHora();

            for (Consulta c : todas) {
                if (hora.equals(c.getHoraEventoSolicitado())) {
                    resultados.add(c);
                }
            }

        } else if (rbtn_locacion.isSelected()) {
            String locacion = caja_locacion.getText().trim().toLowerCase();

            if (locacion.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Escribe una locacion.");
                caja_locacion.requestFocus();
                return;
            }

            for (Consulta c : todas) {
                if (c.getLocacion() != null
                        && c.getLocacion().toLowerCase().contains(locacion)) {
                    resultados.add(c);
                }
            }

        } else if (rbtn_id_fotografo.isSelected()) {
            int idFotografo = CatalogoConsultas.idSeleccionado(combo_fotografo);

            if (idFotografo <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Selecciona un fotografo.");
                return;
            }

            for (Consulta c : todas) {
                if (c.getIdFotografoTentativo() == idFotografo) {
                    resultados.add(c);
                }
            }

        } else if (rbtn_id_paquete.isSelected()) {
            int idPaquete = CatalogoConsultas.idSeleccionado(combo_paquete);

            if (idPaquete <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Selecciona un paquete.");
                return;
            }

            for (Consulta c : todas) {
                if (c.getIdPaqueteTentativo() == idPaquete) {
                    resultados.add(c);
                }
            }

        } else if (rbtn_estimacion.isSelected()) {
            double estimacion;

            try {
                estimacion = Double.parseDouble(
                        caja_estimacion.getText().trim().replace(",", "."));

                if (estimacion <= 0) {
                    throw new NumberFormatException();
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this,
                        "La estimacion debe ser un numero mayor que cero.");
                caja_estimacion.requestFocus();
                return;
            }

            for (Consulta c : todas) {
                if (Math.abs(c.getEstimacion() - estimacion) < 0.01) {
                    resultados.add(c);
                }
            }
        }

        cargarTablaConsultas(resultados);

        if (resultados.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No se encontraron consultas con ese criterio.");
        }
    }

    private void limpiarCampos() {
        caja_id_consulta.setText("");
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

        radiobtn_mostrar_todos.setSelected(true);
        actualizarCampos();
        cargarTablaConsultas(
                new ConsultaDAO().obtenerTodasLasConsultasEventos());
    }

    private void cargarTablaConsultas(List<Consulta> consultas) {
        DefaultTableModel modelo = new DefaultTableModel(
                new String[]{"ID Consulta", "Fecha Consulta", "ID Cliente",
                    "Servicio", "Fecha Evento", "Hora Evento", "Locacion",
                    "ID Fotografo", "ID Paquete", "Estimacion"}, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");

        for (Consulta c : consultas) {
            modelo.addRow(new Object[]{
                c.getIdConsulta(),
                formato.format(c.getFechaConsulta()),
                c.getIdCliente(),
                c.getServicioSolicitado(),
                formato.format(c.getFechaEventoSolicitado()),
                c.getHoraEventoSolicitado(),
                c.getLocacion(),
                c.getIdFotografoTentativo(),
                c.getIdPaqueteTentativo(),
                String.format(Locale.US, "%.2f", c.getEstimacion())
            });
        }

        tabla_consultas.setModel(modelo);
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
