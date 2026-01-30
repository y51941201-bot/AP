import javax.naming.Name;

// Name:Jin
public class World {

        private Player player;
        private Player enemy;
        private int turnCount;

        public World() {
            turnCount = 0;
        }

        public void setPlayer(Player p) {
            player = p;
        }

        public void setEnemy(Player e) {
            enemy = e;
        }

        public boolean isGameOver() {
            return !player.isAlive() || !enemy.isAlive();
        }

        public Player getWinner() {
            if (!isGameOver()) {
                return null;
            }
            if (player.isAlive()) {
                return player;
            }
            return enemy;
        }

        public String toString() {
            return "Hero: " + player + "\nEnemy: " + enemy;
        }

}
