
public class Player {
    private final String name;
    private final int attackDamage = 2;
    private Houses houses;
    private int hp = 20;
    private int mana = 50;
    public Player(String name){
        this(name,20);
    }
    public Player(String name,int hp){
        this.name = name;
        this.houses = null;
        this.hp = hp;
    }
    public String getName(){
        return this.name;
    }
    public int getAttackDamage(){
        return this.attackDamage;
    }
    public void setHouses(Houses houses){
        this.houses = houses;
    }
    public Houses getHouses(){
        return this.houses;
    }
    public void setHP(int hp){
        if (hp < 0){
            this.hp = 0;
        }
        else if (hp > 20){
            this.hp = 20;
        }
        else{
            this.hp = hp;
        }
    }
    public int getHP(){
        return this.hp;
    }
    public void setMana(int mana){
        if (mana < 0){
            this.mana = 0;
        }
        else if (mana > 20){
            this.mana = 20;
        }
        else{
            this.mana = mana;
        }
    }
    public int getMana(){
        return this.mana;
    }
    @Override
    public String toString(){
        return "[Player] : "+this.name+" HP: "+this.hp+" Mana: "+this.mana+" || "+this.houses;
    }
    public boolean equals(Player player){
        return this.name.equals(player.name) & this.houses.equals(player.houses);
    }
    public void attack(Player target, Spell spell){
        if (this.getHouses().getName().equals("Hufflepuff")){
            Hufflepuff h = new Hufflepuff();
            h.attackSpell(this, target, spell);
        }
        else if(this.getHouses().getName().equals("Gryffindor")){
            Gryffindor g = new Gryffindor();
            g.attackSpell(this, target, spell);
        }
        if (target.getHP() <= 0){
            System.out.println("[DEAD]: "+target.getName()+" was killed by "+this.getName());
        }
    }
    public void protectFromPlayer (Player target, Spell spell){
        if (this.getHouses().getName().equals("Hufflepuff")){
            Hufflepuff h = new Hufflepuff();
            h.defense(this, target);
        }
        else if(this.getHouses().getName().equals("Gryffindor")){
            Gryffindor g = new Gryffindor();
            g.defense(this, target);
        }
    }
}
