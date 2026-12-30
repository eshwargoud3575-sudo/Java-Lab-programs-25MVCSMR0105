package week5;

class sheruDad{

    void chitti() {
        System.out.println("sheruDad won");

    }

}
class sheru extends  sheruDad{
    public sheru() {
    }

    void chitti(){
        System.out.println("sheru won");
    }

}
public class RuntimePolymorphismEx {
    public static void main(String[] args) {

        sheruDad obj;

        obj = new sheruDad();
        obj.chitti();

        obj = new sheru();
        obj.chitti();

    }
}
