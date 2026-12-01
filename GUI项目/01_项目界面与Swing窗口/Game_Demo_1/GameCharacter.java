package Game_Demo_1;

public class GameCharacter {
    public static void main(String[] args) {
        System.out.println("程序启动成功");
        String name = "捷风";
        System.out.println("角色名：" + name);
        char roleType = 'J';
        System.out.println("职业：" + roleType);
        byte level = 50;
        int hp = 250;
        short maxHp = 300;
        System.out.println("等级" + level + "血量" + hp + "/" + maxHp);
        float speedRate = 1.25f;
        long exp = 1258000L;
        boolean ultReady = true;
        System.out.println("移速" + speedRate + "经验" + exp + "大招状态" + ultReady);
        System.out.println("╔════════════════════╗");
        System.out.println("║   角色档案卡       ║");
        System.out.println("╠════════════════════╣");
        System.out.println("║ " + name + "(" + roleType + ")  Lv." + level);
        System.out.println("║ HP:" + hp + "/" + maxHp);
        System.out.println("╚════════════════════╝");
        double expRate = level / 100.00;
        System.out.println("经验倍率" + expRate);
        int expInt = (int) expRate;
        System.out.println("取整后的倍率：" + expInt);
        Agent JF1 = new Agent("捷风", 200);
        // JF1.showInfo();
        System.out.println(JF1.getHp());
        // JF1.setHp(-10);
        System.out.println(JF1.getHp());
        JF1.takeDamage(50);
        System.out.println(JF1.getName() + " 剩余:" + JF1.getHp());
    }
}
