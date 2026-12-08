class Solution {
    public String decryptMessage(String s) {
        StringBuilder sb = new StringBuilder();
        String[] arr = s.split(" ");
        for(int i = 0;i<arr.length;i++){
            String[] parts = arr[i].split("#");

            String word = parts[0];
            int n = Integer.parseInt(parts[1]);
            for(int j = 0;j<word.length();j++){
                char ch = word.charAt(j);
                char decrypt = (char)('a'+(ch-'a'-n%26+26)%26);

                sb.append(decrypt);
            }
            if(i<arr.length-1){
                sb.append(" ");
            }
        }
        return sb.toString();
    }
}