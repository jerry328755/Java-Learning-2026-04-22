public class VariableDemo2 {
    public static void main(String[] args) {
        int age = 25;
        System.out.println(age);
        //变量在大括号里才有效。
        {
            int a = 19;
            System.out.println(a);
        }
        //System.out.println(a); //编译错误，a未定义。
        System.out.println(age);
        int a = 299;
        System.out.println(a);
        
        int num = 0;
        System.out.println(num);


    }
}
