package string;

public class class1 {
    public static void main(String[]args){
        StringBuilder s1=new StringBuilder("NSAMBSC");
        System.out.println(s1);
        StringBuilder s2=new StringBuilder("NSAM_BCA");
        System.out.println(s2);
        StringBuilder s3=new StringBuilder("NSAMfirstgrade");
        System.out.println(s3);
        s1.append("college");
        System.out.println(s3);
        s3.insert(2,"abcd");
        System.out.println(s3);
        s3.replace(5,8,"xyzpqrs");
        System.out.println(s3);
        s3.delete(0,3);
        System.out.println(s3);
        s1.reverse();
        System.out.println(s1);

        String str1="java";
        String str2=new String("java");
        String x="java";
        String y="java";
        System.out.println(x==y);
        String p=new String("java");
        String q=new String("java");
        System.out.println(p==q);

        String z="rajarammohanroy";
        System.out.println(z.charAt(6));
        System.out.println(z.toLowerCase());
        System.out.println(z.toUpperCase());
        System.out.println(z.indexOf('R'));
        System.out.println(z.lastIndexOf('R'));
        System.out.println(z.substring(2,5));
        String a="nsam";
        String b="nSam";
        System.out.println(a.equalsIgnoreCase(b));

        char arr[]=z.toCharArray();
        System.out.println(Arrays.toString(arr));















    }
}
