package game;

public class Score {
	private int playerCount = 0;
	private double[] playerStatsArr;
	private String[] playerNames; 
	
	public Score() {
		playerCount = 0;
		playerStatsArr = new double[0];
	}
	public Score(String[] name,double arr[], int count) {
		playerCount = count;
		playerStatsArr = new double[arr.length];
		for (int i = 0; i < arr.length; i++) {
			playerStatsArr[i] = arr[i];
	}
		playerNames = new String[name.length];
		for (int i = 0; i < name.length; i++) {
			playerNames[i] = name[i];
	}
	
	}
	
	// scores 
	public double getKD(int player) {
		double kills = playerStatsArr[10 * (player + 1)];
		double deaths = playerStatsArr[10 * (player + 1)];
			if (deaths == 0) {
				return kills * 5;
			}
	
		return kills/deaths;
	}
	public double getAssistPoints(int player) {
		double assist = playerStatsArr[10 * (player + 1) + 1];
		return assist/2.0;
	}
	public double getKillandDeathPoints(int player) {
	    double kills  = playerStatsArr[10 * (player + 1)];
	    double deaths = playerStatsArr[10 * (player + 1) + 1];
	    return kills - deaths;
	}
	
	public double totalpointsValorant(int player) {
		double total = 0;
		total = getKD(player) + getAssistPoints(player) + getKillandDeathPoints(player);  
	return total;
	}
	
	
	public double[] getAllScores() {
	    double[] scores = new double[playerCount];
	    for (int i = 0; i < playerCount; i++) {
	        scores[i] = totalpointsValorant(i);
	    }
	    return scores;
	}
	
	
	
	// leaderboard stuff 
	public void printLeaderboard() {
	    double[] scores = getAllScores();
	    String[] names = playerNames.clone();

	    // 
	    for (int i = 0; i < scores.length - 1; i++) {
	        for (int j = 0; j < scores.length - i - 1; j++) {
	            if (scores[j] < scores[j + 1]) {
	                // swap scores
	                double tempScore = scores[j];
	                scores[j] = scores[j + 1];
	                scores[j + 1] = tempScore;

	                // swap names
	                String tempName = names[j];
	                names[j] = names[j + 1];
	                names[j + 1] = tempName;
	            }
	        }
	    }

	    // print leaderboard
	    System.out.println("\n===== LEADERBOARD =====");
	    for (int i = 0; i < scores.length; i++) {
	        System.out.printf("%d. %s - %.2f%n", i + 1, names[i], scores[i]);
	    }
	}
	
}
