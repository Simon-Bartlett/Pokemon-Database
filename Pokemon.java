public class Pokemon{

    // initializes the variables used within the Pokemon class
    String name;
    String type1;
    String type2;
    double height;
    double weight;
    int catch_rate;
    int base_exp;
    String growth_rate;
    int hp;
    int attack;
    int def;
    int Special_Attack;
    int Special_Defense;
    int speed;
    String[] weaknesses;
    String[] strengths;
    String[] immunities;

    // instantiates the contrsuctor of the pokemon class
    public Pokemon(String name, String type1, String type2, double height, double weight, int catch_rate, int base_exp, String growth_rate, int hp, int attack, int def, int SpAttack, int SpDefense, int speed, String[] strengths, String[] weaknesses, String[] immunities){
        this.name = name;
        this.type1 = type1;
        this.type2 = type2;
        this.height = height;
        this.weight = weight;
        this.catch_rate = catch_rate;
        this.base_exp = base_exp;
        this.growth_rate = growth_rate;
        this.hp =hp;
        this.attack =  attack;
        this.def = def;
        this.Special_Attack = SpAttack;
        this.Special_Defense = SpDefense;
        this.speed = speed;
        this.weaknesses = weaknesses;
        this.strengths = strengths;
        this.immunities = immunities;
    }

    // returns the name of the pokemon
    public String getName(){
        return name;
    }

    // returns the first type of the pokemon
    public String getType1(){
        return type1;
    }

    // returns the second type of the pokemon
    public String getType2(){
        return type2;
    }

    // returns the height of the pokemon
    public double getHeight(){
        return height;
    }

    // returns the weight fo the pokemon
    public double getWeight(){
        return weight;
    }

    //returns the catch rate of the pokemon
    public int getCatchRate(){
        return catch_rate;
    }

    // returns the base experience points level of the pokemon
    public int getBaseExp(){
        return base_exp;
    }

    // returns the growth rate of the pokemon
    public String getGrowthRate(){
        return growth_rate;
    }

    // returns the health points of the pokemon
    public int getHP(){
        return hp;
    }

    // returns the attack points of the pokemon
    public int getAttack(){
        return attack;
    }

    // returns the defense points of the pokemon
    public int getDef(){
        return def;
    }

    // returns the special attack points of the pokemon
    public int getSpecialAttack(){
        return Special_Attack;
    }

    // returns the specia defense points of the pokemon
    public int getSpecialDefense(){
        return Special_Defense;
    }

    // returns the speed of the pokemon
    public int getSpeed(){
        return speed;
    }

    // returns the weaknesses of the pokemon as an array
    public String[] getWeakness(){
        return weaknesses;
    }

    // returns the weaknesses of the pokemon as comma seperated string
    public String getWeaknesses(){
        String weakness = "";

        for (int i = 0; i < weaknesses.length - 1; i++) {
            weakness += weaknesses[i] + ", ";
        }

        weakness += weaknesses[weaknesses.length - 1];

        return weakness;
    }

    // returns the strengths of the pokemon as an array
    public String[] getStrength(){
        return strengths;
    }

    // returns the strengths of the pokemon as comma seperated string
    public String getStrengths(){
        String strength = "";

        for (int i = 0; i < strengths.length - 1; i++) {
            strength += strengths[i] + ", ";
        }

        strength += strengths[strengths.length - 1];

        return strength;
    }

    // returns the immunities of the pokemon as an array
    public String[] getImmunity(){
        return strengths;
    }

    // returns the immunities of the pokemon as comma seperated string
    public String getImmunities(){
        String immunity = "";

        for (int i = 0; i < immunities.length - 1; i++) {
            immunity += weaknesses[i] + ", ";
        }

        immunity += immunities[immunities.length - 1];

        return immunity;
    }

    // puts the information of the pokemon into a formatted string
    @Override
    public String toString(){
        String printString = "";

        //                                   name  type1 type2  h   w  cCR   XP    GR   HP  Att  Def  Sp.A  Sp.D Spe  Weak
        printString += String.format("%-16s %-8s %-8s %-7s %-7s %-5s %-8s %-14s %-6s %-6s %-6s %-10s %-10s %-8s %-40s \n","Pokemon Name", "Type 1", "Type 2", "Height", "Weight", "CR", "Base XP", "GR", "HP", "Att", " Def", " Sp. Att", "Sp. Def", "Speed", "Weaknesses");
        printString += String.format("%-16s %-8s %-8s %-7s %-7s %-5s %-8s %-14s %-6s %-6s %-6s %-10s %-10s %-8s %-40s \n", getName(), getType1(), getType2(), getHeight(), getWeight(), getCatchRate(), getBaseExp(), getGrowthRate(), getHP(), getAttack(), getDef(), getSpecialAttack(), getSpecialDefense(), getSpeed(), getWeaknesses());

        return printString;
    }
}