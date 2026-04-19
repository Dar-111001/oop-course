package pokemon;

public class Type {
    private String type;
    
    public Type(String type) {
        if (type ==null)
            type = "Water"; // adding water as default value 
        this.type = type; // assigning values
    }

    public String getType() {
        return this.type;
    }
}