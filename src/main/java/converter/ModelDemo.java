package converter;

import converter.model.ConverterModel;

public class ModelDemo {

    public static void main(String[] args) {
        ConverterModel model = new ConverterModel();

        double result1 = model.convert(2, ConverterModel.DAYS, ConverterModel.HOURS);
        System.out.println("2 days = " + result1 + " hours");

        double result2 = model.convert(90, ConverterModel.MINUTES, ConverterModel.HOURS);
        System.out.println("90 minutes = " + result2 + " hours");

        double result3 = model.convert(1.5, ConverterModel.WEEKS, ConverterModel.DAYS);
        System.out.println("1.5 weeks = " + result3 + " days");

        if (Math.abs(result1 - 48.0) < 0.0001) {
            System.out.println("[OK] Test 1 passed.");
        } else {
            System.out.println("[FAIL] Test 1 failed.");
        }

        if (Math.abs(result2 - 1.5) < 0.0001) {
            System.out.println("[OK] Test 2 passed.");
        } else {
            System.out.println("[FAIL] Test 2 failed.");
        }

        if (Math.abs(result3 - 10.5) < 0.0001) {
            System.out.println("[OK] Test 3 passed.");
        } else {
            System.out.println("[FAIL] Test 3 failed.");
        }

        System.out.println();
        System.out.println("Extended output example for variant 15:");
        System.out.println(model.buildDetailedResult(2, ConverterModel.DAYS, ConverterModel.HOURS));
    }
}
