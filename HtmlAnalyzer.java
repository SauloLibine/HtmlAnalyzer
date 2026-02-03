public class HtmlAnalyzer {

    public static void main(String[] args) {

        if (args.length != 1) {
            System.out.println("URL connection error");
            return;
        }

        String url = args[0];
        String html;
        
        try {
            html = fetchHtml(url);
        } catch (Exception e) {
            System.out.println("URL connection error");
            return;
        }

        try {
            String result = analyze(html);
            System.out.println(result);
        } catch (MalformedHtmlException e) {
            System.out.println("malformed HTML");
        }
    
    }


    private static class MalformedHtmlException extends Exception {
        private static final long serialVersionUID = 1L;
    }

    public static String analyze(String html) throws MalformedHtmlException {

    //uso de deque invés de pilha tradicional
    java.util.Deque<String> stack = new java.util.ArrayDeque<>();

    int maxDepth = -1;
    String deepestText = null;

    String[] lines = html.split("\n");

    for (String rawline : lines) {
        String line = rawline.trim();

        if (line.isEmpty()) {
            continue;
        }

        if (isOpeningTag(line)) {

            String tagName = extractTagName(line);
            stack.push(tagName);

        } else if (isClosingTag(line)) {

            String tagName = extractTagName(line);

            if (stack.isEmpty()) {
                throw new MalformedHtmlException();
            }

            String openTagName = stack.peek();
            if (!openTagName.equals(tagName)) {
                throw new MalformedHtmlException();
            }

            stack.pop();

        } else {

            int depth = stack.size();

            if (depth > maxDepth) {
                maxDepth = depth;
                deepestText = line;
            }
        }
    }

    if (!stack.isEmpty()) {
        throw new MalformedHtmlException();
    }

    return deepestText == null ? "" : deepestText;
}

    private static boolean isOpeningTag(String line) {
        return line.startsWith("<") && !line.startsWith("</") && line.endsWith(">");
    }

    private static boolean isClosingTag(String line) {
        return line.startsWith("</") && line.endsWith(">");
    }

    private static String extractTagName(String line) {
        return line.replaceAll("[</>]", "").trim();
    }

    private static String fetchHtml(String urlString) throws Exception {
        java.net.URL url = new java.net.URL(urlString);
        java.net.HttpURLConnection connection = 
            (java.net.HttpURLConnection) url.openConnection();

        connection.setRequestMethod("GET");
        connection.setConnectTimeout(5000);
        connection.setReadTimeout(5000);

        StringBuilder content = new StringBuilder();

        try (java.io.BufferedReader reader = 
            new java.io.BufferedReader(
                new java.io.InputStreamReader(
                    connection.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        }

        return content.toString();
    }
}
