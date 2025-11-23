package mx.edu.utez.Server.utils;

public class APIResponse<T> {
    private String message;
    private T resultado;
    private boolean success;

    public APIResponse() {
    }

    public APIResponse(String message, T resultado, boolean success) {
        this.message = message;
        this.resultado = resultado;
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getResultado() {
        return resultado;
    }

    public void setResultado(T resultado) {
        this.resultado = resultado;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }
}
