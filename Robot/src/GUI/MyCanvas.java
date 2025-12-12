package Robot;

import javafx.scene.canvas.GraphicsContext;

import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.shape.ArcType;

import java.util.ArrayList;


public class MyCanvas {
    int xCanvasSize = 512;
    int yCanvasSize = 512;
    GraphicsContext gc;

    public MyCanvas(GraphicsContext g,int xcs,int ycs){
        gc = g;
        xCanvasSize = xcs;
        yCanvasSize = ycs;
    }

    public int getXCanvasSize(){return xCanvasSize;}
    public int getYCanvasSize(){return yCanvasSize;}

    public void clearCanvas(){gc.clearRect(0,0,xCanvasSize,yCanvasSize);}

    public void drawIt(Image i,double x,double y,double sz){
        gc.drawImage(i,xCanvasSize * (x-sz/2),yCanvasSize*(y-sz/2),xCanvasSize*sz,yCanvasSize*sz);
    }

    Color colFromChar (char c){
        Color ans = Color.BLACK;
        switch (c) {
            case 'y' :	ans = Color.YELLOW;
                break;
            case 'w' :	ans = Color.WHITE;
                break;
            case 'r' :	ans = Color.RED;
                break;
            case 'g' :	ans = Color.GREEN;
                break;
            case 'b' :	ans = Color.BLUE;
                break;
            case 'o' :	ans = Color.ORANGE;
                break;
        }
        return ans;
    }

    public void setFillColour (Color c) {
        gc.setFill(c);
    }

    public void showCircle(double x,double y,double rad,char col){
        setFillColour(colFromChar(col));
        gc.fillArc(x-rad,y-rad,rad*2,rad*2,0,360, ArcType.ROUND);
    }


    public void showWheel(double x ,double y,double rad,double angle){

        gc.setLineWidth(5); // 设置轮子的线宽

        // 半径，用于计算切点
        double radius = rad;

        // 第一个轮子的切点（圆的左侧）
        double startX1 = x + radius * Math.cos(Math.toRadians(angle+135)); // 切点1的X坐标
        double startY1 = y + radius * Math.sin(Math.toRadians(angle+135)); // 切点1的Y坐标
        double endX1 = x + radius * Math.cos(Math.toRadians(angle+45));    // 切点2的X坐标
        double endY1 = y + radius * Math.sin(Math.toRadians(angle+45));    // 切点2的Y坐标

        // 绘制第一个轮子（粗线）
        gc.strokeLine(startX1, startY1, endX1, endY1);

        // 第二个轮子的切点（圆的右侧）
        double startX2 = x + radius * Math.cos(Math.toRadians(angle-135)); // 切点3的X坐标
        double startY2 = y + radius * Math.sin(Math.toRadians(angle-135)); // 切点3的Y坐标
        double endX2 = x + radius * Math.cos(Math.toRadians(angle-45));    // 切点4的X坐标
        double endY2 = y + radius * Math.sin(Math.toRadians(angle-45));    // 切点4的Y坐标

        // 绘制第二个轮子（粗线）
        gc.strokeLine(startX2, startY2, endX2, endY2);
    }

    public void showWhisker(double x,double y, double rad ,double ang1,double ang2,double whiskerLength){
        // 计算触角的两个方向：±22.5°
        double angle1 = ang1 + ang2;  // 右侧触角方向
        double angle2 = ang1 - ang2;  // 左侧触角方向

        // 计算触角的位置，触角是相对于机器人圆心的
        double whisker1XStart = x + rad * Math.cos(Math.toRadians(angle1));
        double whisker1YStart = y + rad * Math.sin(Math.toRadians(angle1));
        double whisker1XEnd = x + (rad + whiskerLength) * Math.cos(Math.toRadians(angle1));
        double whisker1YEnd = y + (rad + whiskerLength) * Math.sin(Math.toRadians(angle1));

        double whisker2XStart = x + rad * Math.cos(Math.toRadians(angle2));
        double whisker2YStart = y + rad * Math.sin(Math.toRadians(angle2));
        double whisker2XEnd = x + (rad + whiskerLength) * Math.cos(Math.toRadians(angle2));
        double whisker2YEnd = y + (rad + whiskerLength) * Math.sin(Math.toRadians(angle2));

        // 绘制触角线（whiskers）
        gc.setStroke(Color.BLACK);  // 触角颜色设置为黑色
        gc.setLineWidth(2);  // 设置触角线宽
        gc.strokeLine(whisker1XStart, whisker1YStart, whisker1XEnd, whisker1YEnd);  // 绘制右侧触角
        gc.strokeLine(whisker2XStart, whisker2YStart, whisker2XEnd, whisker2YEnd);  // 绘制左侧触角
    }

    public void showLine(double x1, double y1, double x2,double y2) {
        gc.setStroke(Color.GREEN);  // 设置颜色
        gc.setLineWidth(2);             // 设置线宽
        gc.strokeLine(x1, y1, x2, y2);  // 绘制直线
    }

    public void fillBeamSector(ArrayList<Line> beamLines, double centerX, double centerY, double radius, double startAngle, double arcExtent) {
        // 初始化顶点列表
        ArrayList<Double> xPoints = new ArrayList<>();
        ArrayList<Double> yPoints = new ArrayList<>();

        // 添加弧形部分的点
        double angleStep = 0.5; // 每隔1度计算一个点，可以调整步长来改变弧形的平滑程度
        for (double angle = startAngle; angle <= startAngle + arcExtent; angle += angleStep) {
            double arcX = centerX + radius * Math.cos(Math.toRadians(angle));
            double arcY = centerY + radius * Math.sin(Math.toRadians(angle));
            xPoints.add(arcX);
            yPoints.add(arcY);
        }

        // 添加弧形的最后一个点
        double endArcX = centerX + radius * Math.cos(Math.toRadians(startAngle + arcExtent));
        double endArcY = centerY + radius * Math.sin(Math.toRadians(startAngle + arcExtent));
        xPoints.add(endArcX);
        yPoints.add(endArcY);

        for (Line line : beamLines) {
            if (xPoints.isEmpty() || xPoints.get(xPoints.size() - 1) != line.getX1() || yPoints.get(yPoints.size() - 1) != line.getY1()) {
                xPoints.add(line.getX1());
                yPoints.add(line.getY1());
            }
        }
        // 转换列表为数组
        double[] xArray = xPoints.stream().mapToDouble(Double::doubleValue).toArray();
        double[] yArray = yPoints.stream().mapToDouble(Double::doubleValue).toArray();

        // 设置填充颜色
        gc.setFill(Color.GREEN);

        // 填充多边形
        gc.fillPolygon(xArray, yArray, xArray.length);
    }

    public void fillSector(double centerX, double centerY, double radius, double startAngle, double arcExtent, Color fillColor) {
        // 计算外接矩形的左上角坐标
        double arcX = centerX - radius; // 外接矩形左上角X
        double arcY = centerY - radius; // 外接矩形左上角Y
        double arcDiameter = 2 * radius; // 外接矩形的宽度和高度（直径）

        // 设置填充颜色
        gc.setFill(fillColor);

        // 填充扇形
        gc.fillArc(arcX, arcY, arcDiameter, arcDiameter, startAngle, arcExtent, ArcType.ROUND);
    }





}






