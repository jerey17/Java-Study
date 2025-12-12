package section2;

import java.net.http.HttpRequest;

public class Window {
    int width,height;
    Window(){
        width = 100;
        height = 100;
        System.out.println("Sum is" + (width+height));
    }

    Window(int x,int y){
        width = x;
        height = y;
        System.out.println("Sum is" + (width+height));
    }

    public static void main(String[] args) {
        Window win1 = new Window();
        Window win2 = new Window(1920,1080);
        win1 = new Window(20,20);
        System.out.println("width=" + win1.width + " height=" + win1.height);
        System.out.println("width=" + win2.width + " height=" + win2.height);
    }
}
