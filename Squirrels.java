public class Squirrels {

    public boolean squirrelPlay(int temp, boolean isSummer) {
        if (isSummer) {
            return temp >= 60 && temp <= 100;
        } else {
            return temp >= 60 && temp <= 90;
        }
    }

    public static void main(String[] args) {
        Squirrels squirrels = new Squirrels();

        System.out.println(squirrels.squirrelPlay(70, false));
        System.out.println(squirrels.squirrelPlay(95, true));
    }
}
