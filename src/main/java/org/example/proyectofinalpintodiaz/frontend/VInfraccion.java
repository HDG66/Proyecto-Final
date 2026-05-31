package org.example.proyectofinalpintodiaz.frontend;

import com.toedter.calendar.JDateChooser;
import org.example.proyectofinalpintodiaz.ProyectoFinalPintoDiazApplication;
import org.example.proyectofinalpintodiaz.entities.*;
import org.example.proyectofinalpintodiaz.services.*;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.boot.SpringApplication;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/*
 Esta clase nos permite gestionar las:
 Actas de constatación, Infracciones, Conductores, Vehículos, Rutas, Organizaciones Estatales y Autoridades de Constatación de la Base de Datos de db_infraccion.
*/

public class VInfraccion {
    //Paneles:
        private JPanel MainPanel;
        private JPanel SecondaryPanel;

    //Acta:
        //Campos de texto de Acta:
        public JTextField jT1Acta;
        public JTextField jT3Acta;
        public JTextField jT4Acta;
        public JTextField jT5Acta;
        public JTextField jT6Acta;

        //Botones de Acta:
        private JButton enviarBtnActa;
        private JButton borrarBtnActa;
        private JButton actualizarBtnActa;
        private JButton mostrarUnoBtnActa;
        private JButton mostrarTodosBtnActa;

        //Date Chooser de Acta:
        public JDateChooser jDC1Acta;
        public JDateChooser jDC2Acta;

        private void createUIComponents() {
            jDC1Acta = new JDateChooser();
            jDC2Acta = new JDateChooser();
        }

        //Combo box de Acta:
        private JComboBox jCB1Acta;
        private JComboBox jCB2Acta;
        private JComboBox jCB3Acta;
        private JComboBox jCB4Acta;
        private JComboBox jCB5Acta;
        private JComboBox jCB6Acta;

    //Autoridad:
        //Campos de texto de Autoridad:
        public JTextField jT1Aut;
        public JTextField jT2Aut;
        public JTextField jT3Aut;
        public JTextField jT4Aut;
        public JTextField jT5Aut;

        //Botones de Autoridad:
        private JButton enviarBtnAut;
        private JButton borrarBtnAut;
        private JButton actualizarBtnAut;
        private JButton mostrarUnoBtnAut;
        private JButton mostrarTodosBtnAut;

    //Conductor:
        //Campos de texto de Conductor:
        public JTextField jT1Conductor;
        public JTextField jT2Conductor;
        public JTextField jT3Conductor;
        public JTextField jT4Conductor;

        //Botones de Conductor:
        private JButton enviarBtnConductor;
        private JButton borrarBtnConductor;
        private JButton actualizarBtnConductor;
        private JButton mostrarUnoBtnConductor;
        private JButton mostrarTodosBtnConductor;

    //Infracciones:
        //Campos de texto de Infracciones:
        public JTextField jT1Infraccion;
        public JTextField jT2Infraccion;
        public JTextField jT3Infraccion;
        public JTextField jT4Infraccion;
        public JTextField jT5Infraccion;

        //Botones de Infracciones:
        private JButton enviarBtnInfraccion;
        private JButton borrarBtnInfraccion;
        private JButton actualizarBtnInfraccion;
        private JButton mostrarUnoBtnInfraccion;
        private JButton mostrarTodosBtnInfraccion;

    //Organización:
        //Campos de texto de Organización:
        public JTextField jT1Org;
        public JTextField jT2Org;
        public JTextField jT3Org;

        //Botones de Organización:
        private JButton enviarBtnOrg;
        private JButton borrarBtnOrg;
        private JButton actualizarBtnOrg;
        private JButton mostrarUnoBtnOrg;
        private JButton mostrarTodosBtnOrg;

    //Ruta:
        //Campos de texto de Ruta:
        public JTextField jT1Ruta;
        public JTextField jT2Ruta;
        public JTextField jT3Ruta;

        //Botones de Ruta:
        private JButton enviarBtnRuta;
        private JButton borrarBtnRuta;
        private JButton actualizarBtnRuta;
        private JButton mostrarUnoBtnRuta;
        private JButton mostrarTodosBtnRuta;

    //Vehículo:
        //Campos de texto de Vehículo:
        public JTextField jT1Vehiculo;
        public JTextField jT2Vehiculo;
        public JTextField jT3Vehiculo;
        public JTextField jT4Vehiculo;
        public JTextField jT5Vehiculo;

        //Botones de Vehículo:
        private JButton enviarBtnVehiculo;
        private JButton borrarBtnVehiculo;
        private JButton actualizarBtnVehiculo;
        private JButton mostrarUnoBtnVehiculo;
        private JButton mostrarTodosBtnVehiculo;

    //Servicios:
        private ActaDeContactacionServiceImpl actSer;
        private AutoridadDeConstatacionServiceImpl autSer;
        private ConductorServiceImpl contSer;
        private LicenciasServiceImpl licSer;
        private InfraccionServiceImpl infSer;
        private MarcaServiceImpl marcSer;
        private OrganizacionEstatalServiceImpl orgSer;
        private RutaServiceImpl rutSer;
        private TipoDeInfraccionServiceImpl tipInfSer;
        private VehiculoServiceImpl vehiSer;

    //Es el constructor de la clase, el mismo inicializa los servicios, carga los ComboBoxes y configura los ActionListeners de la GUI
    public VInfraccion(ActaDeContactacionServiceImpl actSer, AutoridadDeConstatacionServiceImpl autSer, ConductorServiceImpl contSer, LicenciasServiceImpl licSer, InfraccionServiceImpl infSer, MarcaServiceImpl marcSer, OrganizacionEstatalServiceImpl orgSer, RutaServiceImpl rutSer, TipoDeInfraccionServiceImpl tipInfSer, VehiculoServiceImpl vehiSer) {

        this.actSer = actSer;
        this.autSer = autSer;
        this.contSer = contSer;
        this.licSer = licSer;
        this.infSer = infSer;
        this.marcSer = marcSer;
        this.orgSer = orgSer;
        this.rutSer = rutSer;
        this.tipInfSer = tipInfSer;
        this.vehiSer = vehiSer;

        cargarComboInfracciones();
        cargarComboLicencias();
        cargarComboRuta();
        cargarComboOrganizacion();
        cargarComboAutoridad();
        cargarComboVehiculo();

        //Acta de contactación:
            enviarBtnActa.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    try {
                        Date fechaL = jDC1Acta.getDate();
                        Date fechaVto = jDC2Acta.getDate();
                        DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm");
                        LocalTime hora = LocalTime.parse(jT3Acta.getText(), formato);
                        String lugar = jT4Acta.getText();
                        String obser = jT5Acta.getText();
                        long id = Long.parseLong(jT6Acta.getText());

                        ActaDeContactacion act = new ActaDeContactacion();
                        act.setFechaDeLabrado(fechaL);
                        act.setFechaVtoPagoVolun(fechaVto);
                        act.setHoraDeLabrado(hora);
                        act.setLugarDeConstatacion(lugar);
                        act.setObservaciones(obser);

                        //Infraccion
                        Infraccion inf = (Infraccion) jCB1Acta.getSelectedItem();

                        ArrayList<Infraccion> listaInf = new ArrayList<Infraccion>();
                        listaInf.add(inf);
                        act.setInfracciones(listaInf);

                        infSer.update(id, inf);

                        //Licencias
                        Licencias lic = (Licencias) jCB2Acta.getSelectedItem();
                        act.setLicencias(lic);

                        //Ruta
                        Ruta rut = (Ruta) jCB3Acta.getSelectedItem();
                        act.setRuta(rut);

                        //Organizacion
                        OrganizacionEstatal org = (OrganizacionEstatal) jCB4Acta.getSelectedItem();
                        act.setOrganizacionEstatal(org);

                        //Autoridad:
                        AutoridadDeConstatacion aut = (AutoridadDeConstatacion) jCB5Acta.getSelectedItem();
                        act.setAutoridadDeConstatacion(aut);

                        //Vehiculo:
                        Vehiculo vehi = (Vehiculo) jCB6Acta.getSelectedItem();
                        act.setVehiculo(vehi);

                        actSer.save(act);

                        JOptionPane.showMessageDialog(null, "Datos enviados!");
                    } catch (NumberFormatException x) {
                        JOptionPane.showMessageDialog(null, "Llene todas las casillas!");
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            });
            borrarBtnActa.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try{
                        long id = Long.parseLong(jT6Acta.getText());
                        actSer.delete(id);

                        JOptionPane.showMessageDialog(null, "Datos eliminados!");
                    }catch(NumberFormatException  x){
                        JOptionPane.showMessageDialog(null, "Escriba la id!");
                    } catch (Exception ex) {
                        throw new RuntimeException(ex);
                    }
                }
            });
            actualizarBtnActa.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    try {
                        Date fechaL = jDC1Acta.getDate();
                        Date fechaVto = jDC2Acta.getDate();
                        DateTimeFormatter formato = DateTimeFormatter.ofPattern("HH:mm");
                        LocalTime hora = LocalTime.parse(jT3Acta.getText(), formato);
                        String lugar = jT4Acta.getText();
                        String obser = jT5Acta.getText();
                        long id = Long.parseLong(jT6Acta.getText());

                        ActaDeContactacion act = actSer.findById(id);
                        act.setFechaDeLabrado(fechaL);
                        act.setFechaVtoPagoVolun(fechaVto);
                        act.setHoraDeLabrado(hora);
                        act.setLugarDeConstatacion(lugar);
                        act.setObservaciones(obser);

                        //Infraccion
                        Infraccion inf = (Infraccion) jCB1Acta.getSelectedItem();

                        ArrayList<Infraccion> listaInf = new ArrayList<Infraccion>();
                        listaInf.add(inf);
                        act.setInfracciones(listaInf);

                        infSer.update(id, inf);

                        //Licencias
                        Licencias lic = (Licencias) jCB2Acta.getSelectedItem();
                        act.setLicencias(lic);

                        //Ruta
                        Ruta rut = (Ruta) jCB3Acta.getSelectedItem();
                        act.setRuta(rut);

                        //Organizacion
                        OrganizacionEstatal org = (OrganizacionEstatal) jCB4Acta.getSelectedItem();
                        act.setOrganizacionEstatal(org);

                        //Autoridad:
                        AutoridadDeConstatacion aut = (AutoridadDeConstatacion) jCB5Acta.getSelectedItem();
                        act.setAutoridadDeConstatacion(aut);

                        //Vehiculo:
                        Vehiculo vehi = (Vehiculo) jCB6Acta.getSelectedItem();
                        act.setVehiculo(vehi);

                        actSer.update(id, act);

                        JOptionPane.showMessageDialog(null, "Datos enviados!");
                    } catch (NumberFormatException x) {
                        JOptionPane.showMessageDialog(null, "Llene todas las casillas!");
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            });
            mostrarUnoBtnActa.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        long id = Long.parseLong(jT6Acta.getText());

                        ActaDeContactacion act = actSer.findById(id);

                        JOptionPane.showMessageDialog(null,
                                "Los datos del acta de contactación son: " + act.toString()
                        );
                    }catch(NumberFormatException  x){
                        JOptionPane.showMessageDialog(null, "Escriba la id!");
                    }catch(NullPointerException x){
                        JOptionPane.showMessageDialog(null, "Esa id no esta presente en la base de datos!");
                    }
                }
            });
            mostrarTodosBtnActa.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        ArrayList<ActaDeContactacion> acts = (ArrayList<ActaDeContactacion>) actSer.findAll();

                        int i = 1;
                        for (ActaDeContactacion act : acts) {
                            JOptionPane.showMessageDialog(null, "Acta de Contactación " + i + ": " + act.toString());
                            i++;
                        }
                    } catch (Exception ex) {
                        throw new RuntimeException(ex);
                    }
                }
            });

        //Infracción:
            enviarBtnInfraccion.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    try {
                        float imp = Float.parseFloat(jT1Infraccion.getText());
                        String desp = jT2Infraccion.getText();
                        String grav = jT3Infraccion.getText();
                        float porc = Float.parseFloat(jT4Infraccion.getText());

                        Infraccion inf = new Infraccion();
                        inf.setImporteInfraccion(imp);
                        inf.setDescripInfraccion(desp);
                        infSer.save(inf);

                        TipoDeInfraccion tipInf = new TipoDeInfraccion();
                        tipInf.setImporteAsignadoInfraccion(imp);
                        tipInf.setDescripInfraccion(desp);
                        tipInf.setTipoGravedad(grav);
                        tipInf.setPorcentajeDescuento(porc);
                        tipInf.setInfraccion(inf);
                        tipInfSer.save(tipInf);

                        JOptionPane.showMessageDialog(null, "Datos enviados!");
                    } catch (NumberFormatException x) {
                        JOptionPane.showMessageDialog(null, "Llene todas las casillas!");
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            });
            borrarBtnInfraccion.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try{
                        long id = Long.parseLong(jT5Infraccion.getText());
                        tipInfSer.delete(id);
                        infSer.delete(id);

                        JOptionPane.showMessageDialog(null, "Datos eliminados!");
                    }catch(NumberFormatException  x){
                        JOptionPane.showMessageDialog(null, "Escriba la id!");
                    } catch (Exception ex) {
                        throw new RuntimeException(ex);
                    }
                }
            });
            actualizarBtnInfraccion.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    try {
                        float imp = Float.parseFloat(jT1Infraccion.getText());
                        String desp = jT2Infraccion.getText();
                        String grav = jT3Infraccion.getText();
                        float porc = Float.parseFloat(jT4Infraccion.getText());
                        long id = Long.parseLong(jT5Infraccion.getText());

                        Infraccion inf = infSer.findById(id);
                        inf.setImporteInfraccion(imp);
                        inf.setDescripInfraccion(desp);
                        infSer.update(id, inf);

                        TipoDeInfraccion tipInf = tipInfSer.findById(id);
                        tipInf.setImporteAsignadoInfraccion(imp);
                        tipInf.setDescripInfraccion(desp);
                        tipInf.setTipoGravedad(grav);
                        tipInf.setPorcentajeDescuento(porc);
                        tipInf.setInfraccion(inf);
                        tipInfSer.update(id, tipInf);

                        JOptionPane.showMessageDialog(null, "Datos enviados!");
                    } catch (NumberFormatException x) {
                        JOptionPane.showMessageDialog(null, "Llene todas las casillas!");
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            });
            mostrarUnoBtnInfraccion.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        long id = Long.parseLong(jT5Infraccion.getText());

                        TipoDeInfraccion tipInf = tipInfSer.findById(id);

                        JOptionPane.showMessageDialog(null,
                                "Los datos de la infracción son: " + tipInf.toStringTipInf()
                        );
                    }catch(NumberFormatException  x){
                        JOptionPane.showMessageDialog(null, "Escriba la id!");
                    }catch(NullPointerException x){
                        JOptionPane.showMessageDialog(null, "Esa id no esta presente en la base de datos!");
                    }
                }
            });
            mostrarTodosBtnInfraccion.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        ArrayList<TipoDeInfraccion> tipInfs = (ArrayList<TipoDeInfraccion>) tipInfSer.findAll();

                        int i = 1;
                        for (TipoDeInfraccion tipInf : tipInfs) {
                            JOptionPane.showMessageDialog(null, "Infracción " + i + ": " + tipInf.toStringTipInf());
                            i++;
                        }
                    } catch (Exception ex) {
                        throw new RuntimeException(ex);
                    }
                }
            });

        //Ruta:
            enviarBtnRuta.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    try {
                        String nombre = jT1Ruta.getText();
                        String km = jT2Ruta.getText();

                        Ruta rut = new Ruta();
                        rut.setNombreRuta(nombre);
                        rut.setKmRuta(km);

                        rutSer.save(rut);

                        JOptionPane.showMessageDialog(null, "Datos enviados!");
                    } catch (NumberFormatException x) {
                        JOptionPane.showMessageDialog(null, "Llene todas las casillas!");
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            });
            borrarBtnRuta.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try{
                        long id = Long.parseLong(jT3Ruta.getText());
                        rutSer.delete(id);

                        JOptionPane.showMessageDialog(null, "Datos eliminados!");
                    }catch(NumberFormatException  x){
                        JOptionPane.showMessageDialog(null, "Escriba la id!");
                    } catch (Exception ex) {
                        throw new RuntimeException(ex);
                    }
                }
            });
            actualizarBtnRuta.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    try {
                        String nombre = jT1Ruta.getText();
                        String km = jT2Ruta.getText();
                        long id = Long.parseLong(jT3Ruta.getText());

                        Ruta rut = rutSer.findById(id);
                        rut.setNombreRuta(nombre);
                        rut.setKmRuta(km);

                        rutSer.update(id, rut);

                        JOptionPane.showMessageDialog(null, "Datos enviados!");
                    } catch (NumberFormatException x) {
                        JOptionPane.showMessageDialog(null, "Llene todas las casillas!");
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            });
            mostrarUnoBtnRuta.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        long id = Long.parseLong(jT3Ruta.getText());

                        Ruta rut = rutSer.findById(id);

                        JOptionPane.showMessageDialog(null,
                                "Los datos de la Ruta son: " + rut.toStringRut()
                        );
                    }catch(NumberFormatException  x){
                        JOptionPane.showMessageDialog(null, "Escriba la id!");
                    }catch(NullPointerException x){
                        JOptionPane.showMessageDialog(null, "Esa id no esta presente en la base de datos!");
                    }
                }
            });
            mostrarTodosBtnRuta.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        ArrayList<Ruta> ruts = (ArrayList<Ruta>) rutSer.findAll();

                        int i = 1;
                        for (Ruta rut : ruts) {
                            JOptionPane.showMessageDialog(null, "Ruta " + i + ": " + rut.toStringRut());
                            i++;
                        }
                    } catch (Exception ex) {
                        throw new RuntimeException(ex);
                    }
                }
            });

        //Conductor:
            enviarBtnConductor.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    try {
                        String nombre = jT1Conductor.getText();
                        String apellido = jT2Conductor.getText();
                        String domi = jT3Conductor.getText();

                        Conductor con = new Conductor();
                        con.setNombre(nombre);
                        con.setApellido(apellido);
                        con.setDomicilio(domi);

                        contSer.save(con);

                        Licencias lic = new Licencias();
                        lic.setConductor(con);

                        licSer.save(lic);

                        JOptionPane.showMessageDialog(null, "Datos enviados!");
                    } catch (NumberFormatException x) {
                        JOptionPane.showMessageDialog(null, "Llene todas las casillas!");
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }

            });

            borrarBtnConductor.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try{
                        long id = Long.parseLong(jT4Conductor.getText());
                        contSer.delete(id);
                        licSer.delete(id);

                        JOptionPane.showMessageDialog(null, "Datos eliminados!");
                    }catch(NumberFormatException  x){
                        JOptionPane.showMessageDialog(null, "Escriba la id!");
                    } catch (Exception ex) {
                        throw new RuntimeException(ex);
                    }
                }
            });

            actualizarBtnConductor.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    try {
                        String nombre = jT1Conductor.getText();
                        String apellido = jT2Conductor.getText();
                        String domi = jT3Conductor.getText();
                        long id = Long.parseLong(jT4Conductor.getText());

                        Conductor con = contSer.findById(id);

                        con.setNombre(nombre);
                        con.setApellido(apellido);
                        con.setDomicilio(domi);

                        contSer.update(id, con);

                        Licencias lic = licSer.findById(id);
                        lic.setConductor(con);

                        licSer.update(id, lic);

                        JOptionPane.showMessageDialog(null, "Datos enviados!");
                    } catch (NumberFormatException x) {
                        JOptionPane.showMessageDialog(null, "Llene todas las casillas!");
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            });

            mostrarUnoBtnConductor.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        long id = Long.parseLong(jT4Conductor.getText());

                        Conductor con = contSer.findById(id);

                        JOptionPane.showMessageDialog(null,
                                "Los datos del conductor son: " + con.toStringCon()
                        );
                    }catch(NumberFormatException  x){
                        JOptionPane.showMessageDialog(null, "Escriba la id!");
                    }catch(NullPointerException x){
                        JOptionPane.showMessageDialog(null, "Esa id no esta presente en la base de datos!");
                    }
                }
            });

            mostrarTodosBtnConductor.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        ArrayList<Conductor> cons = (ArrayList<Conductor>) contSer.findAll();

                        int i = 1;
                        for (Conductor con : cons) {
                            JOptionPane.showMessageDialog(null, "Conductor " + i + ": " + con.toStringCon());
                            i++;
                        }
                    } catch (Exception ex) {
                        throw new RuntimeException(ex);
                    }
                }
            });

        //Vehiculo:
            enviarBtnVehiculo.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    try {
                        String dominio = jT1Vehiculo.getText();
                        int añoPatentamiento = Integer.parseInt(jT2Vehiculo.getText());
                        String color = jT3Vehiculo.getText();
                        String marca = jT4Vehiculo.getText();

                        Marca marc = new Marca();
                        marc.setMarcaAuto(marca);

                        Vehiculo vehi = new Vehiculo();
                        vehi.setDominio(dominio);
                        vehi.setColor(color);
                        vehi.setAñoPatentamiento(añoPatentamiento);
                        vehi.setMarca(marc);

                        vehiSer.save(vehi);
                        marcSer.save(marc);

                        JOptionPane.showMessageDialog(null, "Datos enviados!");
                    } catch (NumberFormatException x) {
                        JOptionPane.showMessageDialog(null, "Llene todas las casillas!");
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            });
            borrarBtnVehiculo.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try{
                        long id = Long.parseLong(jT5Vehiculo.getText());
                        vehiSer.delete(id);
                        marcSer.delete(id);

                        JOptionPane.showMessageDialog(null, "Datos eliminados!");
                    }catch(NumberFormatException  x){
                        JOptionPane.showMessageDialog(null, "Escriba la id!");
                    } catch (Exception ex) {
                        throw new RuntimeException(ex);
                    }
                }
            });
            actualizarBtnVehiculo.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    try {
                        String dominio = jT1Vehiculo.getText();
                        int añoPatentamiento = Integer.parseInt(jT2Vehiculo.getText());
                        String color = jT3Vehiculo.getText();
                        String marca = jT4Vehiculo.getText();
                        long id = Long.parseLong(jT5Vehiculo.getText());

                        Marca marc = new Marca();
                        marc.setMarcaAuto(marca);
                        marcSer.save(marc);

                        Vehiculo vehi = vehiSer.findById(id);
                        vehi.setDominio(dominio);
                        vehi.setColor(color);
                        vehi.setAñoPatentamiento(añoPatentamiento);
                        vehi.setMarca(marc);
                        marcSer.update(id, marc);
                        vehiSer.update(id, vehi);

                        JOptionPane.showMessageDialog(null, "Datos enviados!");
                    } catch (NumberFormatException x) {
                        JOptionPane.showMessageDialog(null, "Llene todas las casillas!");
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            });
            mostrarUnoBtnVehiculo.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        long id = Long.parseLong(jT5Vehiculo.getText());

                        Vehiculo vehi = vehiSer.findById(id);

                        JOptionPane.showMessageDialog(null,
                                "Los datos del vehiculo son: " + vehi.toStringVehi()
                        );
                    }catch(NumberFormatException  x){
                        JOptionPane.showMessageDialog(null, "Escriba la id!");
                    }catch(NullPointerException x){
                        JOptionPane.showMessageDialog(null, "Esa id no esta presente en la base de datos!");
                    }
                }
            });
            mostrarTodosBtnVehiculo.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        ArrayList<Vehiculo> vehis = (ArrayList<Vehiculo>) vehiSer.findAll();

                        int i = 1;
                        for (Vehiculo vehi : vehis) {
                            JOptionPane.showMessageDialog(null, "Vehiculo " + i + ": " + vehi.toStringVehi());
                            i++;
                        }
                    } catch (Exception ex) {
                        throw new RuntimeException(ex);
                    }
                }
            });

        //Organización Estatal:
            enviarBtnOrg.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    try {
                        String nombre = jT1Org.getText();
                        String localidad = jT2Org.getText();

                        OrganizacionEstatal org = new OrganizacionEstatal();
                        org.setNombreOrganizacion(nombre);
                        org.setLocalidad(localidad);

                        orgSer.save(org);

                        JOptionPane.showMessageDialog(null, "Datos enviados!");
                    } catch (NumberFormatException x) {
                        JOptionPane.showMessageDialog(null, "Llene todas las casillas!");
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            });
            borrarBtnOrg.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try{
                        long id = Long.parseLong(jT3Org.getText());
                        orgSer.delete(id);

                        JOptionPane.showMessageDialog(null, "Datos eliminados!");
                    }catch(NumberFormatException  x){
                        JOptionPane.showMessageDialog(null, "Escriba la id!");
                    } catch (Exception ex) {
                        throw new RuntimeException(ex);
                    }
                }
            });
            actualizarBtnOrg.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    try {
                        String nombre = jT1Org.getText();
                        String localidad = jT2Org.getText();
                        long id = Long.parseLong(jT3Org.getText());

                        OrganizacionEstatal org = orgSer.findById(id);
                        org.setNombreOrganizacion(nombre);
                        org.setLocalidad(localidad);

                        orgSer.update(id, org);

                        JOptionPane.showMessageDialog(null, "Datos enviados!");
                    } catch (NumberFormatException x) {
                        JOptionPane.showMessageDialog(null, "Llene todas las casillas!");
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            });
            mostrarUnoBtnOrg.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        long id = Long.parseLong(jT3Org.getText());

                        OrganizacionEstatal org = orgSer.findById(id);

                        JOptionPane.showMessageDialog(null,
                                "Los datos de la Organización Estatal son: " + org.toStringOrg()
                        );
                    }catch(NumberFormatException  x){
                        JOptionPane.showMessageDialog(null, "Escriba la id!");
                    }catch(NullPointerException x){
                        JOptionPane.showMessageDialog(null, "Esa id no esta presente en la base de datos!");
                    }
                }
            });
            mostrarTodosBtnOrg.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        ArrayList<OrganizacionEstatal> orgs = (ArrayList<OrganizacionEstatal>) orgSer.findAll();

                        int i = 1;
                        for (OrganizacionEstatal org : orgs) {
                            JOptionPane.showMessageDialog(null, "Organización Estatal " + i + ": " + org.toStringOrg());
                            i++;
                        }
                    } catch (Exception ex) {
                        throw new RuntimeException(ex);
                    }
                }
            });

        //Autoridad de Constatación:
            enviarBtnAut.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        JButton button = (JButton) e.getSource();
                        try {
                            int placa = Integer.parseInt(jT1Aut.getText());
                            int legajo = Integer.parseInt(jT2Aut.getText());
                            String nombre = jT3Aut.getText();
                            String apellido = jT4Aut.getText();

                            AutoridadDeConstatacion aut = new AutoridadDeConstatacion();
                            aut.setIdPlaca(placa);
                            aut.setIdLegajo(legajo);
                            aut.setNombre(nombre);
                            aut.setApellido(apellido);

                            autSer.save(aut);

                            JOptionPane.showMessageDialog(null, "Datos enviados!");
                        } catch (NumberFormatException x) {
                            JOptionPane.showMessageDialog(null, "Llene todas las casillas!");
                        } catch (Exception ex) {
                            ex.printStackTrace();
                        }
                    }
            });
            borrarBtnAut.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try{
                        long id = Long.parseLong(jT5Aut.getText());
                        autSer.delete(id);

                        JOptionPane.showMessageDialog(null, "Datos eliminados!");
                    }catch(NumberFormatException  x){
                        JOptionPane.showMessageDialog(null, "Escriba la id!");
                    } catch (Exception ex) {
                        throw new RuntimeException(ex);
                    }
                }
            });
            actualizarBtnAut.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    try {
                        int placa = Integer.parseInt(jT1Aut.getText());
                        int legajo = Integer.parseInt(jT2Aut.getText());
                        String nombre = jT3Aut.getText();
                        String apellido = jT4Aut.getText();
                        long id = Long.parseLong(jT5Aut.getText());

                        AutoridadDeConstatacion aut = autSer.findById(id);
                        aut.setIdPlaca(placa);
                        aut.setIdLegajo(legajo);
                        aut.setNombre(nombre);
                        aut.setApellido(apellido);

                        autSer.update(id, aut);

                        JOptionPane.showMessageDialog(null, "Datos enviados!");
                    } catch (NumberFormatException x) {
                        JOptionPane.showMessageDialog(null, "Llene todas las casillas!");
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                }
            });
            mostrarUnoBtnAut.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        long id = Long.parseLong(jT5Aut.getText());

                        AutoridadDeConstatacion aut = autSer.findById(id);

                        JOptionPane.showMessageDialog(null,
                                "Los datos de la autoridad de constatación son: " + aut.toStringAut()
                        );
                    }catch(NumberFormatException  x){
                        JOptionPane.showMessageDialog(null, "Escriba la id!");
                    }catch(NullPointerException x){
                        JOptionPane.showMessageDialog(null, "Esa id no esta presente en la base de datos!");
                    }
                }
            });
            mostrarTodosBtnAut.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    try {
                        ArrayList<AutoridadDeConstatacion> auts = (ArrayList<AutoridadDeConstatacion>) autSer.findAll();

                        int i = 1;
                        for (AutoridadDeConstatacion aut : auts) {
                            JOptionPane.showMessageDialog(null, "Autoridad de Constatación " + i + ": " + aut.toStringAut());
                            i++;
                        }
                    } catch (Exception ex) {
                        throw new RuntimeException(ex);
                    }
                }
            });
    }



    //Aquí se inicializa el contexto de Spring Boot, se obtienen las instancias de los servicios necesarios y se crea la ventana principal del proyecto.
    public static void main(String[] args) {

        System.setProperty("java.awt.headless", "false");

        ConfigurableApplicationContext context = SpringApplication.run(ProyectoFinalPintoDiazApplication.class, args);

        ActaDeContactacionServiceImpl actSer = context.getBean(ActaDeContactacionServiceImpl.class);
        AutoridadDeConstatacionServiceImpl autSer = context.getBean(AutoridadDeConstatacionServiceImpl.class);
        ConductorServiceImpl contSer = context.getBean(ConductorServiceImpl.class);
        LicenciasServiceImpl licSer = context.getBean(LicenciasServiceImpl.class);
        InfraccionServiceImpl infSer = context.getBean(InfraccionServiceImpl.class);
        MarcaServiceImpl marcSer= context.getBean(MarcaServiceImpl.class);
        OrganizacionEstatalServiceImpl orgSer = context.getBean(OrganizacionEstatalServiceImpl.class);
        RutaServiceImpl rutSer = context.getBean(RutaServiceImpl.class);
        TipoDeInfraccionServiceImpl tipInfSer = context.getBean(TipoDeInfraccionServiceImpl.class);
        VehiculoServiceImpl vehiSer = context.getBean(VehiculoServiceImpl.class);

        VInfraccion vista = new VInfraccion(actSer, autSer, contSer, licSer, infSer, marcSer, orgSer, rutSer, tipInfSer, vehiSer);

        JFrame frame = new JFrame("VInfraccion");

        frame.setContentPane(vista.MainPanel);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        frame.setSize(1500, 750);
        frame.setVisible(true);
    }

    //Metodos de ComboBox:
    //Donde cargaremos todas las entidades registradas en la base de datos dentro de sus respectivos ComboBox, para posteriormente ingresar sus valores a la entidad de ActaDeContactacion.
        private void cargarComboInfracciones() {
            try {
                DefaultComboBoxModel<Infraccion> model = new DefaultComboBoxModel<>();

                List<Infraccion> lista = infSer.findAll();

                for (Infraccion i : lista) {
                    model.addElement(i);
                }
                jCB1Acta.setModel(model);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        private void cargarComboLicencias() {
            try {
                DefaultComboBoxModel<Licencias> model = new DefaultComboBoxModel<>();

                List<Licencias> lista = licSer.findAll();

                for (Licencias i : lista) {
                    model.addElement(i);
                }
                jCB2Acta.setModel(model);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        private void cargarComboRuta() {
            try {
                DefaultComboBoxModel<Ruta> model = new DefaultComboBoxModel<>();

                List<Ruta> lista = rutSer.findAll();

                for (Ruta i : lista) {
                    model.addElement(i);
                }
                jCB3Acta.setModel(model);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        private void cargarComboOrganizacion() {
            try {
                DefaultComboBoxModel<OrganizacionEstatal> model = new DefaultComboBoxModel<>();

                List<OrganizacionEstatal> lista = orgSer.findAll();

                for (OrganizacionEstatal i : lista) {
                    model.addElement(i);
                }

                jCB4Acta.setModel(model);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        private void cargarComboAutoridad() {
            try {
                DefaultComboBoxModel<AutoridadDeConstatacion> model = new DefaultComboBoxModel<>();

                List<AutoridadDeConstatacion> lista = autSer.findAll();

                for (AutoridadDeConstatacion i : lista) {
                    model.addElement(i);
                }
                jCB5Acta.setModel(model);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        private void cargarComboVehiculo() {
            try {
                DefaultComboBoxModel<Vehiculo> model = new DefaultComboBoxModel<>();

                List<Vehiculo> lista = vehiSer.findAll();

                for (Vehiculo i : lista) {
                    model.addElement(i);
                }
                jCB6Acta.setModel(model);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
}