public class player {
    private String name;
    private int money;
    private pokemon[] party; // Up to 6 Pokémon
    private int pokeball;
    private int badges;
    private String gender;

    // Constructor
    public player(String name, int money, int pokeball, int badges, String gender) {
        this.name = name;
        this.money = money;
        this.pokeball = pokeball;
        this.badges = badges;
        this.gender = gender;
        this.party = new Pokemon[6]; // Start with empty party
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    public void setParty(Pokemon[] party) {
        this.party = party;
    }

    public void setPokeball(int pokeball) {
        this.pokeball = pokeball;
    }

    public void setBadges(int badges) {
        this.badges = badges;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getMoney() {
        return money;
    }

    public Pokemon[] getParty() {
        return party;
    }

    public int getPokeball() {
        return pokeball;
    }

    public int getBadges() {
        return badges;
    }

    public String getGender() {
        return gender;
    }

}

