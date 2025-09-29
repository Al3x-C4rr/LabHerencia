public class Stats {
    protected int Vida;
    protected int Ataque;
    protected int Defensa;

    public Stats() {
        Vida = 0;
        Ataque = 0;
        Defensa = 0;
    }
    public Stats(int Vida,int Ataque,int Defensa) {
        this.Vida = Vida;
        this.Ataque = Ataque;
        this.Defensa = Defensa;
    }


    public void setVida(int Vida) {
        this.Vida = Vida;
    }

    public int getVida() {
        return Vida;
    }

    public void setAtaque(int Ataque) {
        this.Ataque = Ataque;
    }

    public int getAtaque() {
        return Ataque;
    }

    public void setDefensa(int Defensa) {
        this.Defensa = Defensa;
    }

    public int getDefensa() {
        return Defensa;
    }
}
