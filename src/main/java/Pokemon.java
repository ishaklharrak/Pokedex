public class Pokemon {
    private String name;
    private String skills;
    private String type;
    private String counter;
    private int pps;
    
    public Pokemon(String name, String skills, String type, String counter, int pps) {
        this.name = name;
        this.skills = skills;
        this.type = type;
        this.counter = counter;
        this.pps = pps;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getSkills() {
        return skills;
    }

    public String getType() {
        return type;
    }

    public String getCounter() {
        return counter;
    }

    public int getPps() {
        return pps;
    }

    // Comportamientos
    public void fight() {
        System.out.println(name + " está luchando!");
    }
    
    public void isSleep() {
        System.out.println(name + " está durmiendo");
    }
    
    public void isEating() {
        System.out.println(name + " está comiendo");
    }

    // Comparar Pokémon por nombre
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Pokemon other = (Pokemon) obj;
        return this.name.equalsIgnoreCase(other.name); // compara nombres ignorando mayúsculas
    }

    @Override
    public int hashCode() {
        return name.toLowerCase().hashCode();
    }

    @Override
    public String toString() {
        return name + " (Tipo: " + type + ", Habilidad: " + skills + ", Contra: " + counter + ", PPs: " + pps + ")";
    }
}
