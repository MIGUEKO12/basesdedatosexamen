package moneda.api.dominio;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private int id;

    @Column(name = "Usuario", length = 100, nullable = false, unique = true)
    private String usuario;

    @Column(name = "Nombre", length = 100, nullable = false)
    private String nombre;

    // la clave no se muestra en el JSON
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name = "Clave", length = 100, nullable = false)
    private String clave;

    @Column(name = "Activo", nullable = false)
    private boolean activo = true;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Column(name = "Foto")
    private byte[] foto;

    public Usuario() {
    }

    public Usuario(int id, String usuario, String nombre, String clave, boolean activo, byte[] foto) {
        this.id = id;
        this.usuario = usuario;
        this.nombre = nombre;
        this.clave = clave;
        this.activo = activo;
        this.foto = foto;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getClave() { return clave; }
    public void setClave(String clave) { this.clave = clave; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public byte[] getFoto() { return foto; }
    public void setFoto(byte[] foto) { this.foto = foto; }
}
