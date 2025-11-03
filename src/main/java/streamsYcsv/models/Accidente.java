package streamsYcsv.models;

import lombok.Data;

@Data
public class Accidente {
    private String num_expediente;
    private String fecha;
    private String hora;
    private String localizacion;
    private int numero;
    private String distrito;
    private String tipo_accidente;
    private String estado_meteorologico;
    private String tipo_vehiculo;
    private String tipo_persona;
    private String sexo;

    public Accidente(String num_expediente, String fecha, String hora, String localizacion, int numero, String distrito, String tipo_accidente, String estado_meteorologico, String tipo_vehiculo, String tipo_persona, String sexo) {
        this.num_expediente = num_expediente;
        this.fecha = fecha;
        this.hora = hora;
        this.localizacion = localizacion;
        this.numero = numero;
        this.distrito = distrito;
        this.tipo_accidente = tipo_accidente;
        this.estado_meteorologico = estado_meteorologico;
        this.tipo_vehiculo = tipo_vehiculo;
        this.tipo_persona = tipo_persona;
        this.sexo = sexo;
    }



    @Override
    public String toString() {
        return "Accidente{" +
                "num_expediente='" + num_expediente + '\'' +
                ", fecha='" + fecha + '\'' +
                ", hora='" + hora + '\'' +
                ", localizacion='" + localizacion + '\'' +
                ", numero=" + numero +
                ", distrito='" + distrito + '\'' +
                ", tipo_accidente='" + tipo_accidente + '\'' +
                ", estado_meteorologico='" + estado_meteorologico + '\'' +
                ", tipo_persona='" + tipo_persona + '\'' +
                ", tipo_vehiculo='" + tipo_vehiculo + '\'' +
                ", sexo='" + sexo + '\'' +
                '}';
    }
}
