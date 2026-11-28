import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

class Symbol_Table{
    private LinkedList<HashMap<String, Value>> table = new LinkedList<>();

    public void enterScope(){
        HashMap<String, Value> new_table = new HashMap<>();
        table.push(new_table);
    }

    public void exitScope(){
        if(table.isEmpty()){
             System.out.println("Fatal Error: cannot remove scope from an empty symbol table");
        }
        table.pop();
    }

    public void addID(String id, Value info){
        if(table.isEmpty()){
             System.out.println("Fatal Error: cannot add a symbol that does not have a scope");
        }
        HashMap<String, Value> curr = table.peek();
        curr.put(id, info);
    }

    public Value lookup(String id){
        if(table.isEmpty()){
            System.out.println("Fatal Error: cannot lookup entry in a symbol thable with no scope");
        }
        for(HashMap<String, Value> tables: table){
            if(tables.containsKey(id)){
                return tables.get(id);
            }
        }
        return null;
    }

    public Value probe(String id){
        if(table.isEmpty()){
            System.out.println("Fatal Error: no scope in symbol table");
        }
        HashMap<String, Value> curr = table.peek();
        return curr.get(id);
    }

    public String toString(){
        String result ="";
        int i = 0;
        for(HashMap<String, Value> tables: table){
            i += 1;
            result += "Scope: " + i + table + "\n";
        }
        return result;
    }


}