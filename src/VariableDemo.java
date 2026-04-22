public class VariableDemo {
    public static void main(String[] args) {
        //目标：认识变量，掌握
        //1.定义一个整型变量记住一个整数
        int age = 25;
        System.out.println(age);

        //2.定义一个浮点型变量记住一个小数
        double height = 1.75;
        System.out.println(height);
        System.out.println("-------------------------");
        //3.使用变量易于扩展和阅读
        int num = 10;
        System.out.println(num);

        //4.变量里的数据可以被替换
        int age2 = 20;
        System.out.println(age2);
        age2 = 25;
        System.out.println(age2);
        age2=age2+5;
        System.out.println(age2);

    }
}
