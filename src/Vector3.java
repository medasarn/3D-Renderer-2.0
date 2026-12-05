public class Vector3 extends Vector2{
    public float z;

    public Vector3(float x, float y, float z){
        super(x,y);
        this.z = z;
        
    }


    @Override
    public float setMagnitude(){
        magnitude =(float) Math.sqrt(Math.pow(x, 2) + Math.pow(y,2) + Math.pow(z,2));
        return magnitude;
    }

    @Override
    public String toString(){
        String output = "[" + x + ", " + y + ", " + z + "]";
        return output;
    }




    public Vector3 Add(Vector3 b){
        return  new  Vector3(x + b.x, y + b.y, z + b.z);
    }

    @Override
    public Vector3 Scale(float scale){
        return new Vector3(x * scale, y * scale, z * scale);
    }

    public boolean Equals(Vector3 vec2){
        Vector3 vec1 = this;
        return (vec1.x == vec2.x && vec1.y == vec2.y && vec2.z == vec1.z);
    }

    public Vector3 Subtract(Vector3 b){
        Vector3 a = this;
        return  new  Vector3(a.x - b.x, a.y - b.y, a.z - b.z);
    }

    public float Dot(Vector3 vec2){
        Vector3 vec1 = this;
        return (vec1.x * vec2.x) + (vec1.y * vec2.y) + (vec1.z * vec2.z);
        }

    public  Vector3 Cross(Vector3 vec2){
        Vector3 vec1 = this;
        Vector3 result = new Vector3((vec1.y * vec2.z) - (vec1.z * vec2.y), (vec1.z * vec2.x) - (vec1.x * vec2.z), (vec1.x * vec2.y) - (vec1.y * vec2.x));
        return result;
    }
}
