package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class A42 {
    public static final C2659Zo1 b;
    public static final C2659Zo1 c;
    public static final C2659Zo1 d;
    public static final C2659Zo1 e;
    public static final int a = AbstractC5957m73.d(100, 0, 0, 12, "kotlinx.coroutines.semaphore.maxSpinCycles");
    public static final int f = AbstractC5957m73.d(16, 0, 0, 12, "kotlinx.coroutines.semaphore.segmentSize");

    static {
        int i = 7;
        b = new C2659Zo1("PERMIT", i);
        c = new C2659Zo1("TAKEN", i);
        d = new C2659Zo1("BROKEN", i);
        e = new C2659Zo1("CANCELLED", i);
    }

    public static C9424z42 a(int i) {
        return new C9424z42(i, 0);
    }
}
