

public class App { 

    static Camera cam;
    static Frame frame;
    static PlayerController player;
    static public float frameRate;
    @SuppressWarnings("unused")
    public static void main(String[] args) throws Exception {


    Cube side1 = new Cube(new Vector3(110, 100, 5), new Vector3(30, 5, 5));
    Cube side = new Cube(new Vector3(110, 100, 35), new Vector3(30, 5, 5));
    Cube side3 = new Cube(new Vector3(110, 100, 20), new Vector3(5,5, 30));

    Cube square = new Cube(new Vector3(300, 300, 10), new Vector3(10, 10, 10));


    /*
    Cube O1 = new Cube(new Vector3(157.75f, 100, 5), new Vector3(25, 5, 5));d
    Cube O3 = new Cube(new Vector3(147.5f, 100, 20), new Vector3(5, 5, 35));

    Cube Y1 = new Cube(new Vector3(205, 100, 15), new Vector3(20, 5, 5));
    Cube Y2 = new Cube(new Vector3(215, 100, 20), new Vector3(5,5, 40));
    Cube Y3 = new Cube(new Vector3(195, 100, 25), new Vector3(5,5, 25));
    Cube Y4 = new Cube(new Vector3(205, 100, 2.25f), new Vector3(20, 5, 5));
    
     */
        frameRate = 10;
        
        for(int i = 0; i<6; i++){
            //System.out.println(cube.sides[i].toStringScalar());
        }
        
        int width = 1450;
        int height = 900;
        cam = new Camera(new Vector3(10, 0,0), 600, width, height);
        
        frame = new Frame(cam, width, height);   

        player = new PlayerController(frame, cam);

        Vector2 v2 = new Vector2(1,2);
        Vector2 v3 = new Vector2(1,1);
        float hello = v2.x;

        startRefresh();
    }

    private static void startRefresh(){
        final double targetTimePerFrame = 1000/frameRate;
        long lastFrameAt = System.currentTimeMillis();
        while (true) {
                long elapsedTime = System.currentTimeMillis() - lastFrameAt;
                if(elapsedTime > targetTimePerFrame){
                        lastFrameAt = System.currentTimeMillis();
                        update();
                }
        }
    }
    static public void update(){
        frame.updateFrame();
        player.update();
    }
}