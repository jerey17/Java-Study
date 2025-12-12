package Robot;

import javafx.scene.paint.Color;

import java.util.ArrayList;

public class BeamRobot extends WhiskerRobot{
    private double beamAngle = 45;
    private double beamLength = 20;
    private double Bspeed = 4;

    public BeamRobot(double x,double y,double r,double a,double s){
        super(x,y,r,a,s);
    }

    public BeamRobot(double x,double y,double r,double a,double s,double ba,double l){
        super(x,y,r,a,s);
        this.beamAngle = ba;
        this.beamLength =l;
    }

    private ArrayList<Line> getBeamLines() {
        ArrayList<Line> beamLines = new ArrayList<>();

        // 计算右触须的起点和终点
        double whisker1XStart = this.x + rad * Math.cos(Math.toRadians(angle + 22.5));
        double whisker1YStart = this.y + rad * Math.sin(Math.toRadians(angle + 22.5));
        double whisker1XEnd = this.x + (rad + getWhiskerLength()) * Math.cos(Math.toRadians(angle + 22.5));
        double whisker1YEnd = this.y + (rad + getWhiskerLength()) * Math.sin(Math.toRadians(angle + 22.5));

        // 计算左触须的起点和终点
        double whisker2XStart = this.x + rad * Math.cos(Math.toRadians(angle - 22.5));
        double whisker2YStart = this.y + rad * Math.sin(Math.toRadians(angle - 22.5));
        double whisker2XEnd = this.x + (rad + getWhiskerLength()) * Math.cos(Math.toRadians(angle - 22.5));
        double whisker2YEnd = this.y + (rad + getWhiskerLength()) * Math.sin(Math.toRadians(angle - 22.5));

        // 右扇形的另一边
        double rightBeamEndX = whisker1XStart + beamLength * Math.cos(Math.toRadians(angle + 22.5 + beamAngle));
        double rightBeamEndY = whisker1YStart + beamLength * Math.sin(Math.toRadians(angle + 22.5 + beamAngle));

        //mid
        double rightMidBeamEndX = whisker1XStart + beamLength * Math.cos(Math.toRadians(angle + 22.5 + beamAngle/2));
        double rightMidBeamEndY = whisker1YStart + beamLength * Math.sin(Math.toRadians(angle + 22.5 + beamAngle/2));

        // 左扇形的另一边
        double leftBeamEndX = whisker2XStart + beamLength * Math.cos(Math.toRadians(angle - 22.5 - beamAngle));
        double leftBeamEndY = whisker2YStart + beamLength * Math.sin(Math.toRadians(angle - 22.5 - beamAngle));

        double leftMidBeamEndX = whisker2XStart + beamLength * Math.cos(Math.toRadians(angle - 22.5 - beamAngle/2));
        double leftMidBeamEndY = whisker2YStart + beamLength * Math.sin(Math.toRadians(angle - 22.5 - beamAngle/2));

        // 添加右扇形两条边
        beamLines.add(new Line(whisker1XStart, whisker1YStart, whisker1XEnd, whisker1YEnd)); // 右触须本身
        beamLines.add(new Line(whisker1XStart, whisker1YStart, rightBeamEndX, rightBeamEndY)); // 右扇形的另一边
        beamLines.add(new Line(whisker1XStart,whisker1YStart,rightMidBeamEndX,rightMidBeamEndY));
        beamLines.add(new Line(whisker1XEnd,whisker1YEnd,rightMidBeamEndX,rightMidBeamEndY));
        beamLines.add(new Line(rightBeamEndX,rightBeamEndY,rightMidBeamEndX,rightMidBeamEndY));

        // 添加左扇形两条边
        beamLines.add(new Line(whisker2XStart, whisker2YStart, whisker2XEnd, whisker2YEnd)); // 左触须本身
        beamLines.add(new Line(whisker2XStart, whisker2YStart, leftBeamEndX, leftBeamEndY)); // 左扇形的另一边
        beamLines.add(new Line(whisker2XStart,whisker2YStart,leftMidBeamEndX,leftMidBeamEndY));
        beamLines.add(new Line(whisker2XEnd,whisker2YEnd,leftMidBeamEndX,leftMidBeamEndY));
        beamLines.add(new Line(leftBeamEndX,leftBeamEndY,leftMidBeamEndX,leftMidBeamEndY));


        return beamLines;
    }



    protected void adjustRobot() {
        calX(Bspeed, angle);
        calY(Bspeed, angle);
    }


    private boolean beamHitting(RobotArena ra) {
        ArrayList<Line> beamLines = getBeamLines();
        ArrayList<Line> walls = new ArrayList<>();

        // 添加墙壁
        walls.add(new Line(0, 0, ra.getXSize(), 0));
        walls.add(new Line(ra.getXSize(), 0, ra.getXSize(), ra.getYSize()));
        walls.add(new Line(ra.getXSize(), ra.getYSize(), 0, ra.getYSize()));
        walls.add(new Line(0, ra.getYSize(), 0, 0));

        // 检测光束与墙壁是否碰撞
        for (Line beam : beamLines) {
            for (Line wall : walls) {
                if (beam.findintersection(wall)) {
                    return true; // 光束与墙壁发生碰撞
                }
            }
        }

        // 检测光束与其他机器人是否碰撞
        for (Robot other : ra.getAllRobots()) {
            if (other != this) {
                for (Line beam : beamLines) {
                    if (beam.distanceFrom(other.getX(), other.getY()) <= other.getRad()) {
                        return true; // 光束检测到其他机器人
                    }
                }
            }
        }

        return false;
    }

    @Override
    protected void checkRobot(RobotArena ra) {

        // 检测光束是否检测到障碍物
        if (beamHitting(ra)) {
            System.out.println("Beam detected an object!");

            // 示例：调整方向（根据具体需求调整逻辑）
            this.angle = (this.angle + 90) % 360; // 碰撞后改变方向
        }
    }


    @Override
//    protected void drawRobot(MyCanvas mc) {
//        super.drawRobot(mc);
//        //mc.showWhisker(x,y,rad,angle,0,10);
//
//        // 获取所有框架线条
//        ArrayList<Line> beamLines = getBeamLines();
//
//        // 第一个扇形（右侧扇形）
//        double rightCenterX = this.x + rad * Math.cos(Math.toRadians(angle + 22.5)); // 右侧扇形的中心点X
//        double rightCenterY = this.y + rad * Math.sin(Math.toRadians(angle + 22.5)); // 右侧扇形的中心点Y
//        double rightStartAngle = angle + 22.5 + beamAngle; // 右侧扇形的起始角度
//        double rightArcExtent = beamAngle; // 右侧扇形的角度跨度
//
//        ArrayList<Line> rightBeamLines = new ArrayList<>(beamLines.subList(0, beamLines.size() / 2)); // 前半部分属于右侧扇形
//
//        mc.fillBeamSector(rightBeamLines, rightCenterX, rightCenterY, beamLength, rightStartAngle, rightArcExtent);
//
//        // 第二个扇形（左侧扇形）
//        double leftCenterX = this.x + rad * Math.cos(Math.toRadians(angle - 22.5)); // 左侧扇形的中心点X
//        double leftCenterY = this.y + rad * Math.sin(Math.toRadians(angle - 22.5)); // 左侧扇形的中心点Y
//        double leftStartAngle = angle - 22.5 - beamAngle/2; // 左侧扇形的起始角度
//        double leftArcExtent = beamAngle; // 左侧扇形的角度跨度
//
//        ArrayList<Line> leftBeamLines = new ArrayList<>(beamLines.subList(beamLines.size() / 2, beamLines.size())); // 后半部分属于左侧扇形
//
//        mc.fillBeamSector(leftBeamLines, leftCenterX, leftCenterY,  beamLength, leftStartAngle, leftArcExtent);
//
//        // 绘制框架
//        for (Line beam : beamLines) {
//            mc.showLine(beam.getX1(), beam.getY1(), beam.getX2(), beam.getY2());
//        }
//    }


    protected void drawRobot(MyCanvas mc) {
        super.drawRobot(mc);

        // 右侧扇形
        double rightCenterX = this.x + rad * Math.cos(Math.toRadians(angle + 22.5));
        double rightCenterY = this.y + rad * Math.sin(Math.toRadians(angle + 22.5));
        double rightStartAngle = angle + 22.5 - 2*beamAngle;
        double rightArcExtent = beamAngle;

        mc.fillSector(rightCenterX, rightCenterY, beamLength, rightStartAngle, rightArcExtent, Color.GREEN);

        // 左侧扇形
        double leftCenterX = this.x + rad * Math.cos(Math.toRadians(angle - 22.5));
        double leftCenterY = this.y + rad * Math.sin(Math.toRadians(angle - 22.5));
        double leftStartAngle = angle - 22.5 + beamAngle ;
        double leftArcExtent = beamAngle;

        mc.fillSector(leftCenterX, leftCenterY, beamLength, leftStartAngle, leftArcExtent,Color.GREEN);

        // 绘制框架线条
        ArrayList<Line> beamLines = getBeamLines();
        for (Line beam : beamLines) {
            mc.showLine(beam.getX1(), beam.getY1(), beam.getX2(), beam.getY2());
        }
    }





}
