import java.util.Scanner;

public class Main {
    public static void houseDraw() {
        Scanner scanner = new Scanner(System.in);
        int width, height;
        char charRoof, charWall;

        while (true) {
            System.out.println("Enter the width of the house");
            width = scanner.nextInt();
            if (width < 9 || width % 2 == 0) {
                System.out.println("Invalid width. Try again.");
                continue;
            }
            break;
        }
        while (true) {
            System.out.println("Enter the height of the house");
            height = scanner.nextInt();
            if (height < 4) {
                System.out.println("Invalid height. Try again.");
                continue;
            }
            break;
        }
        System.out.println("Enter the char for the house walls");
        charWall = scanner.next().charAt(0);
        System.out.println("Enter the char for the house roof");
        charRoof = scanner.next().charAt(0);

        for (int i = 0; i < width / 2 + 1; i++) {
            int rangeVal = width / 2 - i;
            for (int j = 0; j < width; j++) {
                if (j >= rangeVal && j < (width - rangeVal)) {
                    System.out.print(charRoof);
                } else {
                    System.out.print(" ");
                }

            }
            System.out.println();
        }
        int windowsRange = (width - 5) / 2;
        for (int j = 0; j < height; j++) {
            int i = 0;
            while (i < width) {
                if (i == 0 || j == 0 || i == width - 1 || j == height - 1) {
                    System.out.print(charWall);
                } else if (j == 2 && i == windowsRange) {
                    System.out.print("[] []");
                    i += 4;
                } else {
                    System.out.print(" ");
                }
                i++;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        houseDraw();
    }
}
