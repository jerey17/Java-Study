package consoleVersion;

public class ConsoleCanvas {
    private int xSize,ySize;
    private char[][] displayChars;


    public ConsoleCanvas(int xS,int yS){
        xSize = xS+2;
        ySize = xS+2;
        displayChars = new char[xSize][ySize];
        padChars(' ','#');

    }

    private void padChars(char pchar,char bchar){
        for(int i = 0;i<xSize;i++){
            for(int j=0;j<ySize;j++){
                if(i > 0 && i<xSize-1 && j>0 && j<ySize-1){
                    displayChars[i][j]=pchar;
                }
                else{
                    displayChars[i][j]=bchar;
                }
            }
        }

    }

    public void showIt(int x,int y,char ch){
        displayChars[x+1][y+1] = ch;
    }

    public String toString(){
        String ans = "";
        for(int yct = 0;yct<ySize;yct++){
            for(int xct=0;xct<xSize;xct++){
                ans += displayChars[xct][yct];
            }
            ans += '\n';
        }
        return ans;
    }
}
