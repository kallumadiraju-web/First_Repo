public class OopsArray1 {
    public static void main(String[] args) {
       int nums [] = new int [7];
       nums[0] =3;
       nums[1] =4;
       nums[2] =5;
       nums[3] =6;
       nums[4] =7;
       nums[5] =8;
       nums[6] =9;

       //System.out.println(nums[0]);

       for (int i = 0; i < nums.length; i++){
           System.out.println(nums[i]);
       }

        int nums1 [] = {1,5,7,8,6,4,3};

        for (int i = 0; i < nums1.length; i++){
            System.out.println(nums1[i]);
        }

    }
}