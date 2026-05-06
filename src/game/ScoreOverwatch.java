package game;

public class ScoreOverwatch {

	private int playerCount = 0;
	private double[] playerStatsArr;
	private String[] playerNames; 
	
	public ScoreOverwatch() {
		playerCount = 0;
		playerStatsArr = new double[0];
	}
	public ScoreOverwatch(String[] name,double arr[], int count) {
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
	
	// points
	public double getKD(int player) {
		 double kills  = playerStatsArr[10 * (player + 1)];
		    double deaths = playerStatsArr[10 * (player + 1) + 1];
			if (deaths == 0) {
				return kills * 1;
			}
	
		return kills/deaths;
	}
	public double getAssistPoints(int player) {
		double assist = playerStatsArr[10 * (player + 1) + 2] / 4.0;
		return assist/4.0;
	}
	public double getKillandDeathPoints(int player) {
	    double kills = playerStatsArr[10 * (player + 1)];
	    double deaths = playerStatsArr[10 * (player + 1) + 1];
	    	return kills - deaths;
	}
	
	public double statsMHD(int player) {
	    double dmg = playerStatsArr[10 * (player + 1) + 3];
	    double mitigation = playerStatsArr[10 * (player + 1) + 5];
	    double healing = playerStatsArr[10 * (player + 1) + 4];
	    double total = dmg + mitigation + healing;
	    if (total == 0) total = 1;
	    return total / 1000;
	}
	
	
	public double totalpoints(int player) {
		double total = 0;
		total = getKD(player) + getAssistPoints(player) + getKillandDeathPoints(player) + statsMHD(player);
	return total;
	}
	
	
	public double[] getAllScores() {
	    double[] scores = new double[playerCount];
	    for (int i = 0; i < playerCount; i++) {
	        scores[i] = totalpoints(i);
	    }
	    return scores;
	}
	
	// leaderboard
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
