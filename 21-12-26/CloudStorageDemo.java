
abstract class CloudFile {

    static final double MAX_SIZE = 1000.0;

    String fileName;
    double size;


    CloudFile(String fileName, double size) {
        this.fileName = fileName;
        this.size = size;
    }

  
    void validateFile() {
        if (size > 0 && size <= MAX_SIZE) {
            System.out.println("File is Valid");
        } else {
            System.out.println("File Size Exceeded");
        }
    }

  
    abstract double calculateCost();
}


class ImageFile extends CloudFile {

    ImageFile(String fileName, double size) {
        super(fileName, size);
    }

    @Override
    double calculateCost() {
        return size * 2;
    }
}


class VideoFile extends CloudFile {

    VideoFile(String fileName, double size) {
        super(fileName, size);
    }

    @Override
    double calculateCost() {
        return size * 5;
    }
}


class DocumentFile extends CloudFile {

    DocumentFile(String fileName, double size) {
        super(fileName, size);
    }

    @Override
    double calculateCost() {
        return size * 1;
    }
}

class CloudStorageDemo {

    public static void main(String[] args) {

        ImageFile image = new ImageFile("Photo.jpg", 100);

        VideoFile video = new VideoFile("Movie.mp4", 200);

        DocumentFile document =
                new DocumentFile("Notes.pdf", 50);

        System.out.println("IMAGE FILE");
        image.validateFile();
        System.out.println("Storage Cost: Rs. " + image.calculateCost());

        System.out.println();

        System.out.println("VIDEO FILE");
        video.validateFile();
        System.out.println("Storage Cost: Rs. " + video.calculateCost());

        System.out.println();

        System.out.println("DOCUMENT FILE");
        document.validateFile();
        System.out.println("Storage Cost: Rs. " + document.calculateCost());
    }
}
