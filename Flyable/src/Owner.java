
public class Owner {
    protected final String name;
    protected Animal animal;
    public Owner(){
        this("",null);
    }
    public Owner(String name){
        this(name,null);
    }
    public Owner(Animal animal){
        this("",animal);
    }
    public Owner(String name, Animal animal){
        this.name = name;
        this.animal = animal;
    }
    public String getName(){
        return this.name;
    }
    public void setAnimal(Animal animal){
        this.animal = animal;
    }
    public Animal getAnimal(){
        return this.animal;
    }
    public void feedFood(Food f){
        if (this.getAnimal() instanceof Dog){
            Dog d = new Dog(this.getAnimal().getName(),this.getAnimal().getAge());
            d.setPower(0);
            d.eat(f);
            this.getAnimal().setPower(this.getAnimal().getPower()+d.getPower());
        }
        else if (this.getAnimal() instanceof Pigeous){
            Pigeous p = new Pigeous(this.getAnimal().getName(),this.getAnimal().getAge());
            p.setPower(0);
            p.eat(f);
            this.getAnimal().setPower(this.getAnimal().getPower()+p.getPower());
        }
    }
    @Override
    public String toString(){
        return "Owner : name = "+this.name+", Animal : name = "+this.getAnimal().getName()+", power = "+this.getAnimal().getPower()+", age = "+this.getAnimal().getAge();
    }
    public void protectOwnerFrom(Animal a){
        if (this.getAnimal() instanceof Dog){
            Dog d = new Dog(this.getAnimal().getName(),this.getAnimal().getAge());
            d.kick(a);
        }
        else if (this.getAnimal() instanceof Pigeous){
            Pigeous p = new Pigeous(this.getAnimal().getName(),this.getAnimal().getAge());
            p.wingAttack(a);
        }
    }
}
