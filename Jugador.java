public class Jugador extends Stats {
    private String Rol;

    public Jugador() {
        super();
        this.Rol = "";
    }

    public Jugador(int Vida,int Ataque,int Defensa, String Rol) {
        super(Vida,Ataque,Defensa);
        this.Rol = Rol;
    }

    public String getRol() {
        return Rol;
    }

    public void setRol(String Rol) {
        this.Rol = Rol;
    }

    public int DanoTotal() {
        if(Rol.equals("Guerrero")){
            return super.getAtaque()+10;
        } else return super.getAtaque();
        
    }

    public int DefensaTotal() {
        if(Rol.equals("Explorador")){
            return super.getDefensa()+10;
        } else{
        return super.getDefensa();
        }
    }

    public int VidaTotal() {
        return Vida;
    }
}
