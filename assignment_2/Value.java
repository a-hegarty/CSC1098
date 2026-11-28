public class Value{
        enum Type{
            INTEGER, 
            BOOLEAN, 
            VOID, 
            NONE
        }
        Type type;
        Object value;
        Integer func_arg_count;

        public Value(){
            this.type = Type.NONE;
		    this.value = null;
		    this.func_arg_count = 0;
        }
    }