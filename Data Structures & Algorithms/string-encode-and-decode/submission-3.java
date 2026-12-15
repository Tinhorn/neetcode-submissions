class Solution {
    public String encode(List<String> strs) {
        StringBuilder encodedString = new StringBuilder();

        for (String str : strs) {
            encodedString.append('#').append(str.length()).append('#').append(str);
        }

        return encodedString.toString();
    }

    public List<String> decode(String str) {
        List<String> decodedStrings = new ArrayList<>();
        int i = 0;

        while (i < str.length()) {
            int lengthDecodeEnd = str.indexOf('#', i + 1);
            if (lengthDecodeEnd == -1) {
                throw new IllegalStateException(str);
            }
            int strLength = Integer.parseInt(str.substring(i + 1, lengthDecodeEnd));
            int strStart = lengthDecodeEnd + 1;

            decodedStrings.add(str.substring(strStart, strStart + strLength));
            i = strStart + strLength;
        }
        return decodedStrings;
    }
}
