class Solution {
    public String resultingString(String s) {
        Stack<Character> arr = new Stack<>();
        for(char c:s.toCharArray()){
            if(arr.empty()){
                arr.push(c);
                continue;
            }
            int diff = Math.abs(arr.peek() - c);

            if (diff == 1 || diff == 25) {
                arr.pop();
                continue;
            }

            arr.push(c);
        }
        StringBuilder result = new StringBuilder();

        while (!arr.empty()) {
            result.append(arr.pop());
        }

        return result.reverse().toString();
    }
}
