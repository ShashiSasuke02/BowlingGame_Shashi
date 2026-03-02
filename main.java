public class main {

    public static void main(String[] args) {
      
        /*Initialize totalScore = 0
Initialize rollIndex = 0

FOR frame FROM 1 TO 10:
    IF rolls[rollIndex] is 10 (STRIKE):
        totalScore += 10 + rolls[rollIndex + 1] + rolls[rollIndex + 2]
        rollIndex += 1  // Strike takes only 1 roll slot
        
    ELSE IF rolls[rollIndex] + rolls[rollIndex + 1] is 10 (SPARE):
        totalScore += 10 + rolls[rollIndex + 2]
        rollIndex += 2  // Spare takes 2 roll slots
        
    ELSE (NORMAL FRAME):
        totalScore += rolls[rollIndex] + rolls[rollIndex + 1]
        rollIndex += 2  // Normal frame takes 2 roll slots

RETURN totalScore */



        int totalScore = 0;

        int rollIndex = 0;

        int rolls[] = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10}; 
        try{
        for (int frame = 1; frame <= 10; frame++){
            if(rolls[frame] == 10){

            totalScore += 10 + rolls[rollIndex + 1] + rolls[rollIndex + 2];
            rollIndex += 1;
            System.out.println("Strike! Total Score: " + totalScore);

        }else if (rolls[frame] + rolls[frame + 1] == 10){
            totalScore += 10 + rolls[rollIndex + 2];
            rollIndex += 2;
            System.out.println("Spare! Total Score: " + totalScore);

        }else{
            totalScore += rolls[rollIndex] + rolls[rollIndex + 1];
            rollIndex += 2;
            System.out.println("Normal Frame! Total Score: " + totalScore);
        }
}


        }catch(Exception e){
            System.out.println(e);
        }   
        System.out.println("Total Score: " + totalScore);

        
    }



}
