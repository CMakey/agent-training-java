import java.awt.*;
import java.awt.image.BufferedImage;
import java.nio.file.*;
import java.util.*;
import javax.swing.*;
import javax.imageio.ImageIO;
public class PrepSmoke {
 static int count=0;static final Path out=Path.of("outputs/特工训练营_HTML/GUI预备课/实测");
 static void check(boolean test,String msg){if(!test)throw new AssertionError(msg);count++;System.out.println("通过："+msg);}
 static java.util.List<Component> all(Container p){java.util.List<Component> a=new ArrayList<>();for(Component c:p.getComponents()){a.add(c);if(c instanceof Container)a.addAll(all((Container)c));}return a;}
 static JFrame open(String name)throws Exception{Set<Frame> before=new HashSet<>(Arrays.asList(Frame.getFrames()));Class.forName(name).getMethod("showWindow").invoke(null);for(Frame f:Frame.getFrames())if(f instanceof JFrame&&!before.contains(f))return (JFrame)f;throw new AssertionError(name);}
 static void dispose(){for(Frame f:Frame.getFrames())f.dispose();}
 static <T> T first(JFrame f,Class<T> cls){return cls.cast(all(f.getContentPane()).stream().filter(cls::isInstance).findFirst().orElseThrow());}
 static boolean label(JFrame f,String text){return all(f.getContentPane()).stream().anyMatch(c->c instanceof JLabel&&((JLabel)c).getText().equals(text));}
 static JButton button(JFrame f,String text){return (JButton)all(f.getContentPane()).stream().filter(c->c instanceof JButton&&((JButton)c).getText().equals(text)).findFirst().orElseThrow();}
 static void shot(JFrame f,String name)throws Exception{f.validate();Container pane=f.getContentPane();BufferedImage im=new BufferedImage(pane.getWidth(),pane.getHeight(),BufferedImage.TYPE_INT_RGB);Graphics2D g=im.createGraphics();pane.printAll(g);g.dispose();ImageIO.write(im,"png",Path.of("outputs/特工训练营_HTML/assets/"+name+".png").toFile());}
 public static void main(String[]args)throws Exception{
 Files.createDirectories(out);SwingUtilities.invokeAndWait(()->{try{
 for(String name:new String[]{"P01Window","P01Title","P01Label","P01Order","P01Task","P01Supported","P01Answer","P02Button","P02Click","P02Input","P02Validate","P02Switch","P02Method","P02Bug","P02Task","P02Supported","P02Answer"}){JFrame f=open(name);check(f.isShowing(),name+"实际窗口可显示");if(name.equals("P01Label")){shot(f,"prep-01-label");}dispose();}
 JFrame f=open("P01Answer");check(f.getWidth()==500&&f.getHeight()==300,"第1课参考宽高500×300");check(f.getTitle().equals("特工训练营 · 报到窗口"),"第1课参考标题");check(label(f,"欢迎来到特工训练营"),"第1课参考标签已添加");check(f.getDefaultCloseOperation()==JFrame.EXIT_ON_CLOSE,"第1课关闭配置结束单窗口程序");Dimension screen=Toolkit.getDefaultToolkit().getScreenSize();check(Math.abs(f.getX()-(screen.width-500)/2)<=2&&Math.abs(f.getY()-(screen.height-300)/2)<=50,"第1课按屏幕居中");f.setSize(600,300);check(f.getWidth()==600,"窗口可调整大小");dispose();
 f=open("P01Order");check(f.getTitle().equals("特工训练营 · 报到窗口")&&f.getWidth()==500,"后一次设置覆盖同项设置");dispose();
 f=open("P01Bug");check(!f.isVisible()&&!label(f,"欢迎来到特工训练营"),"第1课故障：未显示且未add标签");dispose();
 f=open("P02Click");check(label(f,"等待报到"),"第2课点击前等待状态");button(f,"报到").doClick();check(label(f,"报到成功，准备训练！"),"点击监听改变标签");shot(f,"prep-02-click");dispose();
 f=open("P02Input");first(f,JTextField.class).setText("猎鹰");button(f,"报到").doClick();check(label(f,"欢迎你，猎鹰"),"基础getText显示代号");dispose();
 f=open("P02Answer");JTextField name=first(f,JTextField.class);name.setText("猎鹰");button(f,"报到").doClick();check(label(f,"欢迎你，猎鹰")&&f.getTitle().contains("猎鹰已报到"),"报到同时更新标签与标题");name.setText("夜莺");check(label(f,"欢迎你，猎鹰"),"只编辑输入不会自动执行报到");button(f,"报到").doClick();check(label(f,"欢迎你，夜莺")&&f.getTitle().contains("夜莺已报到"),"第二次点击读取当前值");shot(f,"prep-02-answer");button(f,"清空").doClick();check(name.getText().isEmpty()&&label(f,"等待报到")&&f.getTitle().equals("特工训练营 · 报到窗口"),"清空恢复三个状态");name.setText("   ");button(f,"报到").doClick();check(label(f,"请先输入代号")&&f.getTitle().equals("特工训练营 · 报到窗口"),"空格输入不显示成功");name.setText(" 灰狼 ");button(f,"报到").doClick();check(label(f,"欢迎你，灰狼"),"去掉两端空格后仍可继续报到");dispose();
 f=open("P02Switch");check(button(f,"开始训练").isEnabled()&&!button(f,"重新准备").isEnabled(),"按钮启用初始状态");button(f,"开始训练").doClick();check(!button(f,"开始训练").isEnabled()&&button(f,"重新准备").isEnabled(),"setEnabled切换状态");button(f,"重新准备").doClick();check(button(f,"开始训练").isEnabled()&&!button(f,"重新准备").isEnabled(),"重新准备恢复按钮状态");dispose();
 f=open("P02Bug");first(f,JTextField.class).setText("猎鹰");button(f,"报到").doClick();check(label(f,"欢迎你，"),"第2课故障可复现：提前读取未取得代号");dispose();
 check(P02Method.makeWelcome("夜莺").equals("欢迎你，夜莺"),"可选简单方法返回欢迎语");
 System.out.println("PREP_GUI_PASS="+count);
 }catch(Exception ex){throw new RuntimeException(ex);}finally{dispose();}});System.exit(0);
 }
}
