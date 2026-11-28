class Solution {
    public String[] assignUmbrella(int[] rain) {
        int count1 =0;
        int count2= 0;
        String[] answer = new String[rain.length];
          if(rain[rain.length-1]==1){
                answer[answer.length-1]= "Bob";
            }else{
                answer[answer.length-1]= "None";
            }
        for(int i=0; i<rain.length-1;i++){
            if(rain[i] == 1 && rain[i+1]== 1 && count1<=count2){
               answer[i] = "Alice" ;
                 count1++ ;
            }else if((rain[i] == 1)){
               answer[i] = "Bob" ;
                count2++ ;
            }else{
                answer[i]= "None" ;
            }
        }
        return answer ;
    }
}