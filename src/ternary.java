public class ternary {
    public static void main(String[] args){
        int income = 1_20_000;
        String className = income > 1_00_000 ? "First" : "Economy";
        System.out.println(className);
    }
}
