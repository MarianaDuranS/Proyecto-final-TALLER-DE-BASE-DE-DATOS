package com.mycompany.fotografias.vista.Consulta;

import com.mycompany.fotografias.controlador.ClienteDAO;
import com.mycompany.fotografias.controlador.ConsultaDAO;
import com.mycompany.fotografias.controlador.FotografoDAO;
import com.mycompany.fotografias.controlador.PaqueteDAO;
import com.mycompany.fotografias.modelo.Cliente;
import com.mycompany.fotografias.modelo.Consulta;
import com.mycompany.fotografias.modelo.Fotografo;
import com.mycompany.fotografias.modelo.Paquete;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;

public final class CatalogoConsultas {

    public static final String[] SERVICIOS = {
        "Boda",
        "Graduacion",
        "Premiacion",
        "Conferencia",
        "Recepcion",
        "Retrato Individual",
        "Retrato Familiar",
        "Retrato Grupal",
        "Otro"
    };

    private CatalogoConsultas() {
    }

    public static void cargarClientes(JComboBox<ItemCombo> combo) {
        DefaultComboBoxModel<ItemCombo> modelo = new DefaultComboBoxModel<>();
        try {
            List<Cliente> clientes = new ClienteDAO().obtenerTodosLosClientes();
            for (Cliente cliente : clientes) {
                modelo.addElement(new ItemCombo(cliente.getIdCliente(),
                        cliente.getIdCliente() + " - " + unir(cliente.getNombre(), cliente.getPrimerAp(), cliente.getSegundoAp())));
            }
        } catch (RuntimeException e) {
            modelo.removeAllElements();
        }
        agregarMensajeSiVacio(modelo, "No hay clientes registrados");
        combo.setModel(modelo);
    }

    public static void cargarFotografos(JComboBox<ItemCombo> combo) {
        DefaultComboBoxModel<ItemCombo> modelo = new DefaultComboBoxModel<>();
        try {
            List<Fotografo> fotografos = new FotografoDAO().obtenerTodosLosFotografos();
            for (Fotografo fotografo : fotografos) {
                modelo.addElement(new ItemCombo(fotografo.getIdFotografo(),
                        fotografo.getIdFotografo() + " - " + unir(fotografo.getNombre(), fotografo.getPrimerAp(), fotografo.getSegundoAp())));
            }
        } catch (RuntimeException e) {
            modelo.removeAllElements();
        }
        agregarMensajeSiVacio(modelo, "No hay fotógrafos registrados");
        combo.setModel(modelo);
    }

    public static void cargarPaquetes(JComboBox<ItemCombo> combo) {
        DefaultComboBoxModel<ItemCombo> modelo = new DefaultComboBoxModel<>();
        try {
            List<Paquete> paquetes = new PaqueteDAO().obtenerTodosLosPaquetes();
            for (Paquete paquete : paquetes) {
                modelo.addElement(new ItemCombo(paquete.getNumPaquete(),
                        paquete.getNumPaquete() + " - " + paquete.getDescripcion()));
            }
        } catch (RuntimeException e) {
            modelo.removeAllElements();
        }
        agregarMensajeSiVacio(modelo, "No hay paquetes registrados");
        combo.setModel(modelo);
    }

    public static void cargarServicios(JComboBox<String> combo) {
        combo.setModel(new DefaultComboBoxModel<>(SERVICIOS));
    }

    public static void cargarConsultas(JComboBox<ItemCombo> combo) {
        DefaultComboBoxModel<ItemCombo> modelo = new DefaultComboBoxModel<>();
        try {
            List<Consulta> consultas = new ConsultaDAO().obtenerTodasLasConsultasEventos();
            for (Consulta consulta : consultas) {
                modelo.addElement(new ItemCombo(consulta.getIdConsulta(),
                        consulta.getIdConsulta() + " - " + consulta.getFechaConsulta() + " - " + consulta.getServicioSolicitado()));
            }
        } catch (RuntimeException e) {
            modelo.removeAllElements();
        }
        agregarMensajeSiVacio(modelo, "No hay consultas registradas");
        combo.setModel(modelo);
    }

    public static void seleccionarPorId(JComboBox<ItemCombo> combo, int id) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            ItemCombo item = combo.getItemAt(i);
            if (item != null && item.getId() == id) {
                combo.setSelectedIndex(i);
                return;
            }
        }
    }

    public static int idSeleccionado(JComboBox<ItemCombo> combo) {
        ItemCombo item = combo.getItemAt(combo.getSelectedIndex());
        return item == null ? -1 : item.getId();
    }

    private static void agregarMensajeSiVacio(DefaultComboBoxModel<ItemCombo> modelo, String mensaje) {
        if (modelo.getSize() == 0) {
            modelo.addElement(new ItemCombo(-1, mensaje));
        }
    }

    private static String unir(String... partes) {
        StringBuilder texto = new StringBuilder();
        for (String parte : partes) {
            if (parte != null && !parte.trim().isEmpty()) {
                if (texto.length() > 0) {
                    texto.append(' ');
                }
                texto.append(parte.trim());
            }
        }
        return texto.toString();
    }
}
