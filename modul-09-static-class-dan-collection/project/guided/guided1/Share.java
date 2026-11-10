package guided.guided1;

public class Share {
    private int privateInt;
    private static int staticInt;

    public Share(int pr, int i){
        privateInt = pr;
        staticInt = i;
    }

    public String toString(){
        return privateInt + " " + staticInt;
    }
}
