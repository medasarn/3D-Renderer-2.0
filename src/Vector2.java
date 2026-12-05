public class Vector2 {
    public float x;
    public float y;
    public float magnitude;

    public Vector2(float x, float y){
        this.x = x;
        this.y = y;
    }

    public float setMagnitude(){
        magnitude =(float) Math.sqrt(Math.pow(x, 2) + Math.pow(y,2));
        return  magnitude;
    }
    @Override
    public String toString() {
        String output = "[" + x + ", " + y +  "]";
        return output; 
    }

    public Vector2 Add(Vector2 b){
        return  new  Vector2(x + b.x, y + b.y);
    }

    public Vector2 Scale(float scale){
        return new Vector2(x * scale, y * scale);
    }

    public boolean Equals(Vector2 vec2){
        Vector2 vec1 = this;
        return (vec1.x == vec2.x && vec1.y == vec2.y);
    }

    public Vector2 Subtract(Vector2 b){
        Vector2 a = this;
        return  new  Vector2(a.x - b.x, a.y - b.y);
    }
}
