class Solution {
    public long maxProduct(int[] arr) {
        Arrays.sort(arr);
        long negMax=arr[0];
        long negSmax=arr[1];
        long posMax=arr[arr.length-1];
        long posSmax=arr[arr.length-2];
        long third=100000L;
        return (Math.max(Math.max((negMax*negSmax*third),(posMax*posSmax*third)),-negMax*posMax*100000L));

    }
}