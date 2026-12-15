class Solution {

    public static String ENCODE_FORMAT = "#%s#";
    public String encode(List<String> strs) {


        StringBuilder encodedString = new StringBuilder("");

        for(String str : strs){
            encodedString.append('#').append(str.length()).append( '#').append(str);
        }

        return encodedString.toString();
    }

    public List<String> decode(String str) {

        List<String> decodedStrings = new ArrayList<>();
        int i = 0;

       
        while (i < str.length()){
            int strLength = -1;
        int strStart = -1; 
            //Get the first length
            if(str.charAt(i) == '#' && strLength == -1){
                int j = i+1;

                while(j < str.length()){
                    if(str.charAt(j) == '#'){
                      strLength = Integer.parseInt(str.substring(i + 1, j));
                      strStart = j + 1;
                      break;
                    }
                    j++;
                }

                if(strLength == -1){
                    throw new IllegalStateException(str);
                }

                decodedStrings.add(str.substring(strStart, strStart + strLength));

                i = (strStart + strLength);
            }

        }
        return  decodedStrings;
    }
}
