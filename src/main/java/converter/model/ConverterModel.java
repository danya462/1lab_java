package converter.model;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class ConverterModel {

    public static final String SECONDS = "\u0421\u0435\u043a\u0443\u043d\u0434\u044b";
    public static final String MINUTES = "\u041c\u0438\u043d\u0443\u0442\u044b";
    public static final String HOURS = "\u0427\u0430\u0441\u044b";
    public static final String DAYS = "\u0414\u043d\u0438";
    public static final String WEEKS = "\u041d\u0435\u0434\u0435\u043b\u0438";
    private static final Locale RU_LOCALE = Locale.forLanguageTag("ru-RU");

    public static final double MAX_INPUT_VALUE = 1_000_000.0;

    private final Map<String, Double> coefficients = new LinkedHashMap<String, Double>();
    private final DecimalFormat numberFormat;
    private final DateTimeFormatter dateTimeFormatter =
            DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
    private final DateTimeFormatter timeFormatter =
            DateTimeFormatter.ofPattern("HH:mm:ss");

    public ConverterModel() {
        coefficients.put(SECONDS, 1.0);
        coefficients.put(MINUTES, 60.0);
        coefficients.put(HOURS, 3600.0);
        coefficients.put(DAYS, 86400.0);
        coefficients.put(WEEKS, 604800.0);

        DecimalFormatSymbols symbols = new DecimalFormatSymbols(RU_LOCALE);
        symbols.setDecimalSeparator(',');

        numberFormat = new DecimalFormat("0.########", symbols);
        numberFormat.setGroupingUsed(false);
    }

    public double convert(double value, String from, String to) {
        if (!coefficients.containsKey(from)) {
            throw new IllegalArgumentException(
                    "\u041d\u0435\u0438\u0437\u0432\u0435\u0441\u0442\u043d\u0430\u044f " +
                    "\u0438\u0441\u0445\u043e\u0434\u043d\u0430\u044f \u0435\u0434\u0438\u043d\u0438\u0446\u0430: " + from
            );
        }

        if (!coefficients.containsKey(to)) {
            throw new IllegalArgumentException(
                    "\u041d\u0435\u0438\u0437\u0432\u0435\u0441\u0442\u043d\u0430\u044f " +
                    "\u0446\u0435\u043b\u0435\u0432\u0430\u044f \u0435\u0434\u0438\u043d\u0438\u0446\u0430: " + to
            );
        }

        double valueInSeconds = value * coefficients.get(from);
        return valueInSeconds / coefficients.get(to);
    }

    public List<String> getUnits() {
        return new ArrayList<String>(coefficients.keySet());
    }

    public String buildDetailedResult(double value, String from, String to) {
        double convertedValue = convert(value, from, to);
        double seconds = value * coefficients.get(from);

        long deltaMillis = Math.round(seconds * 1000.0);
        LocalDateTime targetDateTime = LocalDateTime.now().plus(Duration.ofMillis(deltaMillis));
        long unixTimestamp = targetDateTime.atZone(ZoneId.systemDefault()).toEpochSecond();

        StringBuilder builder = new StringBuilder();
        builder.append("\u0420\u0435\u0437\u0443\u043b\u044c\u0442\u0430\u0442: ")
                .append(formatNumber(value))
                .append(" ")
                .append(from.toLowerCase(RU_LOCALE))
                .append(" = ")
                .append(formatNumber(convertedValue))
                .append(" ")
                .append(to.toLowerCase(RU_LOCALE))
                .append("\n");
        builder.append("Unix Timestamp: ").append(unixTimestamp).append("\n");
        builder.append("\u0427\u0435\u043b\u043e\u0432\u0435\u0447\u0435\u0441\u043a\u0438\u0439 \u0444\u043e\u0440\u043c\u0430\u0442: ")
                .append(buildHumanReadableDuration(seconds))
                .append("\n");
        builder.append("\u0414\u0430\u0442\u0430 \u0438 \u0432\u0440\u0435\u043c\u044f: ")
                .append(targetDateTime.format(dateTimeFormatter))
                .append("\n");
        builder.append("\u0424\u043e\u0440\u043c\u0430\u0442 \u0432\u0440\u0435\u043c\u0435\u043d\u0438: ")
                .append(targetDateTime.format(timeFormatter));

        return builder.toString();
    }

    public String formatNumber(double value) {
        return numberFormat.format(value);
    }

    private String buildHumanReadableDuration(double totalSeconds) {
        double absoluteSeconds = Math.abs(totalSeconds);
        double displayValue;
        String unitWord;

        if (absoluteSeconds >= coefficients.get(WEEKS)) {
            displayValue = absoluteSeconds / coefficients.get(WEEKS);
            unitWord = chooseRussianForm(
                    displayValue,
                    "\u043d\u0435\u0434\u0435\u043b\u044f",
                    "\u043d\u0435\u0434\u0435\u043b\u0438",
                    "\u043d\u0435\u0434\u0435\u043b\u044c"
            );
        } else if (absoluteSeconds >= coefficients.get(DAYS)) {
            displayValue = absoluteSeconds / coefficients.get(DAYS);
            unitWord = chooseRussianForm(
                    displayValue,
                    "\u0434\u0435\u043d\u044c",
                    "\u0434\u043d\u044f",
                    "\u0434\u043d\u0435\u0439"
            );
        } else if (absoluteSeconds >= coefficients.get(HOURS)) {
            displayValue = absoluteSeconds / coefficients.get(HOURS);
            unitWord = chooseRussianForm(
                    displayValue,
                    "\u0447\u0430\u0441",
                    "\u0447\u0430\u0441\u0430",
                    "\u0447\u0430\u0441\u043e\u0432"
            );
        } else if (absoluteSeconds >= coefficients.get(MINUTES)) {
            displayValue = absoluteSeconds / coefficients.get(MINUTES);
            unitWord = chooseRussianForm(
                    displayValue,
                    "\u043c\u0438\u043d\u0443\u0442\u0430",
                    "\u043c\u0438\u043d\u0443\u0442\u044b",
                    "\u043c\u0438\u043d\u0443\u0442"
            );
        } else {
            displayValue = absoluteSeconds;
            unitWord = chooseRussianForm(
                    displayValue,
                    "\u0441\u0435\u043a\u0443\u043d\u0434\u0430",
                    "\u0441\u0435\u043a\u0443\u043d\u0434\u044b",
                    "\u0441\u0435\u043a\u0443\u043d\u0434"
            );
        }

        String prefix = totalSeconds >= 0 ? "\u0447\u0435\u0440\u0435\u0437 " : "";
        String suffix = totalSeconds < 0 ? " \u043d\u0430\u0437\u0430\u0434" : "";

        return prefix + formatNumber(displayValue) + " " + unitWord + suffix;
    }

    private String chooseRussianForm(double value, String one, String twoToFour, String many) {
        if (Math.abs(value - Math.rint(value)) > 0.0000001) {
            return twoToFour;
        }

        long number = Math.abs(Math.round(value));
        long mod100 = number % 100;
        long mod10 = number % 10;

        if (mod100 >= 11 && mod100 <= 14) {
            return many;
        }

        if (mod10 == 1) {
            return one;
        }

        if (mod10 >= 2 && mod10 <= 4) {
            return twoToFour;
        }

        return many;
    }
}
