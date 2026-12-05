public class Plane {
    public Vector3 init;
    public Vector3 slope0;
    public Vector3 slope1;

    public Vector3 normal;

    public float constant;

    public float range0;
    public float range1;

    public Plane(){

    }

    public Plane(Vector3 a, Vector3 b, Vector3 c, float d, float e){
        init = a;
        slope0 = b;
        slope1 = c;
        normal = C.Cross(b, c);
        range0 = d;
        range1 = e;

        constant = -C.Dot(init, normal);
    }

    @Override
    public  String toString(){
        return init + " + ⍺" + slope0 + " + β" + slope1 + "   SIZE: " + range0 + " : " + range1;
    }

    public String toStringScalar(){
        return normal.x + "x + " + normal.y + "y + " + normal.z +"z + " + constant + " = 0";
    }
}
