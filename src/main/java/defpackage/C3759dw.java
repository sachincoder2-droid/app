package defpackage;

/* JADX INFO: renamed from: dw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3759dw extends Hf3 {
    public static final C3759dw e = new C3759dw(0);
    public static final C3759dw f = new C3759dw(1);
    public static final C3759dw g = new C3759dw(2);
    public static final C3759dw h = new C3759dw(3);
    public static final C3759dw i = new C3759dw(4);
    public final /* synthetic */ int d;

    public /* synthetic */ C3759dw(int i2) {
        this.d = i2;
    }

    public final String toString() {
        switch (this.d) {
            case 0:
                return "GsmCall";
            case 1:
                return "RingAnswer";
            case 2:
                return "RingDecline";
            case 3:
                return "RingRecheck";
            default:
                return "Tick";
        }
    }
}
