public class LeetCodeString1 {
    public static void main(String[] args) {
        //String str []   = "abcdefghiabcdefghijabcdefghijkl";
        String str  = "bbbbb";

        String runningstr = "";
        int runninglen = 0;
        String largestString = "";
        int strLength=0;
        int prevLen = 0;
        String charPlaceholder = "";



        for (char ch : str.toCharArray()) {
            charPlaceholder = "";
            charPlaceholder = String.valueOf(ch);
           // System.out.println("charPlaceholder: "+ charPlaceholder );
            if (runningstr.equals("") || runningstr.contains(charPlaceholder)) {
                //System.out.println(" Inside If condition Line -20 charPlaceholder: "+ charPlaceholder );

                runningstr = charPlaceholder;
                runninglen = 1;

                largestString = runningstr;
                strLength = runninglen;
                prevLen = runninglen;

            }
            else if (!runningstr.contains(charPlaceholder)) {
                //System.out.println(" Inside else If condition Line -26 charPlaceholder: "+ charPlaceholder );

                runningstr = runningstr+charPlaceholder;
                runninglen = runninglen+1;

                largestString = runningstr;
                strLength = runninglen;
                prevLen = runninglen;

            }
            else {
                //System.out.println(" Inside else condition Line -32 charPlaceholder: "+ charPlaceholder );

                if (runninglen > prevLen || prevLen == 0){
                   // System.out.println(" Inside else- if condition Line -35 charPlaceholder: "+ charPlaceholder );

                    largestString = runningstr;
                    strLength = runninglen;
                    prevLen = runninglen;
                    //runningstr = charPlaceholder;
                    //runninglen = 1;

                    runningstr = "";
                    runninglen = 0;
                }
                else{
                   // System.out.println(" Inside else- else condition Line -47 charPlaceholder: "+ charPlaceholder );

                    prevLen = runninglen;
                    runningstr = "";
                    runninglen = 0;

                }


            }



//            System.out.println("largestString: "+ largestString + " CH: "+ charPlaceholder);
//            System.out.println("runningstr: "+ runningstr + " CH: "+ charPlaceholder);
//            System.out.println("runninglen: "+ runninglen + " CH: "+ charPlaceholder);
//            System.out.println("strLength: "+ strLength + " CH: "+ charPlaceholder);
//            System.out.println("prevLen: "+ prevLen + " CH: "+ charPlaceholder);


        }

        System.out.println("largestString: "+ largestString  );
        System.out.println("strLength: "+ strLength );
    }


}