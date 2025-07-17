package utils;

public class ValidationUtils {

    public static boolean isValidName(String name) {
        return name.matches("[a-zA-Z .,-]+"); // Allows roman numerals and compound names
    }
    public static boolean isValidDate(String date) {
        return date.matches("\\d{2}/\\d{2}/\\d{4}"); // Format: 10/11/1983
    }
    public static boolean isValidPhoneNumber(String phone) {
        return phone.matches("\\d{3}-\\d{3}-\\d{3}");
    }
    public static boolean isValidSSS(String sss) {
        return sss.matches("\\d{2}-\\d{7}-\\d");
    }
    public static boolean isValidPhilHealth(String philhealth) {
        return philhealth.matches("\\d{12}");
    }
    public static boolean isValidTIN(String tin) {
        return tin.matches("\\d{3}-\\d{3}-\\d{3}-\\d{3}");
    }
    public static boolean isValidPagIBIG(String pagibig) {
        return pagibig.matches("\\d{12}");
    }
    public static boolean isValidNumeric(String value) {
        return value.matches("\\d+(\\.\\d+)?");
    }
    public static boolean isNotEmpty(String input){
        return input != null && !input.trim().isEmpty();
    }
}
