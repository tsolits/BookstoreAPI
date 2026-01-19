package payload;

public class BodyPayload {




    public static String createUserPayload() {
        return "{\n" +
                "  \"userName\": \"qa_user_123\",\n" +
                "  \"password\": \"Password123!\"\n" +
                "}";
    }


    public static String tokenPayload() {
        return "{\n" +
                "  \"userName\": \"qa_user_123\",\n" +
                "  \"password\": \"Password123!\"\n" +
                "}";
    }


    public static String addBookPayload(String isbn) {
        return "{\n" +
                "  \"userId\": \"%s\",\n" +
                "  \"collectionOfIsbns\": [\n" +
                "    {\n" +
                "      \"isbn\": \"%s\"\n" +
                "    }\n" +
                "  ]\n" +
                "}".formatted("%s", isbn);
    }
}
