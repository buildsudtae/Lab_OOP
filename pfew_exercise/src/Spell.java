
public abstract class Spell {
    private final String name;
    private int damage;
    
    public Spell(){
        this("");
    }
    public Spell(String name){
        this.name = name;
        this.damage = 0;
    }
    public void setDamage(int damage){
        this.damage = damage;
    }
    public int getDamage(){
        return this.damage;
    }
    public String getName(){
        return this.name;
    }
}
