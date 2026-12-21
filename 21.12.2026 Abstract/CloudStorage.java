
abstract class CloudFile {
    String fileName;
    double fileSize;

    static final double MAX_FILE_SIZE = 1000;

    CloudFile(String name, double size) {
        fileName = name;
        fileSize = size;
    }

    void validateFile() {
        if (fileSize > 0 && fileSize <= MAX_FILE_SIZE) {
            System.out.println("File Validation Successful");
            System.out.println("File Name: " + fileName);
            System.out.println("File Size: " + fileSize + " MB");
            System.out.println("Storage Cost: " + calculateCost());
        } else {
            System.out.println("Invalid File Size");
        }
    }

    abstract double calculateCost();
}

class ImageFile extends CloudFile {

    ImageFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateCost() {
        return fileSize * 2;
    }
}

class VideoFile extends CloudFile {

    VideoFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateCost() {
        return fileSize * 5;
    }
}

class DocumentFile extends CloudFile {

    DocumentFile(String name, double size) {
        super(name, size);
    }

    @Override
    double calculateCost() {
        return fileSize * 1;
    }
}

public class CloudStorage {
    public static void main(String[] args) {

        CloudFile f;

        f = new ImageFile("Photo.jpg", 100);
        f.validateFile();

        System.out.println();

        f = new VideoFile("Movie.mp4", 500);
        f.validateFile();

        System.out.println();

        f = new DocumentFile("Report.pdf", 50);
        f.validateFile();
    }
}
