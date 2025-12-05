package ex51;

public class LineSub extends Point {
        private Point end;

        public LineSub(int x1, int y1, int x2, int y2) {
            super(x1, y1); // Điểm bắt đầu
            this.end = new Point(x2, y2); // Điểm kết thúc
        }

        public Point getEnd() {
            return end;
        }

        public void setEnd(Point end) {
            this.end = end;
        }

        public int getEndX() {
            return end.getX();
        }

        public int getEndY() {
            return end.getY();
        }

        public void setEndX(int x) {
            end.setX(x);
        }

        public void setEndY(int y) {
            end.setY(y);
        }

        public void setEndXY(int x, int y) {
            end.setXY(x, y);
        }

        public double getLength() {
            int xDiff = end.getX() - this.x;
            int yDiff = end.getY() - this.y;
            return Math.sqrt(xDiff * xDiff + yDiff * yDiff);
        }

    @Override
    public String toString() {
        return "LineSub{" +
                "end=" + end +
                ", x=" + x +
                ", y=" + y +
                '}';
    }
}
