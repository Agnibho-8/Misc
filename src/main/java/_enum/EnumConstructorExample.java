package _enum;

/**
 * Java enum with the constructor for example.
 * Constructor accepts one String argument action
 */
enum TrafficSignal{
    //this will call enum constructor with one String argument
    RED("wait"), GREEN("go"), ORANGE("slow down");

    private String action;

    public String getAction(){
        return this.action;
    }

    // enum constructor - can not be public or protected
    TrafficSignal(String action){
        this.action = action;
    }
}

/**
 *
 * Java Enum example with the constructor.
 * Java Enum can have a constructor but it can not
 * be public or protected
 *
 * @author http://java67.com
 */
public class EnumConstructorExample{

    public static void main(String args[]) {

        //let's print name of each enum and there action
        // - Enum values() examples
        TrafficSignal[] signals = TrafficSignal.values();

        for(TrafficSignal signal : signals){
            //Java name example - Java getter method example
            System.out.println("name : "
                    + signal.name()
                    + " action: "
                    + signal.getAction());
        }

    }

}