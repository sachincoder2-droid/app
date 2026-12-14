package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AE1 extends Bb3 {
    public static final AE1 c = new AE1(0);
    public static final AE1 d = new AE1(1);
    public static final AE1 e = new AE1(2);
    public static final AE1 f = new AE1(3);
    public static final AE1 g = new AE1(4);
    public static final AE1 h = new AE1(5);
    public final /* synthetic */ int b;

    public /* synthetic */ AE1(int i) {
        this.b = i;
    }

    @Override // defpackage.Bb3
    public final String i() {
        switch (this.b) {
            case 0:
                return "active";
            case 1:
                return "clock_skew";
            case 2:
                return "plan_none";
            case 3:
                return "not_asked";
            case 4:
                return "plan_not_configured";
            default:
                return "plan_testers_only";
        }
    }
}
