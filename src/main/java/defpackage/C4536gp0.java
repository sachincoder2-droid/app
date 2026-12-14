package defpackage;

/* JADX INFO: renamed from: gp0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4536gp0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C2505Yc Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4536gp0(C2505Yc c2505Yc, int i) {
        super(1);
        this.P = i;
        this.Q = c2505Yc;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C1930So0 c1930So0;
        switch (this.P) {
            case 0:
                QU1 qu1 = (QU1) obj;
                float fH = AbstractC9316yf3.h(((Number) this.Q.d()).floatValue(), 0.0f, 1.0f);
                if (fH < 0.6f) {
                    float fC = AbstractC9028xb3.c(0.2f, 0.9f, 0.3f, 1.2f, fH / 0.6f);
                    c1930So0 = new C1930So0(((-1.48f) * fC) + 2.4f, AbstractC9316yf3.h(fC, 0.0f, 1.0f));
                } else {
                    c1930So0 = new C1930So0((0.07999998f * AbstractC9028xb3.c(0.2f, 0.9f, 0.3f, 1.2f, (fH - 0.6f) / 0.39999998f)) + 0.92f, 1.0f);
                }
                float f = c1930So0.a;
                qu1.i(f);
                qu1.l(f);
                qu1.b(c1930So0.b);
                qu1.h(-8.0f);
                qu1.s(BE2.b);
                break;
            case 1:
                QU1 qu2 = (QU1) obj;
                float fFloatValue = ((Number) this.Q.d()).floatValue();
                float fD = AbstractC1383Nh1.d(qu2, fFloatValue);
                float fE = AbstractC1383Nh1.e(qu2, fFloatValue);
                qu2.l(fE == 0.0f ? 1.0f : fD / fE);
                qu2.s(AbstractC1383Nh1.c);
                break;
            default:
                QU1 qu3 = (QU1) obj;
                qu3.t(qu3.a() * 7 * ((Number) this.Q.d()).floatValue());
                break;
        }
        return UG2.a;
    }
}
