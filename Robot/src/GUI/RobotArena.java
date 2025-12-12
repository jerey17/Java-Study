package Robot;

import javafx.scene.canvas.GraphicsContext;

import java.util.ArrayList;

public class RobotArena {
    double xSize, ySize;                          // Arena的大小
    private ArrayList<Robot> allRobots;           // 存储Arena中所有机器人的列表



    /**
     * 构造指定大小的Arena
     * @param xS Arena的x方向大小
     * @param yS Arena的y方向大小
     */
    RobotArena(double xS, double yS) {
        xSize = xS;
        ySize = yS;
        allRobots = new ArrayList<Robot>();       // 初始化机器人列表

        //allRobots.add(new SimpleRobot(xS/2,yS/2,15,45,10));
        //allRobots.add(new WhiskerRobot(xS/2,yS/2,15,0,5));
        allRobots.add(new BeamRobot(xS/2,yS/2,15,0,5));
    }

    /**
     * 返回Arena的x方向大小
     * @return x方向大小
     */
    public double getXSize() {
        return xSize;
    }

    /**
     * 返回Arena的y方向大小
     * @return y方向大小
     */
    public double getYSize() {
        return ySize;
    }


    /**
     * 将一个机器人添加到Arena
     * @param
     */
    public void addRobot() {
        allRobots.add(new WhiskerRobot(xSize/2+130,ySize/2,20,45,10));
    }

    public ArrayList<Robot> getAllRobots(){
        return this.allRobots;
    }

    /**
     * 在Arena中绘制所有机器人
     * @param
     */
    public void drawArena(MyCanvas mc) {
        for (Robot r : allRobots) {
            r.drawRobot(mc);   // 绘制每个机器人
        }
    }

    /**
     * 检查Arena中所有机器人的状态，例如是否碰撞到边界，是否需要改变角度等
     */
    public void checkRobots() {
        for (Robot r : allRobots) {
            r.checkRobot(this);  // 检查每个机器人的状态
        }
    }

    /**
     * 调整所有机器人的位置，移动任何正在移动的机器人
     */
    public void adjustRobots() {
        for (Robot r : allRobots) {
            r.adjustRobot();  // 调整每个机器人的位置
        }
    }

    /**
     * 返回Arena中所有机器人的描述
     * @return 包含所有机器人描述的字符串列表
     */
    public ArrayList<String> describeAll() {
        ArrayList<String> ans = new ArrayList<String>();  // 初始化空列表
        for (Robot r : allRobots) {
            ans.add(r.toString());  // 添加每个机器人的描述
        }
        return ans;  // 返回描述列表
    }

    public double CheckRobotAngle(double x,double y,double rad,double ang,int notID){
        double ans = ang;
        if(x < rad || x > xSize -rad) ans = 180-ans;
        if(y < rad || y > ySize -rad) ans = - ans;
        for(Robot r : allRobots){
            if(r.getID() != notID && r.hitting(x,y,rad)) ans = 180*Math.atan2(y-r.getY(),x-r.getX())/Math.PI;
        }


        return ans;
    }



    public boolean checkCollision(Robot r) {
        for (Robot other : allRobots) {
            if (other != r && other.hitting(r)) {
                return true;  // 如果与其他机器人发生碰撞，返回true
            }
        }
        return false;  // 如果没有碰撞，返回false
    }
}

