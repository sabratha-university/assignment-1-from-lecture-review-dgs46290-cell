public class SimpleLocation {
    private double latitude;   // خط العرض
    private double longitude;  // خط الطول

  
    public SimpleLocation(double lat, double lon) {
        this.latitude = lat;
        this.longitude = lon;
    }

    // 🔹 دالة لحساب المسافة بين موقعين (باستخدام قانون فيثاغورس البسيط)
    public double distance(SimpleLocation other) {
        double latDiff = this.latitude - other.latitude;
        double lonDiff = this.longitude - other.longitude;
        return Math.sqrt(latDiff * latDiff + lonDiff * lonDiff);
    }

    // 🔹 دوال Getter
    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

   
    public String toString() {
        return "(" + latitude + ", " + longitude + ")";
    }
}
