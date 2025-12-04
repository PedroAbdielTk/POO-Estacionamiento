public class IntentoQR {

    private int idIntento;
    private String idAlumno;
    private Integer numEstacionamiento; // puede ser null
    private String textoQR;
    private String resultado;           // "VALIDO" o "INVALIDO"
    private String mensaje;             // explicación del error o éxito
    private String fechaHora;           // "YYYY-MM-DD HH:MM:SS"

    // Getters y setters...
    public int getIdIntento() { return idIntento; }
    public void setIdIntento(int idIntento) { this.idIntento = idIntento; }

    public String getIdAlumno() { return idAlumno; }
    public void setIdAlumno(String idAlumno) { this.idAlumno = idAlumno; }

    public Integer getNumEstacionamiento() { return numEstacionamiento; }
    public void setNumEstacionamiento(Integer numEstacionamiento) { this.numEstacionamiento = numEstacionamiento; }

    public String getTextoQR() { return textoQR; }
    public void setTextoQR(String textoQR) { this.textoQR = textoQR; }

    public String getResultado() { return resultado; }
    public void setResultado(String resultado) { this.resultado = resultado; }

    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }

    public String getFechaHora() { return fechaHora; }
    public void setFechaHora(String fechaHora) { this.fechaHora = fechaHora; }
}
