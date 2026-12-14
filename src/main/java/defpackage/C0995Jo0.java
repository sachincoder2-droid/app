package defpackage;

import androidx.compose.foundation.layout.d;

/* JADX INFO: renamed from: Jo0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0995Jo0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0995Jo0(String str, int i, boolean z) {
        super(3);
        this.P = i;
        this.Q = z;
        this.R = str;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        UG2 ug2 = UG2.a;
        boolean z = this.Q;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C0453Ei2 c0453Ei2 = C0787Ho0.a;
                    C6986pz0 c6986pz0 = (C6986pz0) C0787Ho0.c.getValue();
                    long j = z ? C0247Cj0.p : C0247Cj0.k;
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, AbstractC0039Aj0.K), j, c7639sQ, 432, 0);
                    AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 10));
                    Bb3.b(this.R, AbstractC0143Bj0.g, z ? C0247Cj0.p : C0247Cj0.k, null, 0, 0L, c7639sQ, 48, 56);
                }
                break;
            default:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    DA2.b(this.R, null, z ? C0247Cj0.z : C0247Cj0.q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.G, c7639sQ2, 0, 1572864, 65530);
                }
                break;
        }
        return ug2;
    }
}
