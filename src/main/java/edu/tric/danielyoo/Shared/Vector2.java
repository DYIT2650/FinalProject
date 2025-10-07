package edu.tric.danielyoo.Shared;

public class Vector2 {
    private int x, y;
    
    public int getY() {
        return y;
    }

    public int getX() {
        return x;
    }

    public Vector2(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public Vector2 add(Vector2 other) {
        return new Vector2(this.x + other.x, this.y + other.y);
    }
    
    public Vector2 subtract(Vector2 other) {
        return new Vector2(this.x - other.x, this.y - other.y);
    }

    @Override
    public String toString(){
        return String.format("(%.1f, %.1f)", this.x, this.y);
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vector2 v2 = (Vector2) obj;
        return this.getX() == v2.getX() && this.getY() == v2.getY();
    }
}