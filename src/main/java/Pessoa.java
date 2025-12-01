public class Pessoa implements IPessoa {

    private double peso;
    private double altura;
    private String genero;

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura; // ✅ corrigido
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) { // ✅ corrigido
        this.genero = genero;
    }

    @Override
    public double calcularIMC() {
        return this.peso / (this.altura * this.altura);
    }
}
