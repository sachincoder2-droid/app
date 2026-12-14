package defpackage;

import com.getmaya.android.R;

/* JADX INFO: loaded from: classes.dex */
public final class WZ0 extends HH0 implements InterfaceC0763Hi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ C3454cm1 T;
    public final /* synthetic */ WU U;
    public final /* synthetic */ String V;
    public final /* synthetic */ C5398k30 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ WZ0(boolean z, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, C3454cm1 c3454cm1, WU wu, String str, C5398k30 c5398k30, int i) {
        super(4);
        this.P = i;
        this.Q = z;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.T = c3454cm1;
        this.U = wu;
        this.V = str;
        this.W = c5398k30;
    }

    @Override // defpackage.InterfaceC0763Hi0
    public final Object q(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj3;
                ((Number) obj4).intValue();
                boolean z = this.Q;
                C5398k30 c5398k30 = this.W;
                String str = this.V;
                WU wu = this.U;
                C3454cm1 c3454cm1 = this.T;
                if (z) {
                    c7639sQ.b0(-1832630972);
                    Dg3.a((String) this.R.getValue(), (String) this.S.getValue(), new TZ0(c3454cm1, wu, str, c5398k30, 13), c7639sQ, 0);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(-1832623025);
                    AbstractC8331v01.f(AbstractC5952m63.i(R.string.toolsui_carrom_title, c7639sQ), new TZ0(wu, str, c3454cm1, c5398k30, 14), c7639sQ, 0);
                    c7639sQ.r(false);
                }
                break;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj3;
                ((Number) obj4).intValue();
                boolean z2 = this.Q;
                C5398k30 c5398k31 = this.W;
                String str2 = this.V;
                WU wu2 = this.U;
                C3454cm1 c3454cm2 = this.T;
                if (z2) {
                    c7639sQ2.b0(-1832523102);
                    AbstractC0762Hi.a((String) this.R.getValue(), (String) this.S.getValue(), new TZ0(c3454cm2, wu2, str2, c5398k31, 27), c7639sQ2, 0);
                    c7639sQ2.r(false);
                } else {
                    c7639sQ2.b0(-1832515219);
                    AbstractC8331v01.f(AbstractC5952m63.i(R.string.toolsui_ludo_title, c7639sQ2), new TZ0(wu2, str2, c3454cm2, c5398k31, 28), c7639sQ2, 0);
                    c7639sQ2.r(false);
                }
                break;
            default:
                C7639sQ c7639sQ3 = (C7639sQ) obj3;
                ((Number) obj4).intValue();
                boolean z3 = this.Q;
                C5398k30 c5398k32 = this.W;
                String str3 = this.V;
                WU wu3 = this.U;
                C3454cm1 c3454cm3 = this.T;
                if (z3) {
                    c7639sQ3.b0(-1832498365);
                    AbstractC5307jh3.b((String) this.R.getValue(), (String) this.S.getValue(), new TZ0(c3454cm3, wu3, str3, c5398k32, 29), c7639sQ3, 0);
                    c7639sQ3.r(false);
                } else {
                    c7639sQ3.b0(-1832490450);
                    AbstractC8331v01.f(AbstractC5952m63.i(R.string.toolsui_chess_title, c7639sQ3), new XZ0(wu3, str3, c3454cm3, c5398k32, 0), c7639sQ3, 0);
                    c7639sQ3.r(false);
                }
                break;
        }
        return UG2.a;
    }
}
