class Solution {
    public int kItemsWithMaximumSum(int numOnes, int numZeros, int numNegOnes, int k) {
        if(numOnes>=k)
        {
            return k;
        }
        int result=Math.min(numOnes,k);
        k-=numOnes+numZeros;
        if(k<0) 
        {
            return result;
        }
        result-=Math.min(numNegOnes,k);
        return result; 
    }
}

//c++ solution

class Solution {
public:
    int kItemsWithMaximumSum(int numOnes, int numZeros, int numNegOnes, int k) {
        int answer = 0;
        
        // Pick as many ones as possible up to k
        int onesPicked = min(numOnes, k);
        answer += onesPicked;
        k -= onesPicked;
        
        // Pick zeros next if still need items, they add 0 to sum
        int zerosPicked = min(numZeros, k);
        k -= zerosPicked;
        
        // Pick negative ones last, each reduces sum by 1
        int negOnesPicked = min(numNegOnes, k);
        answer -= negOnesPicked;
        
        return answer;
    }
};