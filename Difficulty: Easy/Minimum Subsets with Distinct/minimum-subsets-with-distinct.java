class Solution {
  public int minSubsets(int[] arr) {
    int Max = 0;
    Map<Integer, Integer> mp = new HashMap<>();
    for (int i = 0; i < arr.length; i++) {
      mp.put(arr[i], mp.getOrDefault(arr[i], 0) + 1);
    }
    for (int X : mp.keySet()) {
      Max = Math.max(Max, mp.get(X));
    }
    return Max;
  }
}