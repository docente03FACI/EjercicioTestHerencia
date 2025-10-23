//Actualización en la clase Vehículo para el primer commit
public class Vehiculo {
    private int id_vehiculo;//Atributos de la clase Vehiculo
    private String marca;
    private String modelo;
    private int anio;
    private String color;

    // Constructor vacio
    public Vehiculo() {
        this.id_vehiculo = 0;
        this.marca = "";
        this.modelo = "";
        this.anio = 0;
        this.color = "";
    }
    // Constructor con parametros
    public Vehiculo(int id_vehiculo, String marca, String modelo, int anio, String color) {
        this.id_vehiculo = id_vehiculo;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.color = color;
    }
    // Metodos get y set
    public int getId_vehiculo(){//Metodo getId_vehiculo
        return this.id_vehiculo;
    }
    public void setId_vehiculo(int id_vehiculo){//Método modificar id_vehiculo
        this.id_vehiculo = id_vehiculo;
    }
    public String getMarca(){//Metodo getMarca
        return this.marca;
    }
    public void setMarca(String marca){//Método modificar marca
        this.marca = marca;
    }
    public String getModelo(){//Metodo getModelo
        return this.modelo;
    }
    public void setModelo(String modelo){//Método modificar modelo
        this.modelo = modelo;
    }
    public int getAnio(){//Metodo getAnio
        return this.anio;
    }
    public void setAnio(int anio){//Método modificar anio
        this.anio = anio;
    }
    public String getColor(){//Metodo getColor
        return this.color;
    }
    public void setColor(String color){//Método modificar color
        this.color = color;
    }
    @Override
    public String toString(){//Metodo toString
        return "Vehiculo: "+
        "\nId_vehiculo: "+this.id_vehiculo+
        "\nMarca: "+this.marca+
        "\nModelo: "+this.modelo+
        "\nAnio: "+this.anio+
        "\nColor: "+this.color;
    }
}
