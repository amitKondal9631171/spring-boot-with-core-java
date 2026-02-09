package techmahindra.patterns.singletone;

public class WithoutSync {


    private WithoutSync() {}

    private static class Holder {
        private static final WithoutSync INSTANCE = new WithoutSync();
    }

    public static WithoutSync getInstance() {
        return Holder.INSTANCE;
    }


}
