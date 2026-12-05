public class C {

    public static float Dot(Vector3 vec1, Vector3 vec2){
        return (vec1.x * vec2.x) + (vec1.y * vec2.y) + (vec1.z * vec2.z);
        }
    
    public static Vector3 Cross(Vector3 vec1, Vector3 vec2){
        Vector3 result = new Vector3((vec1.y * vec2.z) - (vec1.z * vec2.y), (vec1.z * vec2.x) - (vec1.x * vec2.z), (vec1.x * vec2.y) - (vec1.y * vec2.x));
        return result;
    }

    public static float Triple(Vector3 a, Vector3 b, Vector3 c){
        float output = Dot(a,(Cross(b, c))); 
        return output;
    }


    public static Vector3 Add(Vector3 a, Vector3 b){
        return  new  Vector3(a.x + b.x, a.y + b.y, a.z + b.z);
    }

    public static Vector3 Subtract(Vector3 a, Vector3 b){
        return  new  Vector3(a.x - b.x, a.y - b.y, a.z - b.z);
    }
    
    public static Vector3 Scale(Vector3 a, float scale){
        return new Vector3(a.x * scale, a.y * scale, a.z * scale);
    }


    public static boolean Equals(Vector3 vec1, Vector3 vec2){
        return (vec1.x == vec2.x && vec1.y == vec2.y && vec2.z == vec1.z);
    }
    


}
