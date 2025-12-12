package Robot;

import java.util.ArrayList;


public class WhiskerRobot extends SimpleRobot {
    private double whiskerLength = 20;  // 设置触角的长度
    private double speed = 10;          // 设置机器人速度
    private double whiskerAngle = 22.5;

    // 构造函数
    public WhiskerRobot(double x, double y, double r, double a, double s) {
        super(x, y, r, a);
        speed = s;
    }

    @Override
    protected String getStrType() {
        return "Whisker Robot";
    }

    @Override
    protected void drawRobot(MyCanvas mc) {
        super.drawRobot(mc);
        mc.showWhisker(this.x, this.y, this.rad, this.angle,this.whiskerAngle, this.whiskerLength);
    }

    protected void adjustRobot() {
        calX(speed, angle);
        calY(speed, angle);
    }

    protected double getWhiskerLength(){
        return whiskerLength;
    }

    protected ArrayList<Line> getWhiskerLine() {
        double rx1 = this.x + rad * Math.cos(Math.toRadians(angle+22.5));
        double ry1 = this.y + rad * Math.sin(Math.toRadians(angle+22.5));
        double rx2 = this.x + (rad+whiskerLength) * Math.cos(Math.toRadians(angle+22.5));
        double ry2 = this.y + (rad+whiskerLength) * Math.sin(Math.toRadians(angle+22.5));

        double lx1 = this.x + rad * Math.cos(Math.toRadians(angle-22.5));
        double ly1 = this.y + rad * Math.sin(Math.toRadians(angle-22.5));
        double lx2 = this.x + (rad+whiskerLength) * Math.cos(Math.toRadians(angle-22.5));
        double ly2 = this.y + (rad+whiskerLength) * Math.sin(Math.toRadians(angle-22.5));

        Line rightWhisker = new Line(rx1, ry1, rx2, ry2);
        Line leftWhisker = new Line(lx1, ly1, lx2, ly2);

        // 返回包含两个触角线的ArrayList
        ArrayList<Line> whiskerLines = new ArrayList<>();
        whiskerLines.add(rightWhisker);
        whiskerLines.add(leftWhisker);

        return whiskerLines;
    }

    protected boolean hitting(Line wall) {

        ArrayList<Line> whiskerLines = getWhiskerLine();

        // 检查右触角与墙壁是否相交
        if (whiskerLines.get(0).findintersection(wall)) {
            return true;
        }

        // 检查左触角与墙壁是否相交
        if (whiskerLines.get(1).findintersection(wall)) {
            return true;
        }

        return false;
    }


    public boolean hitting(Robot oRobot) {
        Line leftWhisker = getWhiskerLine().get(1);
        Line rightWhisker = getWhiskerLine().get(0);

        // 检查右触角与目标机器人是否发生碰撞
        double distanceToRobotRight = rightWhisker.distanceFrom(oRobot.getX(), oRobot.getY());
        if (distanceToRobotRight <= oRobot.getRad()) {
            return true;  // 如果右触角碰撞，返回 true
        }

        // 检查左触角与目标机器人是否发生碰撞
        double distanceToRobotLeft = leftWhisker.distanceFrom(oRobot.getX(), oRobot.getY());
        return distanceToRobotLeft <= oRobot.getRad();  // 如果左触角碰撞，返回 true
    }


    @Override
    protected void checkRobot(RobotArena ra) {
        ArrayList<Line> walls = new ArrayList<>();
        walls.add(new Line(0, 0, ra.getXSize(), 0));
        walls.add(new Line(ra.getXSize(), 0, ra.getXSize(), ra.getYSize()));
        walls.add(new Line(ra.getXSize(), ra.getYSize(), 0, ra.getYSize()));
        walls.add(new Line(0, ra.getYSize(), 0, 0));
        for (Line wall : walls) {
            if (hitting(wall)) {
                if (wall.getX1() == wall.getX2()) {
                    this.angle = 180 - angle;  // 触角碰到边界，调整方向
                } else if (wall.getY1() == wall.getY2()) {
                    this.angle = -angle;
                }
            }

            for (Robot other : ra.getAllRobots()) {
                if (other.getID() != this.robotID && hitting(other)) {
                    this.angle = 180 * Math.atan2(y - other.getY(), x - other.getX()) / Math.PI;  // 检测到其他机器人，调整方向

                }
            }
        }


    }


}
