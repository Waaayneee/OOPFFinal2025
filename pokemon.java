public class pokemon 
{
    //skip tm hm and allat, holding items,
    private String name;
    private int level;
    private String[] type; //array cos may have more thank 1 type
    private int HP;
    private int Atk;
    private int Def;
    private int SpAtk;
    private int SpDef;
    private int Speed;
    private String [] moves; //array, up to 4 moves
    private String statusCondition;
    private int XP;
    private int NextLevelXP;

    // Constructor
    public pokemon(String name, int level, String[] type, int HP, int Atk, int Def, int SpAtk, int SpDef, int Speed, String[] moves, String statusCondition, int XP, int NextLevelXP) 
    {
        this.name = name;
        this.level = level;
        this.type = type;
        this.HP = HP;
        this.Atk = Atk;
        this.Def = Def;
        this.SpAtk = SpAtk;
        this.SpDef = SpDef;
        this.Speed = Speed;
        this.moves = moves;
        this.statusCondition = statusCondition;
        this.XP = XP;
        this.NextLevelXP = NextLevelXP;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public void setType(String[] type) {
        this.type = type;
    }

    public void setHP(int HP) {
        this.HP = HP;
    }

    public void setAtk(int Atk) {
        this.Atk = Atk;
    }

    public void setDef(int Def) {
        this.Def = Def;
    }

    public void setSpAtk(int SpAtk) {
        this.SpAtk = SpAtk;
    }

    public void setSpDef(int SpDef) {
        this.SpDef = SpDef;
    }

    public void setSpeed(int Speed) {
        this.Speed = Speed;
    }

    public void setMoves(String[] moves) {
        this.moves = moves;
    }

    public void setStatusCondition(String statusCondition) {
        this.statusCondition = statusCondition;
    }

    public void setXP(int XP) {
        this.XP = XP;
    }

    public void setNextLevelXP(int NextLevelXP) {
        this.NextLevelXP = NextLevelXP;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getLevel() {
        return level;
    }

    public String[] getType() {
        return type;
    }

    public int getHP() {
        return HP;
    }

    public int getAtk() {
        return Atk;
    }

    public int getDef() {
        return Def;
    }

    public int getSpAtk() {
        return SpAtk;
    }

    public int getSpDef() {
        return SpDef;
    }

    public int getSpeed() {
        return Speed;
    }

    public String[] getMoves() {
        return moves;
    }

    public String getStatusCondition() {
        return statusCondition;
    }

    public int getXP() {
        return XP;
    }

    public int getNextLevelXP() {
        return NextLevelXP;
    }
}

    