package defpackage;

import androidx.compose.foundation.layout.a;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;

/* JADX INFO: renamed from: jw1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5367jw1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ InterfaceC3170bi1 P;
    public final /* synthetic */ InterfaceC0555Fi0 Q;
    public final /* synthetic */ GY R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ C1041Jz2 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ InterfaceC0139Bi0 V;
    public final /* synthetic */ boolean W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ ZA2 Y;
    public final /* synthetic */ C9476zG0 Z;
    public final /* synthetic */ C8940xG0 a0;
    public final /* synthetic */ boolean b0;
    public final /* synthetic */ int c0;
    public final /* synthetic */ int d0;
    public final /* synthetic */ InterfaceC9234yM2 e0;
    public final /* synthetic */ C1703Qj1 f0;
    public final /* synthetic */ InterfaceC0555Fi0 g0;
    public final /* synthetic */ InterfaceC0555Fi0 h0;
    public final /* synthetic */ InterfaceC0555Fi0 i0;
    public final /* synthetic */ InterfaceC0555Fi0 j0;
    public final /* synthetic */ InterfaceC0555Fi0 k0;
    public final /* synthetic */ InterfaceC0555Fi0 l0;
    public final /* synthetic */ E92 m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5367jw1(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0555Fi0 interfaceC0555Fi0, GY gy, boolean z, C1041Jz2 c1041Jz2, String str, InterfaceC0139Bi0 interfaceC0139Bi0, boolean z2, boolean z3, ZA2 za2, C9476zG0 c9476zG0, C8940xG0 c8940xG0, boolean z4, int i, int i2, InterfaceC9234yM2 interfaceC9234yM2, C1703Qj1 c1703Qj1, InterfaceC0555Fi0 interfaceC0555Fi1, InterfaceC0555Fi0 interfaceC0555Fi2, InterfaceC0555Fi0 interfaceC0555Fi3, InterfaceC0555Fi0 interfaceC0555Fi4, InterfaceC0555Fi0 interfaceC0555Fi5, InterfaceC0555Fi0 interfaceC0555Fi6, E92 e92) {
        super(2);
        this.P = interfaceC3170bi1;
        this.Q = interfaceC0555Fi0;
        this.R = gy;
        this.S = z;
        this.T = c1041Jz2;
        this.U = str;
        this.V = interfaceC0139Bi0;
        this.W = z2;
        this.X = z3;
        this.Y = za2;
        this.Z = c9476zG0;
        this.a0 = c8940xG0;
        this.b0 = z4;
        this.c0 = i;
        this.d0 = i2;
        this.e0 = interfaceC9234yM2;
        this.f0 = c1703Qj1;
        this.g0 = interfaceC0555Fi1;
        this.h0 = interfaceC0555Fi2;
        this.i0 = interfaceC0555Fi3;
        this.j0 = interfaceC0555Fi4;
        this.k0 = interfaceC0555Fi5;
        this.l0 = interfaceC0555Fi6;
        this.m0 = e92;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        C7639sQ c7639sQ = (C7639sQ) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC3170bi1 interfaceC3170bi1Q = C2527Yh1.b;
            if (this.Q != null) {
                interfaceC3170bi1Q = a.q(AbstractC5673l42.b(interfaceC3170bi1Q, true, C2683Zu1.T), 0.0f, this.R.M(AbstractC6439nw1.b), 0.0f, 0.0f, 13);
            }
            InterfaceC3170bi1 interfaceC3170bi1K = this.P.k(interfaceC3170bi1Q);
            String strE = AbstractC6756p63.e(R.string.default_error_message, c7639sQ);
            float f = AbstractC2184Uz2.b;
            if (this.S) {
                interfaceC3170bi1K = AbstractC5673l42.b(interfaceC3170bi1K, false, new C7419rb2(strE, 16));
            }
            InterfaceC3170bi1 interfaceC3170bi1A = d.a(interfaceC3170bi1K, C4565gw1.c, C4565gw1.b);
            C1041Jz2 c1041Jz2 = this.T;
            boolean z = this.S;
            C0453Ei2 c0453Ei2 = new C0453Ei2(z ? c1041Jz2.j : c1041Jz2.i);
            InterfaceC0555Fi0 interfaceC0555Fi0 = this.l0;
            E92 e92 = this.m0;
            String str = this.U;
            boolean z2 = this.W;
            boolean z3 = this.b0;
            InterfaceC9234yM2 interfaceC9234yM2 = this.e0;
            C1703Qj1 c1703Qj1 = this.f0;
            AbstractC7213qp.a(str, this.V, interfaceC3170bi1A, z2, this.X, this.Y, this.Z, this.a0, z3, this.c0, this.d0, interfaceC9234yM2, null, c1703Qj1, c0453Ei2, ZF2.m(1474611661, c7639sQ, new C5099iw1(str, z2, z3, interfaceC9234yM2, c1703Qj1, z, this.Q, this.g0, this.h0, this.i0, this.j0, this.k0, interfaceC0555Fi0, c1041Jz2, e92)), c7639sQ, 0, 196608, 4096);
        }
        return UG2.a;
    }
}
