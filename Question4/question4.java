package Question4;

public class question4 {
    public static void main(String[] args) {
        PhysicalMedia musicDvd = new MusicDvd("Baby be Mine", 1982, 50000.0, 4.5);
        PhysicalMedia magazine = new Magazine("Nintendo Power #82", 1997, 25000.0, "Nintendo", 36);
        PhysicalMedia vinyl    = new Vinyl("Song of The Wind", 1967, 350000.0, 12);

        musicDvd.getDescription();
        System.out.println();
        magazine.getDescription();
        System.out.println();
        vinyl.getDescription();
    }
}

class PhysicalMedia {
    private final String title;
    private final int releaseYear;
    private final double price;

    public PhysicalMedia(String title, int releaseYear, double price) {
        this.title       = title;
        this.releaseYear = releaseYear;
        this.price       = price;
    }

    public void getDescription() {
        System.out.println("Title: " + title);
        System.out.println("Release Year: " + releaseYear);
        // Casting (int) dihapus, mencetak double murni
        System.out.println("Price: " + price); 
    }

    public String getTitle()     { return title; }
    public int getReleaseYear()  { return releaseYear; }
    public double getPrice()     { return price; }
}

class MusicDvd extends PhysicalMedia {
    private final double runtime;

    public MusicDvd(String title, int releaseYear, double price, double runtime) {
        super(title, releaseYear, price);
        this.runtime = runtime;
    }

    @Override
    public void getDescription() {
        super.getDescription();
        System.out.println("Runtime: " + runtime + " minutes");
    }
}

class Magazine extends PhysicalMedia {
    private final String author;
    private final int numPages;

    public Magazine(String title, int releaseYear, double price, String author, int numPages) {
        super(title, releaseYear, price);
        this.author   = author;
        this.numPages = numPages;
    }

    @Override
    public void getDescription() {
        super.getDescription();
        System.out.println("Author: " + author);
        System.out.println("Number of Pages: " + numPages);
    }
}

class Vinyl extends PhysicalMedia {
    private final int size;

    public Vinyl(String title, int releaseYear, double price, int size) {
        super(title, releaseYear, price);
        this.size = size;
    }

    @Override
    public void getDescription() {
        super.getDescription();
        System.out.println("Size in inches: " + size);
    }
}