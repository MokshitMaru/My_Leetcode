class Solution {
    public int countNumbersWithUniqueDigits(int n) {
        
        if (n == 0) return 1;
        
        n = Math.min(n, 10);  
        
        int total = 10;       
        int current = 9;      
        int available = 9;    
        
        for (int i = 2; i <= n; i++) {
            current = current * available;  
            total += current;               
            available--;                    
        }
        
        return total;
    }
}