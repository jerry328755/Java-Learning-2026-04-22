public class LiteralDemo {
    public static void main(String[] args) {
        //目标：需要同学们掌握常见数据在java中的表示方法
        //1.整数
        System.out.println(114514);

        //2.浮点数
        System.out.println(3.1415926);

        //3.字符:必须用单引号括起来，有且只能有一个字符
        System.out.println('A');
        System.out.println('0');
        System.out.println('你');
//        System.out.println('china');
        System.out.println(' ');//空字符
//        System.out.println('');
        //特殊字符：\n换行符、\t制表符、\r回车符、\"双引号、\'单引号、\\反斜杠
        System.out.println('\n');

        //4.字符串:必须用双引号括起来，可以有多个字符
        System.out.println("I love Java");
        System.out.println("");
        System.out.println(" ");

        //5.布尔值:true、false
        System.out.println(true);
        System.out.println(false);
    }
}
