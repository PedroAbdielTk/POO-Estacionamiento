public class BitacoraEvento {

    private int idEvento;
    private String idEntrada;
    private String idSalida;
    private Integer numEstacionamiento;
    private boolean tomarFoto;
    private boolean qrValido;
    private boolean qrInvalido;
    private String descripcion;
    private String fechaHora;

    public int getIdEvento() {
        return idEvento;
    }

    public void setIdEvento(int idEvento) {
        this.idEvento = idEvento;
    }

    public String getIdEntrada() {
        return idEntrada;
    }

    public void setIdEntrada(String idEntrada) {
        this.idEntrada = idEntrada;
    }

    public String getIdSalida() {
        return idSalida;
    }

    public void setIdSalida(String idSalida) {
        this.idSalida = idSalida;
    }

    public Integer getNumEstacionamiento() {
        return numEstacionamiento;
    }

    public void setNumEstacionamiento(Integer numEstacionamiento) {
        this.numEstacionamiento = numEstacionamiento;
    }

    public boolean isTomarFoto() {
        return tomarFoto;
    }

    public void setTomarFoto(boolean tomarFoto) {
        this.tomarFoto = tomarFoto;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(String fechaHora) {
        this.fechaHora = fechaHora;
    }
}
