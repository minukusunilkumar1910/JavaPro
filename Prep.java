
import java.util.*;

public class Prep {
    // public static void main(String[] args) {

    // int[][] arr1 = new int[][]{{1,2},{2,3},{4,5}};
    // int[][] arr2 = new int[][]{{1,4},{3,2},{4,1}};

    // int[][] result = mergeArrays(arr1,arr2);

    // for(int i=0;i<result.length;i++)
    // {
    // for(int j=0;j<result[i].length;j++)
    // {

    // System.out.print(result[i][j] +" ");
    // }
    // System.out.println("");
    // }
    // }

    // static int[][] mergeArrays(int[][] arr1 , int[][] arr2)
    // {
    // int[][] result = new int[arr1.length][arr1[0].length + arr2[0].length];

    // for( int i = 0;i<arr1.length;i++)
    // {
    // for(int j=0;j<arr1[i].length;j++)
    // {
    // result[i][j] = arr1[i][j];
    // }
    // for(int j=0;j<arr2[i].length;j++)
    // {
    // result[i][j+arr1[i].length] = arr2[i][j];
    // }
    // }
    // return result;
    // }

    // public static void main(String[] args) {
    // int[] nums1 = {1,2,3,0,0,0};
    // int[] nums2 = {2,5,6};
    // int m= 3;int n= 3;

    // merge(nums1,m,nums2,n);

    // }
    // public static void merge(int[] nums1, int m, int[] nums2, int n)
    // {
    // int[] res = new int[m+n];
    // for(int i = 0;i<m;i++)
    // {
    // res[i] = nums1[i];
    // }
    // for(int i = 0;i<n;i++)
    // {
    // res[i+m] = nums2[i];
    // }
    // for(int j =0;j<m+n;j++)
    // {
    // System.out.print(res[j]+" ");
    // }
    // }

    // public static void main(String[] args) {
    // String s = "babad";

    // int ans = longestPalindrome(s);

    // System.out.println(ans);
    // }

    // public static int longestPalindrome(String s) {
    // return longs(s, 0, s.length() - 1, 0);
    // }

    // public static int longs(String s, int i, int j, int maxlen) {

    // if (i >= s.length()) {
    // return maxlen;
    // }

    // if (j < i) {
    // return longs(s, i + 1, s.length() - 1, maxlen);
    // }

    // if (isPalindrome(s, i, j)) {

    // int len = j - i + 1;
    // maxlen = Math.max(len, maxlen);

    // // Move to next starting index
    // return longs(s, i + 1, s.length() - 1, maxlen);
    // }

    // // Reduce ending index
    // return longs(s, i, j - 1, maxlen);
    // }

    // public static boolean isPalindrome(String s, int i, int j) {

    // while (i < j) {
    // if (s.charAt(i) != s.charAt(j)) {
    // return false;
    // }

    // i++;
    // j--;
    // }

    // return true;
    // }
    // }

    /// Deloitte

    public static void main(String[] args) {

        // int n = 25;
        // boolean r = validSum(n);
        // boolean s = isPrime(n);
        // System.out.println(r);

        // String inp = "Enjoy cold weather";
        // StringBuilder s = addStr(inp);
        // System.out.println(s);

        // String inp = "2143658790";
        // StringBuilder s = digits(inp);
        // System.out.println(s);

        // String tar = "communication";
        // String ref = "com";
        // StringBuilder r = res(tar, ref);
        // System.out.println(r);

        // int[] arr = {1,2,3,4,5,6};
        // EvenOddSum(arr);

        // String str1 = "12345";
        // String str2 = "10101";
        // StringBuilder r = com(str1,str2);
        // System.out.println(r);

        // int N = 11;
        // int x = 4;
        // int r = box(N, x);
        // System.out.println("Box = " + r);

        // int[] arr = {4,5,0,1,9,0,5,0};
        // int[] r = moveZerostoend(arr);
        // for(int i=0;i<r.length;i++)
        // {
        // System.out.print(r[i]);
        // }

        // int[] r = arrange(arr);
        // for(int i=0;i<r.length;i++)
        // {
        // System.out.print(r[i]+",");
        // }

        // int[] arr = { 2, 0, 2, 1, 1, 0 };
        // SortColors(arr);

        // int[] nums1 = {1,2,3,4,5};
        // int[] nums2 = {1,2,7,9,4};
        // int[] r = merge(nums1, nums2);
        // for(int i=0;i<r.length;i++)
        // {
        // System.out.print(r[i]+",");
        // }

        // System.out.println(isArmstrong(37));

        // System.out.println(isStrong(2));

        // int r = sumOfTheDigitsOfHarshadNumber(2);

        // int r = replaceZerosWithOnes(2003);

        // int r = addDigits(101);
        // boolean r = isDivisibleBy9("69354");

        // int r = GCD(12,18);
        // int r = LCM(3,5);

        // String r = addFractions("3/4","1/7");

        // int[] r = divisors(8);
        // for(int num :r)
        // {
        // System.out.print(num+",");
        // }

        // int r = factorial(5);
        // int r = permutation(7,7);

        // boolean r = prime(n);

        // int n = 19;
        // ArrayList r = primeTillN(n);
        // System.out.println(r);

        // boolean r = isSumOfTwoPrimes(25);
        // System.out.println(r);

        // int arr[] = {10};
        // int r = SecLargest(arr);
        // System.out.println(r);

        // z(arr);
        // for(int num:arr)
        // {
        // System.out.print(num+" ");
        // }

        // int r = removeDuplicates(arr);
        // System.out.print(r+" ");

        // int arr[] = { 10,22,12,3,0,6 };
        // int k = 3;
        // RightRotate(arr, k);
        // LeftRotate(arr, k);
        // for (int i = 0; i < arr.length; i++) {
        // System.out.print(arr[i]+" ");
        // }

        // List r = leader(arr);

        // intersectionArray(new int[] { 1, 2, 2, 3, 3, 3 }, new int[] { 2, 3, 3, 4, 5,
        // 7 });

        // int[] r = findMissingRepeatingNumbers(new int[]{6, 5, 7, 1, 8, 6, 4, 3, 2});
        // for (int i = 0; i < r.length; i++) {
        // System.out.print(r[i]+" ");
        // }

        // List<List<Integer>> r = countFrequencies(new int[]{1,2,2,1,3});
        // System.out.print(r+" ");

        // int[] r = countVowelsConsonantsSpaces("India won the cricket match");
        // System.out.print(Arrays.toString(r)+" ");

        // String s = findNonRepeatingCharacters("google");
        // System.out.println(s);

        // char r = maxOccurringChar("takeuforward");
        // System.out.println(r);

        // String s = removeCommonCharacters("xyzpw","inmo");

        // String r = capitalizeFirstLast("take u forward is awesome");
        // System.out.println(r);

        // String r = shiftCharacters("abcdxyz");

        // int r = sumOfNumbers("123xyz");

        // boolean r = anagramStrings("anagram" , "nagaram");
        // System.out.println(r);

        // int r = firstMatchingIndex("abcacbd");
        // System.out.println(r);

        // char[] arr = new char[]{'t','h','e',' ','s','k','y',' ','i','s','
        // ','b','l','u','e'};
        // reverseWords(arr);

        // boolean r = rotateString("abcde", "cdeab");
        int r =  findSubstring("abcd","opop");
        System.out.println(r);

    }
      public static int findSubstring(String text, String pattern) {
        
     
        int n = text.length();
        int m = pattern.length();

        for(int i = 0;i<=n-m;i++)
        {
            int j = 0;
            while(j<m && text.charAt(i+j) == pattern.charAt(j))
            {
                j++;
            }
            if(j==m)
            {
                return i;
            }
        }



        return -1;
        
        // if(pattern.isEmpty())
        // {
        //     return 0;
        // }

        // int ind  = text.indexOf(pattern);
        // return ind;
    }

    public static boolean rotateString(String s, String goal) {
        char[] c1 = s.toCharArray();
        char[] c2 = goal.toCharArray();

        int n = c1.length;

        if (s.length() != goal.length()) {
            return false;
        }
        

        for (int i = 0; i < n; i++) {
            char temp = c1[0];
            for (int j = 0; j < n - 1; j++) {
                c1[j] = c1[j + 1];
            }
            c1[n - 1] = temp;
            if (Arrays.equals(c1, c2)) {
                return true;
            }
        }

        return false;
    }

    public static void reverseWords(char[] s) {
    
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < s.length; i++) {
            ans.append(s[i]);
        }

        String[] words = ans.toString().split(" ");

        StringBuilder r = new StringBuilder();

        for (int j = words.length - 1; j >= 0; j--) {
            r.append(words[j]);
            if (j > 0) {
                r.append(' ');
            }
        }
        System.out.println(r);
    }

    public static int firstMatchingIndex(String s) {
        int n = s.length();
        // int ans = -1;
        int i = 0;

        while (i < n) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
            i++;
        }

        return -1;
    }

    public static boolean anagramStrings(String s, String t) {

        // Character[] c1 = new Character[s.length()];
        // Character[] c2 = new Character[t.length()];

        // for(int i = 0 ;i<s.length();i++)
        // {
        // c1[i] = s.charAt(i);
        // }
        // for(int i = 0 ;i<s.length();i++)
        // {
        // c2[i] = t.charAt(i);
        // }

        if (s.length() != t.length())
            return false;
        char[] c1 = s.toCharArray();
        char[] c2 = t.toCharArray();

        Arrays.sort(c1);
        Arrays.sort(c2);

        // if(Arrays.equals(c1, c2))
        // {
        // return true;
        // }

        return Arrays.equals(c1, c2);
    }

    public static int sumOfNumbers(String s) {

        int sum = 0;
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (Character.isDigit(ch)) {
                ans.append(ch);
            } else {
                if (ans.length() > 0) {
                    sum += Integer.parseInt(ans.toString());
                    ans.setLength(0);
                }
            }
        }

        // Add the last number if present
        if (ans.length() > 0) {
            sum += Integer.parseInt(ans.toString());
        }

        return sum;
    }

    public static String shiftCharacters(String s) {

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            char nxt = ' ';
            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'z') {
                    nxt = 'a';
                } else {
                    nxt = (char) (ch + 1);

                }
            } else if (ch >= 'A' && ch <= 'Z') {
                if (ch == 'Z') {
                    nxt = 'A';
                } else {
                    nxt = (char) (ch + 1);

                }
            } else {
                nxt = ch;
            }

            // System.out.println(nxt);
            ans.append(nxt);
        }

        return ans.toString();
    }

    public static String capitalizeFirstLast(String s) {

        String[] word = s.split(" ");
        StringBuilder ans = new StringBuilder();
        for (int i = 0; i < word.length; i++) {
            for (int j = 0; j < word[i].length(); j++) {

                if (j == 0 || j == word[i].length() - 1) {
                    ans.append(Character.toUpperCase(word[i].charAt(j)));
                } else {

                    ans.append(word[i].charAt(j));
                }
                // System.out.print(word[i].charAt(j)+" ");

            }
            if (i < word.length - 1) {
                ans.append(" ");
            }
        }
        return ans.toString();
    }

    public static String removeCommonCharacters(String str1, String str2) {

        int n = str1.length();
        int m = str2.length();
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++) {
            char ch = str1.charAt(i);

            if (str2.indexOf(ch) == -1) {
                ans.append(ch);
            }

        }
        return ans.toString();
    }

    public static char maxOccurringChar(String s) {
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }
        // System.out.println(map);
        int max = 1;
        char c = Character.MAX_VALUE;
        for (char key : map.keySet()) {
            // System.out.println(map.get(key));
            if (map.get(key) > max) {
                max = map.get(key);
                c = key;
            } else if (map.get(key) == max && key < c) {
                c = key;
            }
        }
        // System.out.println(map.get(max));
        return c;
    }

    public static String findNonRepeatingCharacters(String s) {
        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();
        StringBuilder str = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // System.out.println(map);

        for (char key : map.keySet()) {
            if (map.get(key) == 1) {

                // System.out.println(key);
                str.append(key);
            }
        }

        return str.toString();

    }

    public static int[] countVowelsConsonantsSpaces(String str) {
        int[] ans = new int[3];
        int spaces = 0;
        int vowels = 0;
        int cons = 0;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            char c = Character.toLowerCase(ch);

            // System.out.println(c);
            if (Character.isSpaceChar(c)) {
                spaces++;
            }
            if (c >= 'a' && c <= 'z') {
                if (c == 'a' || c == 'e' || c == 'i' || c == 'u' || c == 'o') {
                    vowels++;
                } else {
                    cons++;
                }
            }

        }
        ans[0] = vowels;
        ans[1] = cons;
        ans[2] = spaces;
        return ans;

    }

    public static List<List<Integer>> countFrequencies(int[] nums) {

        List<List<Integer>> ans = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        for (int key : map.keySet()) {
            List<Integer> list = new ArrayList<>();
            list.add(key);
            list.add(map.get(key));

            ans.add(list);
        }
        return ans;

    }

    public static int[] findMissingRepeatingNumbers(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length;
        int i = 1;
        int tot = nums[0];
        int rep = 0;

        while (i < nums.length) {
            tot += nums[i];
            if (nums[i - 1] == nums[i]) {
                rep = nums[i];

            }
            i++;
        }

        int sum = n * (n + 1) / 2;// 28
        int psum = tot - rep;
        int miss = sum - psum;

        return new int[] { rep, miss };
    }

    public static void intersectionArray(int[] nums1, int[] nums2) {
        int n = nums1.length;
        int m = nums2.length;

        // int[] visited = new int[m];

        List<Integer> ans = new ArrayList<>();

        // for (int i = 0; i < n; i++) {

        // for (int j = 0; j < m; j++) {

        // if (nums1[i] == nums2[j] && visited[j] == 0) {

        // ans.add(nums2[j]);
        // visited[j] = 1;
        // break;
        // }
        // }
        // }

        int i = 0;
        int j = 0;

        while (i < n && j < m) {
            if (nums1[i] < nums2[j]) {
                i++;
            } else if (nums1[i] > nums2[j]) {
                j++;
            } else {
                ans.add(nums2[j]);
                i++;
                j++;
            }
        }
        System.out.println(ans);

    }

    public static List<Integer> leader(int[] arr) {
        List<Integer> list = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            boolean lead = true;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > arr[i]) {
                    lead = false;
                    break;
                }
            }

            if (lead == true) {
                list.add(arr[i]);
            }
        }

        return list;
    }

    public static void LeftRotate(int arr[], int k) {
        int n = arr.length;
        k = k % n;

        int temp[] = new int[k];

        for (int i = 0; i < k; i++) {
            temp[i] = arr[i];
        }

        for (int i = k; i < n; i++) {
            arr[i - k] = arr[i];
        }

        int j = 0;
        for (int i = n - k; i < n; i++) {
            arr[i] = temp[j];
            j++;
        }
    }

    public static void RightRotate(int arr[], int k) {
        int n = arr.length;
        k = k % n;
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[(i + k) % n] = arr[i];
        }

        for (int i = 0; i < n; i++) {
            arr[i] = nums[i];
        }
    }

    public static int removeDuplicates(int[] arr) {
        // HashMap<Integer,Integer> hashMap = new HashMap<>();

        // for(int i = 0;i<arr.length;i++)
        // {
        // if(!hashMap.containsValue(arr[i]))
        // {
        // hashMap.put(i, arr[i]);
        // }
        // }

        // return hashMap.size();

        int i = 0;

        for (int j = 1; j < arr.length; j++) {
            if (arr[i] != arr[j]) {
                i++;
                arr[i] = arr[j];
            }
        }

        return i + 1;

    }

    public static int missingNumber(int[] nums) {
        int n = nums.length;
        int tot = n * (n + 1) / 2;
        int sum = 0;

        for (int i = 0; i < n; i++) {
            sum += nums[i];
        }

        int ans = tot - sum;
        return ans;
    }

    public static int SecLargest(int[] arr) {
        int max = Integer.MIN_VALUE;
        int sec = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max) {
                sec = max;
                max = arr[i];
            }
            if (arr[i] < max && arr[i] > sec) {
                sec = arr[i];
            }
        }

        System.out.println(max);
        if (sec == Integer.MIN_VALUE)
            return -1;
        return sec;
    }

    public static ArrayList<Integer> primeTillN(int n) {
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            if (prime(i)) {
                list.add(i);
            }
            // System.out.println(i+"-"+prime(i));
        }
        return list;

    }

    public static boolean isSumOfTwoPrimes(int n) {

        for (int i = 2; i <= n; i++) {
            if (prime(i) && prime(n - i)) {
                if (i + (n - i) == n) {
                    System.out.println(i + "+" + (n - i));
                    return true;
                }
            }
        }
        return false;

    }

    public static void z(int arr[]) {
        int z = 0;
        int ind = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                z++;
            }
            if (arr[i] != 0) {
                arr[ind] = arr[i];
                ind++;
            }
        }

        for (int i = 0; i < z; i++) {
            arr[ind] = 0;
            ind++;
        }
    }

    public static boolean prime(int n) {
        if (n < 2)
            return false;
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    public static int permutation(int n, int r) {
        int num = factorial(n);
        int den = factorial(n - r);

        // int n1 = num;
        // int n2 = den;

        // while(n2 != 0)
        // {
        // int t = n2;
        // n2 = n1%n2;
        // n1 = t;
        // }
        int gcd = GCD(num, den);
        num = num / gcd;
        den = den / gcd;

        return num / den;
    }

    public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }

    public static int[] divisors(int n) {
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                list.add(i);
            }

        }

        int[] arr = new int[list.size()];
        int ind = 0;
        for (int i = 0; i < list.size(); i++) {
            arr[ind] = list.get(i);
            ind++;
        }
        return arr;
    }

    public static String addFractions(String frac1, String frac2) {
        String[] f1 = frac1.split("/");
        String[] f2 = frac2.split("/");

        int a = Integer.parseInt(f1[0]); // 3
        int b = Integer.parseInt(f1[1]); // 4

        int c = Integer.parseInt(f2[0]); // 1
        int d = Integer.parseInt(f2[1]); // 7

        int num = a * d + b * c;
        int den = b * d;

        // find GCD
        int gcd = GCD(num, den);

        num = num / gcd;
        den = den / gcd;

        return num + "/" + den;
    }

    public static int LCM(int n1, int n2) {
        int a = n1;
        int b = n2;

        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;

        }

        return (n1 * n2) / a;
    }

    public static int GCD(int n1, int n2) {
        int gcd = 1;

        for (int i = 1; i <= Math.min(n1, n2); i++) {
            if (n1 % i == 0 && n2 % i == 0) {
                gcd = i;
            }

        }

        return gcd;
    }

    public int numOfSubarrays(int[] arr) {
        int n = arr.length;
        int i = 0;
        int c = 0;

        while (i < n) {
            int sum = 0;
            int j = i;

            while (j < n) {
                sum += arr[j];

                if (sum % 2 != 0) {
                    c++;
                }
                j++;
            }
            i++;
        }

        return c;
    }

    public static boolean isDivisibleBy9(String s) {
        int sum = 0;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            sum += ch - '0';
        }

        if (sum % 9 == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static int addDigits(int n) {
        while (n >= 10) {

            int sum = 0;

            while (n > 0) {
                int last = n % 10;
                sum += last;
                n = n / 10;

            }
            n = sum;
        }
        return n;
    }

    public static int replaceZerosWithOnes(int N) {
        int sum = 0;
        while (N > 0) {
            int last = N % 10;
            if (last == 0) {
                last = 1;
                sum = sum * 10 + last;
            } else {
                sum = sum * 10 + last;
            }
            N = N / 10;
        }
        int ans = rev(sum);
        return ans;
    }

    public static int rev(int n) {
        int rev = 0;
        while (n > 0) {
            int last = n % 10;
            rev = rev * 10 + last;
            n /= 10;
        }

        return rev;
    }

    public static int sumOfTheDigitsOfHarshadNumber(int x) {

        int sum = 0;
        int n = x;
        while (x > 0) {
            int last = x % 10;
            sum += last;
            x = x / 10;
        }

        if (n % sum == 0) {
            return sum;
        } else {
            return -1;
        }
    }

    public static boolean isStrong(int n) {
        int ori = n;
        int sum = 0;

        while (n > 0) {
            int last = n % 10;
            int fact = 1;
            for (int i = 1; i <= last; i++) {
                fact = fact * i;
            }

            sum += fact;
            n = n / 10;
        }

        if (ori == sum) {
            return true;
        } else {
            return false;
        }
    }

    public static int[] merge(int[] nums1, int[] nums2) {

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < nums1.length; i++) {
            set.add(nums1[i]);

        }

        for (int i = 0; i < nums2.length; i++) {
            set.add(nums2[i]);
        }

        int[] ans = new int[set.size()];
        int i = 0;
        for (int num : set) {
            ans[i] = num;
            i++;
        }
        return ans;

    }

    public static boolean isArmstrong(int n) {
        int ori = n;
        int sum = 0;
        while (n > 0) {
            int last = n % 10;
            double cube = Math.pow(last, 3);
            sum += cube;
            n = n / 10;
        }

        if (ori == sum) {
            return true;
        } else {
            return false;
        }
    }

    public static void SortColors(int[] arr) {
        int low = 0;
        int mid = 0;
        int high = arr.length - 1;

        while (mid <= high) {
            if (arr[mid] == 0) {
                int t = arr[mid];
                arr[mid] = arr[low];
                arr[low] = t;
                low++;
                mid++;
            } else if (arr[mid] == 1) {
                mid++;
            } else if (arr[mid] == 2) {
                int t = arr[mid];
                arr[mid] = arr[high];
                arr[high] = t;
                high--;
                mid++;
            }

        }

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + ",");
        }

    }

    public static int[] arrange(int[] arr) {
        int[] pos = new int[arr.length / 2];
        int[] neg = new int[arr.length / 2];
        int[] ans = new int[arr.length];
        int pind = 0;
        int nind = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= 0) {
                pos[pind] = arr[i];
                pind++;
            }
            if (arr[i] < 0) {
                neg[nind] = arr[i];
                nind++;
            }
        }
        int i = 0;
        int j = 0;
        int ind = 0;
        while (i < pos.length || j < neg.length) {
            ans[ind] = pos[i];
            ind++;
            ans[ind] = neg[i];
            ind++;

            i++;
            j++;

        }
        return ans;
    }

    public static int[] moveZerostoend(int[] arr) {

        int[] ar = new int[arr.length];
        int count = 0;
        int ind = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {

                count++;
            }

            if (arr[i] != 0) {
                ar[ind] = arr[i];
                ind++;
            }
        }

        while (count > 0) {
            ar[ind] = 0;
            ind++;
            count--;
        }

        return ar;
    }

    public static int box(int N, int x) {
        int Box = 0;
        int y = N - x;
        while (x != 0 && y != 0 && x != y) {

            if (x > y) {
                Box += y;
                x = x - y;

            } else {
                Box += x;
                y = y - x;

            }
        }

        return Box;
    }

    public static StringBuilder com(String s1, String s2) {

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < s2.length(); i++) {
            if (s2.charAt(i) == '1') {
                ans.append(s1.charAt(i));
            }
        }

        return ans;
    }

    public static void EvenOddSum(int[] arr) {
        int evensum = 0;
        int oddsum = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                evensum += arr[i];
            } else {
                oddsum += arr[i];
            }
        }

        System.out.println("EvenSum = " + evensum);
        System.out.println("OddSum = " + oddsum);
    }

    public static StringBuilder res(String tar, String ref) {
        StringBuilder str = new StringBuilder();

        for (int i = 0; i < tar.length(); i++) {
            char ch = tar.charAt(i);
            if (ref.indexOf(ch) == -1) {
                str.append(ch);
            }
        }
        return str;
    }

    public static StringBuilder digits(String inp) {
        StringBuilder str = new StringBuilder();

        for (int i = 0; i < inp.length(); i++) {
            if (i % 2 == 0) {
                str.append(inp.charAt(i));
            }

        }
        for (int i = 0; i < inp.length(); i++) {
            if (i % 2 != 0) {
                str.append(inp.charAt(i));
            }

        }
        return str;
    }

    public static StringBuilder addStr(String s) {
        StringBuilder S = new StringBuilder();
        S.append("Do not " + s);
        return S;
    }

    public static boolean validSum(int n) {

        int i = 2;

        while (i < n) {
            if (isPrime(i) && isPrime(n - i)) {
                System.out.println(i + "+" + (n - i));
                return true;
            }
            i++;
        }
        return false;
    }

    public static boolean isPrime(int n) {

        if (n < 2) {
            return false;

        } else {

            for (int i = 2; i * i <= n; i++) {
                if (n % i == 0) {
                    return false;
                }
            }
        }

        return true;
    }

}
