package Game_Demo_1;

public class Agent {
    private String name;
    private int hp;

    public Agent(String name, int hp) {
        this.name = name;  // 初始化名字
        this.hp = hp;     // 初始化血量，保持原课堂写法
        System.out.println("a");
    }

    public void showInfo() {
        System.out.println("角色名称：" + name);
        System.out.println("当前血量：" + hp);
    }

    public String getName() { return name; }
    public int getHp() { return hp; }

    public void setHp(int hp) {
        if (hp < 0) this.hp = 0;
        else if (hp > 300) this.hp = 300;
        else this.hp = hp;
    }

    public void takeDamage(int damage) {
        setHp(hp - damage);
        System.out.println(name + " 受伤 -" + damage + " HP");
    }
}
