public class RegistroES {

    private int idRegistro;
    private String idAlumno;
    private int numEstacionamiento;
    private String tipo;       // "ENTRADA" o "SALIDA"
    private boolean qrValido;
    private boolean fotoValida;
    private String fechaHora;  // "YYYY-MM-DD HH:MM:SS"

    // Getters y setters...
    public int getIdRegistro() { return idRegistro; }
    public void setIdRegistro(int idRegistro) { this.idRegistro = idRegistro; }

    public String getIdAlumno() { return idAlumno; }
    public void setIdAlumno(String idAlumno) { this.idAlumno = idAlumno; }

    public int getNumEstacionamiento() { return numEstacionamiento; }
    public void setNumEstacionamiento(int numEstacionamiento) { this.numEstacionamiento = numEstacionamiento; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public boolean isQrValido() { return qrValido; }
    public void setQrValido(boolean qrValido) { this.qrValido = qrValido; }

    public boolean isFotoValida() { return fotoValida; }
    public void setFotoValida(boolean fotoValida) { this.fotoValida = fotoValida; }

    public String getFechaHora() { return fechaHora; }
    public void setFechaHora(String fechaHora) { this.fechaHora = fechaHora; }
}
