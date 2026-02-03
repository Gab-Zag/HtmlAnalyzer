import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Stack;

public class HtmlAnalyzer {
    public static void main(String[] args){
        String html;
        String result;

        if (args.length != 1){
            System.out.println("URL connection error");
            return;
        }

        try {
            html = fetchHtml(args[0]);
        }catch (Exception e){
            System.out.println("Url connection error");
            return;
        }

        try {
            result = analyze(html);
            System.out.println(result);
        }catch (MalformedHtmlException e){
            System.out.println("malformed Html");
        }
    }

    private static String fetchHtml(String urlStr) throws Exception{
        URL url = new URL(urlStr);
        StringBuilder sb = new StringBuilder();
        String line;
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();

        conn.setRequestMethod("GET");

        if(conn.getResponseCode() != 200){
            throw new RuntimeException();
        }

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(conn.getInputStream())
        );

        while ((line = reader.readLine()) != null){
            sb.append(line).append("\n");
        }

        reader.close();
        return sb.toString();
    }

    private static String analyze(String html) throws MalformedHtmlException{
        String[] lines = html.split("\n");

        Stack<String> stack = new Stack<>();
        int depth = 0;
        int maxDepth = -1;
        String bestText = "";

        for (String raw : lines){
            String line = raw.stripLeading();

            if (line.isEmpty()) continue;

            if (isOpeningTag(line)){
                String tag = extractTagName(line);
                stack.push(tag);
                depth++;
            } else if (isClosingTag(line)) {
                String tag = extractTagName(line);

                if (stack.isEmpty() || !stack.peek().equals(tag)){
                    throw new MalformedHtmlException();
                }

                stack.pop();
                depth--;
            }
            else {
                if (depth > maxDepth){
                    maxDepth = depth;
                    bestText = line;
                }
            }
        }

        if (!stack.isEmpty()){
            throw new MalformedHtmlException();
        }

        return bestText;
    }

    private static boolean isOpeningTag(String line){
        return line.startsWith("<") && line.endsWith(">") && !line.startsWith("</");
    }

    private static boolean isClosingTag(String line){
        return line.startsWith("</") && line.endsWith(">");
    }

    private static String extractTagName(String line){
        if (line.startsWith("</")){
            return line.substring(2, line.length() - 1);
        }else {
            return line.substring(1, line.length() - 1);
        }
    }

    private static class MalformedHtmlException extends Exception{}
}