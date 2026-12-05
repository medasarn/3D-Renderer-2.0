
public class Line {
    public Vector3 init;
    public Vector3 slope;
    public float range;
    public Line(){
        range = Integer.MAX_VALUE;
        range = 0.5f;
    }
    
    public Line( float range, Vector3 p1, Vector3 p2){
        init = p2;
        this.range = range;
        slope = p1.Subtract(p2);
    }

    public Line(Vector3 init, Vector3 slope, float range){
        this.init = init;
        this.slope = slope;
        this.range = range;
    }

    public boolean Intersects(Plane plane){

        if(plane.normal.Dot(slope) == 0){
            return  false;
        }


        float alpha;
        float beta;
        float gamma;

        Vector3 omega = C.Subtract(init, plane.init);

        Vector3 common = C.Cross(plane.slope1, slope);
        float denom = plane.slope0.Dot(common);

        alpha = omega.Dot(common)/denom;
        beta = omega.Dot(slope.Cross(plane.slope0))/denom;
        gamma = -omega.Dot(plane.slope0.Cross(plane.slope1))/denom;



        if(alpha <= plane.range0 && -plane.range0 <= alpha     &&        beta <= plane.range1 && beta >= -plane.range1){
            if(0 <= gamma && gamma <= range){
            return true;
            }
        }

        return false;
    }
    @Override
    public  String toString(){
        return init + " + 𝛄" + slope;
    }
}
