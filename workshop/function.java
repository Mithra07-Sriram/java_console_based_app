class function{
    public static void main(String[] args) {
        int a = 5;
        int b = 10;
        int sum = add(a, b);// function calling
        System.out.println("The sum of " + a + " and " + b + " is: " + sum);
    }
    public static int add(int x, int y) {// function definition
        return x + y;
    }
}