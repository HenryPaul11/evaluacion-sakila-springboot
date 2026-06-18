package ec.edu.espe.sakilaapi.exception;

public class ErrorResponse {

    private String mensaje;
    private int estado;

    public ErrorResponse() {
    }

    public ErrorResponse(String mensaje, int estado) {
        this.mensaje = mensaje;
        this.estado = estado;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public int getEstado() {
        return estado;
    }

    public void setEstado(int estado) {
        this.estado = estado;
    }
}
