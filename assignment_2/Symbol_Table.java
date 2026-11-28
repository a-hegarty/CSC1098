import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

class Symbol_Table{
    private final LinkedList<HashMap<String, Value>> table = new LinkedList<HashMap<String, Value>>();

    public Symbol_Table(){
        table = new Stack();
    }

    public void enterScope(){
        HashMap<String, Value> new_table = new HashMap<>();
        table.push(new_table);
    }

    public void exitScope(){
        if(table.empty()){
             System.out.println("Fatal Error: cannot remove scope from an empty symbol table");
        }
        table.pop();
    }

    public void addID(String id, Object info){
        if(table.empty()){
             System.out.println("Fatal Error: cannot add a symbol that does not have a scope");
        }
        HashMap<String, Value> curr = table.peek();
    }


}