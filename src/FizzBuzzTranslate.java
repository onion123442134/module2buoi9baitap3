public class FizzBuzzTranslate {
    public static String Translate(int number) {
        String result = "";

        if (number % 3 == 0)
            result += "Fizz";

        if (number % 5 == 0)
            result += "Buzz";

        String numStr = String.valueOf(number);

        if (numStr.contains("3")) {
            if (!result.contains("Fizz"))
                result += "Fizz";
        }

        if (numStr.contains("5")) {
            if (!result.contains("Buzz"))
                result += "Buzz";
        }

        if (result.isEmpty()) {
            result = numberToWords(number);
        }

        return result;
    }

    private static String numberToWords(int number) {
        String[] donVi = {"không", "một", "hai", "ba", "bốn", "năm",
                "sáu", "bảy", "tám", "chín"};

        if (number < 10) {
            return donVi[number];
        } else if (number < 20) {
            if (number == 10) return "mười";
            if (number == 15) return "mười lăm";
            return "mười " + donVi[number % 10];
        } else if (number < 100) {
            int chuc = number / 10;
            int dv = number % 10;
            String tens = donVi[chuc] + " mươi";
            if (dv == 0) return tens;
            if (dv == 1) return tens + " mốt";
            if (dv == 5) return tens + " lăm";
            return tens + " " + donVi[dv];
        }
        return String.valueOf(number);
    }
}
