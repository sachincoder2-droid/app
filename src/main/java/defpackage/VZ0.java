package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VZ0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C3454cm1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VZ0(C4749hd c4749hd, C3454cm1 c3454cm1) {
        super(1);
        this.P = 0;
        this.Q = c3454cm1;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String str;
        switch (this.P) {
            case 0:
                String str2 = (String) obj;
                int iHashCode = str2.hashCode();
                if (iHashCode == -1367590532) {
                    str = "carrom";
                    if (!str2.equals("carrom")) {
                        str = "chess";
                    }
                } else if (iHashCode == -898031821) {
                    str = "snakes";
                    if (!str2.equals("snakes")) {
                        str = "chess";
                    }
                } else if (iHashCode != 3333076) {
                    str = "chess";
                } else {
                    str = "ludo";
                    if (!str2.equals("ludo")) {
                        str = "chess";
                    }
                }
                try {
                    this.Q.i(C3640dU0.s0, str);
                    break;
                } catch (Throwable unused) {
                }
                return UG2.a;
            case 1:
                try {
                    this.Q.i(C6724p01.Q, (String) obj);
                    break;
                } catch (Throwable unused2) {
                }
                return UG2.a;
            case 2:
                return Boolean.valueOf(!this.Q.m.containsKey(Integer.valueOf(((AbstractC2439Xl1) obj).U)));
            default:
                return Boolean.valueOf(!this.Q.m.containsKey(Integer.valueOf(((AbstractC2439Xl1) obj).U)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VZ0(C3454cm1 c3454cm1, int i) {
        super(1);
        this.P = i;
        this.Q = c3454cm1;
    }
}
