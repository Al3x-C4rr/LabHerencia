public class Enemy extends Stats {
    protected String Tipo;

    public Enemy() {
        super();
        Tipo = "";
    }
    public Enemy(int Vida,int Ataque,int Defensa, String Tipo){
        super(Vida,Ataque,Defensa);
        this.Tipo = Tipo;
    }

    public String getTipo() {
        return Tipo;
    }

    public void setTipo(String Tipo) {
        this.Tipo = Tipo;
    }

    public int DanoTotal() {
        if(Tipo.equals("Esqueleto")){
            return super.getAtaque()+10;
        } else if(Tipo.equals("Slime")){
            return super.getAtaque()+1;
        } else if(Tipo.equals("Caballero")){
            return super.getAtaque() * 2;
        }
        
    }

    public int DefensaTotal() {
        if(Tipo.equals("Esqueleto")){
            return super.getDefensa()+5;
        } else if(Tipo.equals("Slime")){
            return super.getDefensa();
        } else if(Tipo.equals("Caballero")){
            return super.getDefensa() * 2;
        }
    }

    public int VidaTotal() {
        if(Tipo.equals("Esqueleto")){
            return super.getVida()+15;
        } else if(Tipo.equals("Slime")){
            return super.getVida()+10;
        } else if(Tipo.equals("Caballero")){
            return super.getVida() +50;
        }
    }
}
