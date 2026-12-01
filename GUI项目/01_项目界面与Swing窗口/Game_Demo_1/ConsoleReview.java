package Game_Demo_1;

public class ConsoleReview {
    public static void main(String[] args) {
        Agent JF1 = new Agent("捷风", 200);
        System.out.println("角色名称：" + JF1.getName());
        System.out.println("受伤前：" + JF1.getHp());
        JF1.takeDamage(50);
        System.out.println("受伤后：" + JF1.getHp());
    }
}
