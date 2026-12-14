package defpackage;

import java.util.List;

/* JADX INFO: renamed from: u5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8086u5 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8086u5(float f, Object obj, Object obj2, int i) {
        super(1);
        this.P = i;
        this.Q = f;
        this.R = obj;
        this.S = obj2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        long jM;
        switch (this.P) {
            case 0:
                QU1 qu1 = (QU1) obj;
                C9184yA0 c9184yA0 = (C9184yA0) ((InterfaceC2232Vl2) this.R);
                qu1.v(qu1.g0.a() * this.Q * (-((Number) c9184yA0.R.getValue()).floatValue()) * 0.07f);
                float fFloatValue = (((Number) c9184yA0.R.getValue()).floatValue() * 0.05f) + 1.0f;
                qu1.i(fFloatValue);
                qu1.l(fFloatValue);
                qu1.h(((Number) ((InterfaceC2232Vl2) this.S).getValue()).floatValue() * 4.0f);
                return UG2.a;
            case 1:
                JI0 ji0 = (JI0) obj;
                ji0.b();
                float f = this.Q;
                C6613ob c6613ob = (C6613ob) this.R;
                C0482Eq c0482Eq = (C0482Eq) this.S;
                C7398rW2 c7398rW2 = ji0.O.P;
                long jC = c7398rW2.C();
                c7398rW2.t().o();
                try {
                    LW1 lw1 = (LW1) c7398rW2.P;
                    lw1.M(f, 0.0f);
                    lw1.I(45.0f, 0L);
                    ji0.E(c6613ob, 0L, 1.0f, C6892pd0.a, c0482Eq, 3);
                    return UG2.a;
                } finally {
                    AbstractC3708dj.p(c7398rW2, jC);
                }
            case 2:
                List list = (List) this.R;
                ((C6009mK0) obj).j(list.size(), null, new C2393Xa(21, list), new JN(new C2358Wr0(list, this.Q, (InterfaceC0139Bi0) this.S), true, -632812321));
                return UG2.a;
            case 3:
                QU1 qu2 = (QU1) obj;
                ((C8590vy1) this.R).h();
                C7856tD0 c7856tD0 = (C7856tD0) this.S;
                qu2.b(c7856tD0.C);
                qu2.v((1.0f - c7856tD0.C) * this.Q);
                return UG2.a;
            case 4:
                C9034xd c9034xd = (C9034xd) obj;
                float f2 = this.Q;
                float fB = 0.0f;
                if (f2 > 0.0f) {
                    fB = AbstractC9316yf3.e(((Number) c9034xd.e.getValue()).floatValue(), f2);
                } else if (f2 < 0.0f) {
                    fB = AbstractC9316yf3.b(((Number) c9034xd.e.getValue()).floatValue(), f2);
                }
                C4964iQ1 c4964iQ1 = (C4964iQ1) this.R;
                float f3 = fB - c4964iQ1.O;
                if (f3 != ((T02) this.S).a(f3) || fB != ((Number) c9034xd.e.getValue()).floatValue()) {
                    c9034xd.a();
                }
                c4964iQ1.O += f3;
                return UG2.a;
            case 5:
                AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
                C2505Yc c2505Yc = ((DB2) this.S).e0;
                AbstractC4112fE1.f(abstractC4112fE1, (AbstractC4380gE1) this.R, (int) (c2505Yc != null ? ((Number) c2505Yc.d()).floatValue() : this.Q), 0);
                return UG2.a;
            default:
                long jLongValue = ((Number) obj).longValue();
                C3326cI2 c3326cI2 = (C3326cI2) this.R;
                if (c3326cI2.b == Long.MIN_VALUE) {
                    c3326cI2.b = jLongValue;
                }
                float f4 = c3326cI2.e;
                C0014Ad c0014Ad = new C0014Ad(f4);
                float f5 = this.Q;
                C0014Ad c0014Ad2 = C3326cI2.f;
                if (f5 == 0.0f) {
                    jM = c3326cI2.a.b(new C0014Ad(f4), c0014Ad2, c3326cI2.c);
                } else {
                    jM = AbstractC7404rY0.m((jLongValue - c3326cI2.b) / f5);
                }
                long j = jM;
                float f6 = ((C0014Ad) c3326cI2.a.t(j, c0014Ad, c0014Ad2, c3326cI2.c)).a;
                c3326cI2.c = (C0014Ad) c3326cI2.a.r(j, c0014Ad, c0014Ad2, c3326cI2.c);
                c3326cI2.b = jLongValue;
                float f7 = c3326cI2.e - f6;
                c3326cI2.e = f6;
                ((InterfaceC0139Bi0) this.S).k(Float.valueOf(f7));
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8086u5(Object obj, float f, InterfaceC0139Bi0 interfaceC0139Bi0, int i) {
        super(1);
        this.P = i;
        this.R = obj;
        this.Q = f;
        this.S = interfaceC0139Bi0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8086u5(Object obj, Object obj2, float f, int i) {
        super(1);
        this.P = i;
        this.R = obj;
        this.S = obj2;
        this.Q = f;
    }
}
