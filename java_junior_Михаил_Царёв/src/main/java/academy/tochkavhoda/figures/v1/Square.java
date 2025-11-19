package academy.tochkavhoda.figures.v1;

import java.util.Objects;

public class Square {
    private Point topLeft;
    private int size;

    
    public Square(Point topLeft, int size) {
        if (size <= 0) throw new IllegalArgumentException("Size must be positive");
        this.topLeft = new Point(topLeft.getX(), topLeft.getY());
        this.size = size;
    }

    
    public Square(int xLeft, int yTop, int size) {
        if (size <= 0) throw new IllegalArgumentException("Size must be positive");
        this.topLeft = new Point(xLeft, yTop);
        this.size = size;
    }

    
    public Square(int size) {
        if (size <= 0) throw new IllegalArgumentException("Size must be positive");
        
        this.topLeft = new Point(0, -size);
        this.size = size;
    }

    
    public Square() {
        this.topLeft = new Point(0, -1); 
        this.size = 1;
    }

    
    public Point getTopLeft() {
        return new Point(topLeft.getX(), topLeft.getY());
    }

    
    public Point getBottomRight() {
        return new Point(topLeft.getX() + size, topLeft.getY() + size);
    }

    
    public void setTopLeft(Point topLeft) {
        this.topLeft = new Point(topLeft.getX(), topLeft.getY());
    }

    
    public int getLength() {
        return size;
    }

    
    public void moveTo(int x, int y) {
        this.topLeft = new Point(x, y);
    }

    
    public void moveTo(Point point) {
        this.topLeft = new Point(point.getX(), point.getY());
    }

    
    public void moveRel(int dx, int dy) {
        this.topLeft = new Point(topLeft.getX() + dx, topLeft.getY() + dy);
    }

    
    public void resize(double ratio) {
        if (ratio <= 0) throw new IllegalArgumentException("Ratio must be positive");
        this.size = (int) (this.size * ratio);
    }

    
    public double getArea() {
        return (double) size * size;
    }

    
    public double getPerimeter() {
        return 4.0 * size;
    }

    
    public boolean isInside(int x, int y) {
        int left = topLeft.getX();
        int top = topLeft.getY();
        int right = left + size;
        int bottom = top + size;

        return x >= left && x <= right && y >= top && y <= bottom;
    }

    
    public boolean isInside(Point point) {
        return isInside(point.getX(), point.getY());
    }

    
    public boolean isIntersects(Square square) {
        
        int left1 = this.topLeft.getX();
        int right1 = left1 + this.size;
        int top1 = this.topLeft.getY();
        int bottom1 = top1 + this.size;

        int left2 = square.topLeft.getX();
        int right2 = left2 + square.size;
        int top2 = square.topLeft.getY();
        int bottom2 = top2 + square.size;

        
        if (right1 < left2 || left1 > right2) return false; 
        if (bottom1 < top2 || top1 > bottom2) return false; 

        return true;
    }

    public boolean isInside(Square square) {
        
        int left1 = this.topLeft.getX();
        int right1 = left1 + this.size;
        int top1 = this.topLeft.getY();
        int bottom1 = top1 + this.size;

        int left2 = square.topLeft.getX();
        int right2 = left2 + square.size;
        int top2 = square.topLeft.getY();
        int bottom2 = top2 + square.size;

        return left2 >= left1 && right2 <= right1 && top2 >= top1 && bottom2 <= bottom1;
    }

    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Square square = (Square) o;
        return size == square.size && Objects.equals(topLeft, square.topLeft);
    }

    @Override
    public int hashCode() {
        return Objects.hash(topLeft, size);
    }
}
