public class EnemyBoss{
    private Enemy enemigo;
    private String Tipo;

    public EnemyBoss() {
        this.enemigo = new Enemy();
        this.Tipo="";

    }
    public EnemyBoss(int Vida,int Ataque,int Defensa, String Tipo){
        this.Tipo = Tipo;
        this.enemigo = Enemy(Vida,Ataque,Defensa,Tipo);
    }

    public int BoostAtaque() {
        return enemigo.DanoTotal() * 2;
    }

    public int BoostDefensa() {
        return enemigo.DefensaTotal() * 2;
    }

    public int BoostVida(int Vida) {
        return enemigo.VidaTotal() *2;
    }

    public String getTipo(){
        return Tipo;
    }
}
