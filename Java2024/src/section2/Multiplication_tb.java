package section2;

public class Multiplication_tb {

    private int maxNum;               // 最大的乘数
    private int[][] tableData;        // 2D数组，用于存储乘法表

    /**
     * 创建一个乘法表，范围从1*1到maxN*maxN
     * @param maxN 最大的乘数
     */
    Multiplication_tb(int maxN) {
        maxNum = maxN;
        tableData = new int[maxNum][maxNum]; // 创建正确大小的数组
        makeTable(); // 调用makeTable方法填充数组
    }



    private void makeTable() {
        for (int i = 1; i <= maxNum; i++) {
            for (int j = 1; j <= maxNum; j++) {
                tableData[i - 1][j - 1] = i * j;
            }
        }
    }

    /**
     * 返回包含乘法表的字符串
     */
    public String toString() {
        String res = "RJMs 乘法表" + "\n";
        for (int i = 0; i < maxNum; i++) {
            for (int j = 0; j < maxNum; j++) {
                res += tableData[i][j] + "\t";
            }
            res += "\n";
        }
        return res;
    }

    public static void main(String[] args) {
        Multiplication_tb mt = new Multiplication_tb(10);
        System.out.print(mt.toString());
    }
}