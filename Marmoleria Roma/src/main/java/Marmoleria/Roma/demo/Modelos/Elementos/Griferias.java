package Marmoleria.Roma.demo.Modelos.Elementos;

import Marmoleria.Roma.demo.Modelos.Enumeradores.Ambiente;
import Marmoleria.Roma.demo.Modelos.Enumeradores.TipoGriferia;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
public class Griferias {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "id_griferia")
    @SequenceGenerator(name = "id_griferia", sequenceName = "id_griferia", allocationSize = 1)
    @JsonProperty("Id")
    private Long id_griferia;

    @Version
    private Long version;

    @NotBlank(message = "La grifería debe poseer una marca...")
    private String marca;

    @NotBlank(message = "La grifería debe poseer un modelo...")
    private String modelo;

    @NotBlank(message = "La grifería debe poseer un código...")
    @Column(unique = true)
    private String codigo;

    @DecimalMin(value = "0", message = "El costo no puede ser negativo")
    private Float costo;

    @DecimalMin(value = "0", message = "El precio no puede ser negativo")
    private Float precio;

    @NotNull(message = "Debe indicar si es de cocina o baño")
    @Enumerated(EnumType.STRING)
    private Ambiente ambiente;

    @NotNull(message = "Debe indicar el tipo")
    @Enumerated(EnumType.STRING)
    private TipoGriferia tipo;

    @Min(value = 0, message = "La cantidad no puede ser negativa")
    private int cantidad;

    public Griferias() {}

    public Long getId() { return id_griferia; }
    public void setId(Long id) { this.id_griferia = id; }
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public Float getCosto() { return costo; }
    public void setCosto(Float costo) { this.costo = costo; }
    public Float getPrecio() { return precio; }
    public void setPrecio(Float precio) { this.precio = precio; }
    public Ambiente getAmbiente() { return ambiente; }
    public void setAmbiente(Ambiente ambiente) { this.ambiente = ambiente; }
    public TipoGriferia getTipo() { return tipo; }
    public void setTipo(TipoGriferia tipo) { this.tipo = tipo; }
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
}
