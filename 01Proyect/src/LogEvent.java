public class LogEvent {

    private int idEvento;
    private String id;                 // ID de alumno/usuario
    private String numEstacionamiento; // texto
    private boolean fotoOK;
    private boolean qrValido;
    private boolean qrInvalido;
    private String fechaHora;          // "YYYY-MM-DD HH:MM:SS"
    private String detalle;

    public int getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(int idEvento) {
        this.idEvento = idEvento;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNumEstacionamiento() {
        return numEstacionamiento;
    }

    public void setNumEstacionamiento(String numEstacionamiento) {
        this.numEstacionamiento = numEstacionamiento;
    }

    public boolean isFotoOK() {
        return fotoOK;
    }

    public void setFotoOK(boolean fotoOK) {
        this.fotoOK = fotoOK;
    }

    public boolean isQrValido() {
        return qrValido;
    }

    public void setQrValido(boolean qrValido) {
        this.qrValido = qrValido;
    }

    public boolean isQrInvalido() {
        return qrInvalido;
    }

    public void setQrInvalido(boolean qrInvalido) {
        this.qrInvalido = qrInvalido;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }
}
