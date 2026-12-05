
public class Ray extends Line {

    Vector2 relative;
    Camera cam;
    Vector3 pixel;


    @SuppressWarnings("OverridableMethodCallInConstructor")
    public Ray(Camera cam, Vector2 pixel1){
        super();
        this.cam = cam;
        init = cam.position;
        this.pixel = new Vector3(pixel1.x, 0, pixel1.y);
        relative = new Vector2(pixel.x-cam.focalPoint.x, -cam.focalPoint.y);
        updateSlope();

    }
    
    public boolean CollidesWithCube(){
        updateSlope();

    
        for(Cube cube : World.cubes){
            for(int i = 0; i<6; i++){
                if(Intersects(cube.sides[i]))
                return true;
            }
        }

        return false;
    }

    public void updateSlope(){


        float rotation = (float)-cam.rotation.value;

        float cos = (float)Math.cos(Math.toRadians(rotation));
        float sin = (float) Math.sin(Math.toRadians(rotation));


        Vector2 relativePrime = new Vector2(relative.x * cos - relative.y * sin,relative.x * sin + relative.y * cos);

        slope = new Vector3(relativePrime.x, relativePrime.y, pixel.z - cam.height/2);

    }
}
