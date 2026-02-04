public class PrintMyName {
    public static void main(String[] args) {
        String name = "Dmitry"; 
        String border = "+" + "-".repeat(name.length() + 2) + "+";
        
        System.out.println(border);
        System.out.println("| " + name + " |");
        System.out.println(border);
    }
}
