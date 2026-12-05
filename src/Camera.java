public class Camera {

        public  Vector3 position;
        public Frame frame;
        public float width;
        public float height;

        public float focalLength;
        public float renderDistance;

        //Rotation Calculations
            public Reference rotation;
            public Vector2 center;
            public Vector2 direction;
            public Vector2 normal;
            public Vector2 focalPoint;

        

        Ray[][] rays;


    @SuppressWarnings("OverridableMethodCallInConstructor")
    public Camera(Vector3 pos, float focalLength, int width, int height){
        position = pos;
        this.focalLength = focalLength;
        rotation = new Reference(0d);
        this.width = width;
        this.height = height;

        center = new Vector2(width/2, 0);
        direction = new Vector2(width, 0); 
        direction.setMagnitude();
        normal = new Vector2(-(direction.y)/direction.magnitude, direction.x/direction.magnitude);
        normal = normal.Scale(-1);
        focalPoint = center.Add(normal.Scale(focalLength));



        createRays();

    }

        @SuppressWarnings("unused")
    void createRays(){

        
        int w = (int) width;
        int h = (int) height;
            
        rays = new Ray[(int)w][(int)h];

        for(int x = 0; x<w; x++){
            for(int y = 0; y<h; y++){
                rays[x][y] = new Ray(this, new Vector2(x,y));
            }
        }
    }

    public boolean[][] getRender(){
        boolean[][] render = new boolean[(int)width][(int)height];

        for(int x = 0; x<width; x++){
            for(int y = 0; y<height; y++){
                render[x][y] = rays[x][y].CollidesWithCube();
            }
        }
        return render;
    }

}
