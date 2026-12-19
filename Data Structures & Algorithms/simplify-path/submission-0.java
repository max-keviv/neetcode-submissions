class Solution {
    public String simplifyPath(String path) {
        String dir[] = path.split("/");
        String simplePath = "";
        Stack<String> stack = new Stack<>();
        for(int i=0;i<dir.length;i++)
        {
            if(dir[i].equals(".."))
            {
                if(!stack.isEmpty()){
                    stack.pop();
                }
            }
            else if (!(dir[i].equals("")||dir[i].equals("."))) {
                stack.push(dir[i]);
            }
        }
        while(!stack.isEmpty()){
            simplePath ="/" + stack.peek() + simplePath;
            stack.pop();
        }
        return simplePath.equals("") ? "/" : simplePath;
    }
}