package com.mycompany.__05;

public class Herramienta {

    int Codigo;
    String Nombre;
    String Especificacion;
    int Existencia;
    float Precio;

    public Herramienta(int Codigo, String Nombre, int Cantidad, float Precio, String Descripcion) {
        this.Codigo = Codigo;
        this.Nombre = Nombre;
        this.Existencia = Cantidad;
        this.Precio = Precio;
        this.Especificacion = Descripcion;
    }

    public Herramienta() {
        this.Codigo = 0;
        this.Nombre = "*";
        this.Existencia = 0;
        this.Precio = 0;
        this.Especificacion = "*";
    }
    

    public int getCodigo() {
        return Codigo;
    }

    public void setCodigo(int Codigo) {
        this.Codigo = Codigo;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public String getEspecific() {
        return Especificacion;
    }

    public void setEspecificacion(String Especificacion) {
        this.Especificacion = Especificacion;
    }

    public int getExistencia() {
        return Existencia;
    }

    public void setExistencia(int Existencia) {
        this.Existencia = Existencia;
    }

    public float getPrecio() {
        return Precio;
    }

    public void setPrecio(float Precio) {
        this.Precio = Precio;
    }

}
