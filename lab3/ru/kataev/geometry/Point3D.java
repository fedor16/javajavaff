package ru.kataev.geometry;

public class Point3D extends Point {
    private int z;

    public Point3D(int x, int y, int z) {
        super(x, y);
        this.z = z;
    }

    @Override
    public Point3D clone() {
        return new Point3D(x, y, z);
    }

    @Override
    public boolean equals(Object other) {
        return super.equals(other) && z == ((Point3D) other).z;
    }

    @Override
    public int hashCode() {
        return 31 * super.hashCode() + z;
    }

    @Override
    public String toString() {
        return "{" + x + ";" + y + ";" + z + "}";
    }
}
