package model;

public class Acrostico {
    private int id;
    private int idUsuario;
    private String palabraBase;
    private String contenido;

    public Acrostico(int id, int idUsuario, String palabraBase, String contenido) {
        this.id = id;
        this.idUsuario = idUsuario;
        this.palabraBase = palabraBase;
        this.contenido = contenido;
    }

    public Acrostico(int idUsuario, String palabraBase, String contenido) {
        this.idUsuario = idUsuario;
        this.palabraBase = palabraBase;
        this.contenido = contenido;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdUsuario() { return idUsuario; }
    public void setIdUsuario(int idUsuario) { this.idUsuario = idUsuario; }

    public String getPalabraBase() { return palabraBase; }
    public void setPalabraBase(String palabraBase) { this.palabraBase = palabraBase; }

    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }

    @Override
    public String toString() {
        return "Acróstico [id=" + id + ", usuario=" + idUsuario + ", palabraBase=" + palabraBase + ", contenido=" + contenido + "]";
    }
}
