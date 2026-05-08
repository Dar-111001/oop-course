package pokemon;
import java.io.Serializable;

public class Type implements Comparable<Type>, Serializable {
    private static final long serialVersionUID = 1L;
    /*

    E = 0, W = -1, S=1

    type , Fire, Water , Grass , Electric
    Fire      E.    W.     S.        S. 
    Water.    S.    E.     W.        W. 
    Grass.    W.    S.     E.        S. 
    Electric. W.    S.     W.        E.  

    */
    private static final int[][] MATRIX = {
        { 0, -1,  1,  1}, // Fire
        { 1,  0, -1, -1}, // Water
        {-1,  1,  0,  1}, // Grass
        {-1,  1, -1,  0}  // Electric
    };
    private String type;

    public Type(String type) {
        if (type ==null)
            type = "Water"; // adding water as default value 
        this.type = type; // assigning values
    }

    public String getType() {
        return this.type;
    }

    private static int value_calculation(String t) { //calculating the value of Type
        if (t.equals("Fire"))
            return 0;
        if (t.equals("Water"))
            return 1;
        if (t.equals("Grass"))
            return 2;
        if (t.equals("Electric"))
            return 3;
        return -1; // return -1 if different than known types
    }
    @Override
    public int compareTo(Type other) {
        int i = value_calculation(this.type);
        int j = value_calculation(other.type);
        if (i == -1 || j == -1) return 0; // unknown type defaults to equal
        return MATRIX[i][j];
    }
}

