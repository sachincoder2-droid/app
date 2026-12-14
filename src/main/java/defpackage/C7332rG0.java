package defpackage;

/* JADX INFO: renamed from: rG0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7332rG0 extends AbstractC8136uG0 {
    public static final C7332rG0 b = new C7332rG0(0);
    public static final C7332rG0 c = new C7332rG0(1);
    public final /* synthetic */ int a;

    public /* synthetic */ C7332rG0(int i) {
        this.a = i;
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return "Corrupt";
            default:
                return "UnknownVersion";
        }
    }
}
