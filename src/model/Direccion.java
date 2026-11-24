package model;

import util.Validador;

public class Direccion {

    private String calle;
    private String numero;      // String para admitir "0521" o "S/N"
    private String complemento; // opcional: depto, parcela, villa
    private String comuna;
    private String region;

    public Direccion(String calle, String numero, String complemento,
                     String comuna, String region) {
        setCalle(calle);
        setNumero(numero);
        setComplemento(complemento);
        setComuna(comuna);
        setRegion(region);
    }

    public String getCalle() {return calle;}

    public void setCalle(String calle) {
        this.calle = Validador.textoObligatorio(calle, "calle");
    }

    public String getNumero() {return numero;}

    public void setNumero(String numero) {
        this.numero = Validador.textoObligatorio(numero, "número (si no tiene, ingresar S/N)");
    }

    public String getComplemento() {return complemento;}

    public void setComplemento(String complemento) {
        if (complemento == null) {
            this.complemento = "";
        } else {
            this.complemento = complemento.trim();
        }
    }

    public String getComuna() {return comuna;}

    public void setComuna(String comuna) {
        this.comuna = Validador.textoObligatorio(comuna, "comuna");
    }

    public String getRegion() {return region;}

    public void setRegion(String region) {
        this.region = Validador.textoObligatorio(region, "región");
    }

    @Override
    public String toString() {
        String texto = calle + " " + numero;
        if (!complemento.isEmpty()) {
            texto = texto + ", " + complemento;
        }
        return texto + ", " + comuna + ", " + region;
    }

}
