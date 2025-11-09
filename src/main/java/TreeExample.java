import com.sun.source.tree.Tree;

import java.util.ArrayList;
import java.util.List;

public class TreeExample {


    public static void main(String[] args) {
        Structure structure = new Structure("root");

        Structure dep1 = new Structure("dep1");
        Structure dep2 = new Structure("dep2");
        Structure dep3 = new Structure("dep3");

        Structure group11 = new Structure("group11");
        Structure group12 = new Structure("group12");

        Structure group21 = new Structure("group21");
        Structure group22 = new Structure("group22");

        Structure group31 = new Structure("group31");
        Structure group32 = new Structure("group32");

        structure.children = List.of(dep1, dep2, dep3);
        dep1.children = List.of(group11, group12);
        dep2.children = List.of(group21, group22);
        dep3.children = List.of(group31, group32);

        printStructure(structure, "");
    }

    public static void printStructure(Structure item, String prefix) {
        System.out.println(prefix + "->" + item.getName());
        for (Structure child : item.getChildren()) {
            printStructure(child, prefix + "->" + item.getName());
        }
    }

public static class Structure {
        String name;

        List<Structure> children = new ArrayList<>();

    public String getName() {
        return name;
    }

    public List<Structure> getChildren() {
        return children;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setChildren(List<Structure> children) {
        this.children = children;
    }

    public Structure(String name) {
        this.name = name;
    }
}

}
