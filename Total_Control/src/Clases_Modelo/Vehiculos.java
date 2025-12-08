/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases_Modelo;

/**
 *
 * @author jonat
 */
public class Vehiculos {
    private String idVehiculos;
    private String codInterno;
    private String codigo;
    private String marca;
    private String modelo;
    private String clase;
    private int añoFabricacion;
    private String nroMotor;
    private String nroChasis;
    
    public Vehiculos() {
    }

    // Constructor Completo
    public Vehiculos(String idVehiculos, String codInterno, String codigo, String marca, String modelo, String clase, int añoFabricacion, String nroMotor, String nroChasis) {
        this.idVehiculos = idVehiculos;
        this.codInterno = codInterno;
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.clase = clase;
        this.añoFabricacion = añoFabricacion;
        this.nroMotor = nroMotor;
        this.nroChasis = nroChasis;
    }

    public String getIdVehiculos() { return idVehiculos; }
    public void setIdVehiculos(String idVehiculos) { this.idVehiculos = idVehiculos; }

    public String getCodInterno() { return codInterno; }
    public void setCodInterno(String codInterno) { this.codInterno = codInterno; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getClase() { return clase; }
    public void setClase(String clase) { this.clase = clase; }

    public int getAñoFabricacion() { return añoFabricacion; }
    public void setAñoFabricacion(int añoFabricacion) { this.añoFabricacion = añoFabricacion; }

    public String getNroMotor() { return nroMotor; }
    public void setNroMotor(String nroMotor) { this.nroMotor = nroMotor; }

    public String getNroChasis() { return nroChasis; }
    public void setNroChasis(String nroChasis) { this.nroChasis = nroChasis; }
}
