public class SpellSimple {
    private String name;
    private String words;

    SpellSimple(String name, String words) {
        /*
        class constructor for SpellSimple, initializes the name and words fields
         */
        this.name = name;
        this.words = words;
    }

    public String getName(){
        return this.name;
    }

    public String getWords(){
        return this.words;
    }
}