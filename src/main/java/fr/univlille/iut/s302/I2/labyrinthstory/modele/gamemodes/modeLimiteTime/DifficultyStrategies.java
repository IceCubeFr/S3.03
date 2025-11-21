package fr.univlille.iut.s302.I2.labyrinthstory.modele.gamemodes.modeLimiteTime;

public final class DifficultyStrategies {

    private DifficultyStrategies() {}

    private static class DifficultyImpl implements DifficultyStrategy {
        private final int temps;

        public DifficultyImpl(int temps) {
            this.temps = temps;
        }

        @Override
        public int getTempsLimite() {
            return temps;
        }
    }

    public static DifficultyStrategy FACILE()     { return new DifficultyImpl(60); }
    public static DifficultyStrategy MOYEN()      { return new DifficultyImpl(45); }
    public static DifficultyStrategy DIFFICILE()  { return new DifficultyImpl(30); }
}
