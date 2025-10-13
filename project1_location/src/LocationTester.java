public class LocationTester {
    public static void main(String[] args) {
        // 🔹 موقعك الحالي (غيّري الإحداثيات حسب موقعك الحقيقي)
        SimpleLocation myLocation = new SimpleLocation(32.8872, 13.1913); // مثال: طرابلس

        // 🔹 موقع كلية تقنية المعلومات (الجامعة)
        SimpleLocation itCollege = new SimpleLocation(46.8206, 23.0194);

        // 🔹 حساب المسافة بين الموقعين
        double distance = myLocation.distance(itCollege);

        // 🔹 عرض النتائج
        System.out.println("موقعي الحالي: " + myLocation);
        System.out.println("موقع كلية تقنية المعلومات: " + itCollege);
        System.out.println("المسافة التقريبية بين الموقعين: " + distance);
    }
}


   