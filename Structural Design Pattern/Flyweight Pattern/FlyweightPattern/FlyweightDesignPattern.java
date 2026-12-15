package FlyweightPattern;
import java.util.*;

// Tree Type Class
class TreeType{
    //Properties that are common among all the Trees of this Type
    private String name;
    private String color;
    private String texture;

    public TreeType(String name, String color, String texture) {
        this.name = name;
        this.color = color;
        this.texture = texture;
    }

    public void draw(int x, int y){
        System.out.println("Drawing " + name + " tree at (" + x + ", " + y + ")");
    }
}

// =========== Tree Class ================
class Tree{
    // Attributes that keep on changing
    private int x;
    private int y;

    //Attributs that remain constant
    private TreeType treeType;
    public Tree(int x, int y, TreeType treeType) {
        this.x = x;
        this.y = y;
        this.treeType = treeType;
    }

    public void draw(){
        treeType.draw(x, y);
    }
}

// ========== Tree Factory Class =============
class TreeFactory{
    static Map<String,TreeType> treeTypeMap= new HashMap<>();

    public static TreeType getTreeType(String name, String color, String texture){
        String key = name + "_" + color + "_" + texture;
        if(!treeTypeMap.containsKey(key)){
            treeTypeMap.put(key, new TreeType(name, color, texture));
        }

        return treeTypeMap.get(key);
    }
}

// ========= Forest Class =========
class Forest{
    private List<Tree> trees =  new ArrayList<>();

    public void plantTree(int x, int y,String name,String color,String texture){
        Tree tree = new Tree(x,y,TreeFactory.getTreeType(name,color,texture));
        trees.add(tree);
    }

    public void drawTree(){
        for(Tree tree:trees){
            tree.draw();
        }
    }

}

public class FlyweightDesignPattern {
    public static void main(String[] args) {
        Forest forest = new Forest();

        for(int i=0; i<1000000; i++){
            forest.plantTree(i,i,"Oak","Green","Rough");
        }

        System.out.println("Done, Planted 1 Million Trees");
    }
}
