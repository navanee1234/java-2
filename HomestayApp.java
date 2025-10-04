package book;
	import java.util.*;
	class Listing {
	    private int listingId;
	    private String title;
	    private String location;
	    private double pricePerNight;
	    private List<String> availableDates;
	    private Host host;
	    private List<Review> reviews;
	    public Listing(int listingId, String title, String location, double pricePerNight, Host host) {
	        this.listingId = listingId;
	        this.title = title;
	        this.location = location;
	        this.pricePerNight = pricePerNight;
	        this.host = host;
	        this.availableDates = new ArrayList<>();
	        this.reviews = new ArrayList<>();
	    }
	    public boolean isAvailable(String date) {
	        return availableDates.contains(date);
	    }
	    public void addAvailableDate(String date) {
	        if (!availableDates.contains(date)) availableDates.add(date);
	    }
	    public void bookDate(String date) {
	        availableDates.remove(date);
	    }
	    public void releaseDate(String date) {
	        availableDates.add(date);
	    }
	    public void addReview(Review r) {
	        reviews.add(r);
	    }
	    public double getAverageRating() {
	        if (reviews.isEmpty()) return 0;
	        double sum = 0;
	        for (Review r : reviews) sum += r.getRating();
	        return sum / reviews.size();
	    }
	    public String getTitle() { return title; }
	    public double getPricePerNight() { return pricePerNight; }
	    public Host getHost() { return host; }
	    public int getListingId() { return listingId; }
	    public void showAvailability() {
	        System.out.println("Available Dates: " + availableDates);
	    }
	}
	class Host {
	    private int hostId;
	    private String name;
	    private String contact;
	    private List<Listing> listings;

	    public Host(int hostId, String name, String contact) {
	        this.hostId = hostId;
	        this.name = name;
	        this.contact = contact;
	        this.listings = new ArrayList<>();
	    }
	    public void addListing(Listing listing) {
	        listings.add(listing);
	    }
	    public String getName() { return name; }
	    public List<Listing> getListings() { return listings; }
	}
	class Guest {
	    private int guestId;
	    private String name;
	    private String email;
	    private List<Booking> bookings;
	    public Guest(int guestId, String name, String email) {
	        this.guestId = guestId;
	        this.name = name;
	        this.email = email;
	        this.bookings = new ArrayList<>();
	    }
	    public void addBooking(Booking booking) {
	        bookings.add(booking);
	    }
	    public String getName() { return name; }
	    public int getGuestId() { return guestId; }
	}
	class Booking {
	    private int bookingId;
	    private Listing listing;
	    private Guest guest;
	    private Host host;
	    private String checkInDate;
	    private String checkOutDate;
	    private double totalAmount;
	    private boolean isConfirmed;
	    public Booking(int bookingId, Listing listing, Guest guest, String checkInDate, String checkOutDate) {
	        this.bookingId = bookingId;
	        this.listing = listing;
	        this.guest = guest;
	        this.host = listing.getHost();
	        this.checkInDate = checkInDate;
	        this.checkOutDate = checkOutDate;
	        this.totalAmount = listing.getPricePerNight();
	        this.isConfirmed = false;
	    }
	    public void confirmBooking() {
	        if (listing.isAvailable(checkInDate)) {
	            listing.bookDate(checkInDate);
	            isConfirmed = true;
	            System.out.println("✅ Booking confirmed for " + guest.getName() +
	                    " at " + listing.getTitle() + " from " + checkInDate);
	        } else {
	            System.out.println("❌ Date not available!");
	        }
	    }
	    public void cancelBooking() {
	        listing.releaseDate(checkInDate);
	        isConfirmed = false;
	        System.out.println("❌ Booking cancelled for " + guest.getName());
	    }

	    public double getTotalAmount() { return totalAmount; }
	    public Listing getListing() { return listing; }
	    public Guest getGuest() { return guest; }
	    public boolean isConfirmed() { return isConfirmed; }
	}
	class Payment {
	    private int paymentId;
	    private Booking booking;
	    private double amount;
	    private String status;
	    private String date;
	    public Payment(int paymentId, Booking booking, double amount, String date) {
	        this.paymentId = paymentId;
	        this.booking = booking;
	        this.amount = amount;
	        this.date = date;
	        this.status = "Pending";
	    }
	    public void processPayment() {
	        status = "Completed";
	        booking.confirmBooking();
	        System.out.println("💳 Payment successful. Amount: ₹" + amount);
	    }
	    public String getStatus() { return status; }
	}
	class Cancellation {
	    private int cancellationId;
	    private Booking booking;
	    private double fee;
	    private double refundAmount;
	    private String date;
	    public Cancellation(int cancellationId, Booking booking, String date) {
	        this.cancellationId = cancellationId;
	        this.booking = booking;
	        this.date = date;
	        this.fee = 50.0;
	        this.refundAmount = booking.getTotalAmount() - fee;
	    }
	    public void processCancellation() {
	        booking.cancelBooking();
	        System.out.println("⚠️ Cancellation processed. Refund: ₹" + refundAmount);
	    }
	}
	class Review {
	    private int reviewId;
	    private Booking booking;
	    private Guest guest;
	    private int rating;
	    private String comment;
	    public Review(int reviewId, Booking booking, Guest guest, int rating, String comment) {
	        this.reviewId = reviewId;
	        this.booking = booking;
	        this.guest = guest;
	        this.rating = rating;
	        this.comment = comment;
	    }
	    public void submitReview() {
	        booking.getListing().addReview(this);
	        System.out.println("⭐ Review submitted: " + rating + " stars - " + comment);
	    }

	    public int getRating() { return rating; }
	}
	public class HomestayApp {
	    static Scanner sc = new Scanner(System.in);
	    static List<Host> hosts = new ArrayList<>();
	    static List<Guest> guests = new ArrayList<>();
	    static List<Listing> listings = new ArrayList<>();
	    static List<Booking> bookings = new ArrayList<>();

	    public static void main(String[] args) {
	        int choice;
	     
	        do {
	            System.out.println("\n===== HOMESTAY BOOKING & REVIEWS =====");
	            System.out.println("1. Add Host");
	            System.out.println("2. Add Listing");
	            System.out.println("3. Add Guest");
	            System.out.println("4. Create Booking");
	            System.out.println("5. Record Payment");
	            System.out.println("6. Cancel Booking");
	            System.out.println("7. Add Review");
	            System.out.println("8. Display Availability");
	            System.out.println("9. Exit");
	            System.out.print("Enter your choice: ");
	            choice = getIntInput();

	            switch (choice) {
	                case 1 -> addHost();
	                case 2 -> addListing();
	                case 3 -> addGuest();
	                case 4 -> createBooking();
	                case 5 -> recordPayment();
	                case 6 -> cancelBooking();
	                case 7 -> addReview();
	                case 8 -> displayAvailability();
	                case 9 -> System.out.println("Exiting... Thank you!");
	                default -> System.out.println("Invalid choice! Try again.");
	            }
	        } while (choice != 9);
	    }
	    static int getIntInput() {
	        while (!sc.hasNextInt()) {
	            System.out.print("Enter a valid number: ");
	            sc.next();
	        }
	        return sc.nextInt();
	    }
	    static void addHost() {
	        System.out.print("Enter Host ID: ");
	        int id = getIntInput();
	        sc.nextLine();
	        System.out.print("Enter Host Name: ");
	        String name = sc.nextLine();
	        System.out.print("Enter Contact: ");
	        String contact = sc.nextLine();
	        hosts.add(new Host(id, name, contact));
	        System.out.println("✅ Host added successfully!");
	    }

	    static void addListing() {
	        if (hosts.isEmpty()) {
	            System.out.println("⚠️ No hosts available. Add a host first.");
	            return;
	        }
	        System.out.print("Enter Listing ID: ");
	        int id = getIntInput();
	        sc.nextLine();
	        System.out.print("Enter Title: ");
	        String title = sc.nextLine();
	        System.out.print("Enter Location: ");
	        String location = sc.nextLine();
	        System.out.print("Enter Price per Night: ");
	        double price = sc.nextDouble();

	        System.out.println("Select Host by index:");
	        for (int i = 0; i < hosts.size(); i++)
	            System.out.println((i + 1) + ". " + hosts.get(i).getName());
	        int hIndex = getIntInput() - 1;
	        if (hIndex < 0 || hIndex >= hosts.size()) {
	            System.out.println("Invalid host!");
	            return;
	        }

	        Listing listing = new Listing(id, title, location, price, hosts.get(hIndex));
	        sc.nextLine();
	        System.out.print("Enter Available Date (YYYY-MM-DD): ");
	        String date = sc.nextLine();
	        listing.addAvailableDate(date);
	        hosts.get(hIndex).addListing(listing);
	        listings.add(listing);
	        System.out.println("✅ Listing added successfully!");
	    }

	    static void addGuest() {
	        System.out.print("Enter Guest ID: ");
	        int id = getIntInput();
	        sc.nextLine();
	        System.out.print("Enter Guest Name: ");
	        String name = sc.nextLine();
	        System.out.print("Enter Email: ");
	        String email = sc.nextLine();
	        guests.add(new Guest(id, name, email));
	        System.out.println("✅ Guest added successfully!");
	    }

	    static void createBooking() {
	        if (guests.isEmpty() || listings.isEmpty()) {
	            System.out.println("⚠️ Add guest and listing first!");
	            return;
	        }
	        System.out.println("Select Guest:");
	        for (int i = 0; i < guests.size(); i++)
	            System.out.println((i + 1) + ". " + guests.get(i).getName());
	        int gIndex = getIntInput() - 1;

	        System.out.println("Select Listing:");
	        for (int i = 0; i < listings.size(); i++)
	            System.out.println((i + 1) + ". " + listings.get(i).getTitle());
	        int lIndex = getIntInput() - 1;

	        sc.nextLine();
	        System.out.print("Enter Check-in Date: ");
	        String checkIn = sc.nextLine();
	        System.out.print("Enter Check-out Date: ");
	        String checkOut = sc.nextLine();

	        Booking booking = new Booking(bookings.size() + 1, listings.get(lIndex), guests.get(gIndex), checkIn, checkOut);
	        bookings.add(booking);
	        guests.get(gIndex).addBooking(booking);
	        System.out.println("🕒 Booking created. Please make payment to confirm.");
	    }

	    static void recordPayment() {
	        if (bookings.isEmpty()) {
	            System.out.println("⚠️ No bookings found!");
	            return;
	        }
	        System.out.println("Select Booking to Pay:");
	        for (int i = 0; i < bookings.size(); i++)
	            System.out.println((i + 1) + ". " + bookings.get(i).getGuest().getName());
	        int bIndex = getIntInput() - 1;
	        sc.nextLine();

	        Booking b = bookings.get(bIndex);
	        Payment p = new Payment(bIndex + 1000, b, b.getTotalAmount(), "2025-10-04");
	        p.processPayment();
	    }

	    static void cancelBooking() {
	        if (bookings.isEmpty()) {
	            System.out.println("⚠️ No bookings found!");
	            return;
	        }
	        System.out.println("Select Booking to Cancel:");
	        for (int i = 0; i < bookings.size(); i++)
	            System.out.println((i + 1) + ". " + bookings.get(i).getGuest().getName());
	        int bIndex = getIntInput() - 1;
	        sc.nextLine();

	        Cancellation c = new Cancellation(bIndex + 2000, bookings.get(bIndex), "2025-10-04");
	        c.processCancellation();
	    }

	    static void addReview() {
	        if (bookings.isEmpty()) {
	            System.out.println("⚠️ No completed bookings!");
	            return;
	        }
	        System.out.println("Select Booking to Review:");
	        for (int i = 0; i < bookings.size(); i++)
	            System.out.println((i + 1) + ". " + bookings.get(i).getGuest().getName());
	        int bIndex = getIntInput() - 1;
	        sc.nextLine();

	        Booking b = bookings.get(bIndex);
	        System.out.print("Enter Rating (1-5): ");
	        int rating = getIntInput();
	        sc.nextLine();
	        System.out.print("Enter Comment: ");
	        String comment = sc.nextLine();

	        Review r = new Review(bIndex + 3000, b, b.getGuest(), rating, comment);
	        r.submitReview();
	    }

	    static void displayAvailability() {
	        for (Listing l : listings) {
	            System.out.println("\n🏡 " + l.getTitle() + " - ₹" + l.getPricePerNight());
	            l.showAvailability();
	            System.out.println("⭐ Average Rating: " + l.getAverageRating());
	        }
	    }
	}
