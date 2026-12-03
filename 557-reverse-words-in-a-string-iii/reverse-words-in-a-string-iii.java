class Solution {
    public String reverseWords(String s) {
       String[] arr = s.split(" ");
       List<String> keerthi = new ArrayList<>();
       for(String g: arr)
       {
       String k="";
        for(int i=g.length();i>0;i--)
        {
            k+=g.charAt(i-1);
        }
            keerthi.add(k);
       }
// Removes [, ], and commas
String result = String.join(" ", keerthi);
// String.join converts list into string
return result;
    }}
