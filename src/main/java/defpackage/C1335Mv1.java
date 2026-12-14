package defpackage;

import android.graphics.Canvas;

/* JADX INFO: renamed from: Mv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1335Mv1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ C9382yv1 P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ EnumC5004ia1 S;
    public final /* synthetic */ long T;
    public final /* synthetic */ long U;
    public final /* synthetic */ EnumC1543Ov1 V;
    public final /* synthetic */ String W;
    public final /* synthetic */ C8846wv1 X;
    public final /* synthetic */ boolean Y;
    public final /* synthetic */ C1647Pv1 Z;
    public final /* synthetic */ C3752du0 a0;
    public final /* synthetic */ C0088Av1 b0;
    public final /* synthetic */ C8054ty1 c0;
    public final /* synthetic */ AbstractC0296Cv1 d0;
    public final /* synthetic */ C9650zv1 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1335Mv1(C9382yv1 c9382yv1, float f, boolean z, EnumC5004ia1 enumC5004ia1, long j, long j2, EnumC1543Ov1 enumC1543Ov1, String str, C8846wv1 c8846wv1, boolean z2, C1647Pv1 c1647Pv1, C3752du0 c3752du0, C0088Av1 c0088Av1, C8054ty1 c8054ty1, AbstractC0296Cv1 abstractC0296Cv1, C9650zv1 c9650zv1) {
        super(1);
        this.P = c9382yv1;
        this.Q = f;
        this.R = z;
        this.S = enumC5004ia1;
        this.T = j;
        this.U = j2;
        this.V = enumC1543Ov1;
        this.W = str;
        this.X = c8846wv1;
        this.Y = z2;
        this.Z = c1647Pv1;
        this.a0 = c3752du0;
        this.b0 = c0088Av1;
        this.c0 = c8054ty1;
        this.d0 = abstractC0296Cv1;
        this.e0 = c9650zv1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        float fMin = Math.min(C2088Ub2.d(interfaceC2990b30.d()), C2088Ub2.b(interfaceC2990b30.d()));
        if (fMin > 0.0f) {
            this.P.a = C2088Ub2.d(interfaceC2990b30.d()) / 2.0f;
            this.P.b = C2088Ub2.b(interfaceC2990b30.d()) / 2.0f;
            C9382yv1 c9382yv1 = this.P;
            c9382yv1.c = fMin / 2.0f;
            c9382yv1.d = this.c0.h();
            this.P.e = AbstractC9316yf3.h(this.Q, 0.0f, 1.0f);
            C9382yv1 c9382yv2 = this.P;
            float f = c9382yv2.f;
            float f2 = c9382yv2.e;
            c9382yv2.f = (AbstractC9316yf3.h(f2 > f ? 0.45f : 0.12f, 0.0f, 1.0f) * (f2 - f)) + f;
            C9382yv1 c9382yv3 = this.P;
            c9382yv3.g = this.R;
            c9382yv3.h = this.S;
            c9382yv3.k = Qh3.n(this.T);
            this.P.l = Qh3.n(this.U);
            C9382yv1 c9382yv4 = this.P;
            c9382yv4.m = this.V;
            c9382yv4.n = this.W;
            c9382yv4.o = this.X;
            c9382yv4.p = this.Y;
            c9382yv4.q = this.Z.a;
            this.P.r = this.Z.b;
            C9382yv1 c9382yv5 = this.P;
            c9382yv5.s = this.a0;
            C0088Av1 c0088Av1 = this.b0;
            c9382yv5.i = c0088Av1.a(this.S, c9382yv5.e);
            c9382yv5.j = Math.round(c0088Av1.b * 8.0f) / 8.0f;
            AbstractC0296Cv1 abstractC0296Cv1 = this.d0;
            C9382yv1 c9382yv6 = this.P;
            C9650zv1 c9650zv1 = this.e0;
            InterfaceC3024bA interfaceC3024bAT = interfaceC2990b30.H().t();
            Canvas canvas = R9.a;
            abstractC0296Cv1.b(((Q9) interfaceC3024bAT).a, c9382yv6, c9650zv1);
        }
        return UG2.a;
    }
}
