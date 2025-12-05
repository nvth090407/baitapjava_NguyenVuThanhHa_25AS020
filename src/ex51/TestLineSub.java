package ex51;

public class TestLineSub {
        public static void main(String[] args) {

            LineSub line = new LineSub(1, 2, 4, 6);

            System.out.println(line); // In đoạn thẳng

            System.out.println("Start point = " + line.toString());
            System.out.println("End point = " + line.getEnd());

            System.out.println("Length = " + line.getLength());

            // Thay đổi điểm kết thúc
            line.setEndXY(10, 10);
            System.out.println("After changing end: " + line);
            System.out.println("New length = " + line.getLength());
        }
}
