class Solution {
    public int findMaximumCookieStudents(int[] Student, int[] Cookie) {
        //your code goes here
        int n = Student.length;
        int m = Cookie.length;

        Arrays.sort(Student);
        Arrays.sort(Cookie);
        int l = 0, r= 0;
        while(l < n && r < m){
            if(Cookie[r] >= Student[l]){
                l++;
            }
            r++;
        }
        return l;
    }
}