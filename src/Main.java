public class Main {
    public static void main(String[] args) {

        char character = 'a';
        char characterFinal = Character.toLowerCase(character);


        switch(characterFinal){
            case 'a':
            case 'ı':
            case 'o':
            case 'u':
                System.out.println("'" + character + "' bir kalın sesli harftir.");
                break;
            default:
                System.out.println("Kalın sesli harf değil.");
        }
    }
}