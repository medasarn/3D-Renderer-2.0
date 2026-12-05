public class Cube {
    Vector3 pos;
    Vector3 size;

    Plane[] sides = new Plane[6];

    public Cube(Vector3 pos1, Vector3 size1){
        pos = pos1;
        size = size1;

        sides[0] = new Plane(pos.Add(new Vector3(pos.x, pos.y, pos.z-size.z)), new Vector3(1, 0, 0), new Vector3(0,1,0), size.x, size.y);
        sides[1] = new Plane(pos.Add(new Vector3(pos.x, pos.y, pos.z + size.z)), new Vector3(1, 0, 0), new Vector3(0,1,0), size.x, size.y);

        sides[2] = new Plane(pos.Add(new Vector3(pos.x, pos.y - size.y, pos.z)), new Vector3(1, 0, 0), new Vector3(0,0,1), size.x, size.z);
        sides[3] = new Plane(pos.Add(new Vector3(pos.x, pos.y + size.y, pos.z)), new Vector3(1, 0, 0), new Vector3(0,0,1), size.x, size.z);

        sides[4] = new Plane(pos.Add(new Vector3(pos.x - size.x, pos.y, pos.z)), new Vector3(0, 1, 0), new Vector3(0,0,1), size.y, size.z);
        sides[5] = new Plane(pos.Add(new Vector3(pos.x + size.x, pos.y, pos.z)), new Vector3(0, 1, 0), new Vector3(0,0,1), size.y, size.z);

        World.cubes.add(this);
    }
}
