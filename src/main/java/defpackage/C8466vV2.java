package defpackage;

import java.util.WeakHashMap;

/* JADX INFO: renamed from: vV2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8466vV2 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8466vV2(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        C6536oI c6536oI = C6300nQ.a;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                c7639sQ.b0(359872873);
                WeakHashMap weakHashMap = C7930tV2.v;
                C7930tV2 c7930tV2O = UF0.o(c7639sQ);
                boolean zG = c7639sQ.g(c7930tV2O);
                Object objQ = c7639sQ.Q();
                if (zG || objQ == c6536oI) {
                    objQ = new C3029bB0(c7930tV2O.f);
                    c7639sQ.l0(objQ);
                }
                C3029bB0 c3029bB0 = (C3029bB0) objQ;
                c7639sQ.r(false);
                return c3029bB0;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                ((Number) obj3).intValue();
                c7639sQ2.b0(359872873);
                WeakHashMap weakHashMap2 = C7930tV2.v;
                C7930tV2 c7930tV2O2 = UF0.o(c7639sQ2);
                boolean zG2 = c7639sQ2.g(c7930tV2O2);
                Object objQ2 = c7639sQ2.Q();
                if (zG2 || objQ2 == c6536oI) {
                    objQ2 = new C3029bB0(c7930tV2O2.g);
                    c7639sQ2.l0(objQ2);
                }
                C3029bB0 c3029bB1 = (C3029bB0) objQ2;
                c7639sQ2.r(false);
                return c3029bB1;
        }
    }
}
