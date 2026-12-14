package defpackage;

import java.util.List;

/* JADX INFO: renamed from: af2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2888af2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ C8054ty1 R;
    public final /* synthetic */ long S;
    public final /* synthetic */ C8322uy1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2888af2(boolean z, long j, C8054ty1 c8054ty1, long j2, C8322uy1 c8322uy1) {
        super(1);
        this.P = z;
        this.Q = j;
        this.R = c8054ty1;
        this.S = j2;
        this.T = c8322uy1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws Throwable {
        long j;
        C7398rW2 c7398rW2;
        InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
        float fC = C2088Ub2.c(interfaceC2990b30.d());
        float f = fC * 0.08f;
        if (this.P) {
            float f2 = 0.24f * fC;
            InterfaceC2990b30.d0(interfaceC2990b30, C8427vM.b(0.35f, this.Q), 0L, 0L, AbstractC6923pj1.a(f2, f2), null, 246);
        }
        float fH = this.R.h();
        long j2 = this.S;
        C8322uy1 c8322uy1 = this.T;
        long jB0 = interfaceC2990b30.b0();
        C7398rW2 c7398rW2H = interfaceC2990b30.H();
        long jC = c7398rW2H.C();
        c7398rW2H.t().o();
        try {
            ((LW1) c7398rW2H.P).I(fH, jB0);
            float f3 = fC - (2 * f);
            float f4 = 0.18f * fC;
            try {
                InterfaceC2990b30.d0(interfaceC2990b30, Qh3.b(1140850688), R73.a(3.0f + f, 5.0f + f), AbstractC4986iW.a(f3, f3), AbstractC6923pj1.a(f4, f4), null, 240);
                InterfaceC2990b30.d0(interfaceC2990b30, C8427vM.d, R73.a(f, f), AbstractC4986iW.a(f3, f3), AbstractC6923pj1.a(f4, f4), null, 240);
                InterfaceC2990b30.d0(interfaceC2990b30, Qh3.d(4290624957L), R73.a(f, f), AbstractC4986iW.a(f3, f3), AbstractC6923pj1.a(f4, f4), new C8279un2(2.0f, 0.0f, 0, 0, null, 30), 224);
                float f5 = fC * 0.075f;
                for (C5911ly1 c5911ly1 : (List) AbstractC3156bf2.b.get(AbstractC9316yf3.i(c8322uy1.h(), 1, 6) - 1)) {
                    interfaceC2990b30.G(j2, f5, (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a((f3 * ((Number) c5911ly1.O).floatValue()) + f, (((Number) c5911ly1.P).floatValue() * f3) + f), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                }
                AbstractC3708dj.p(c7398rW2H, jC);
                return UG2.a;
            } catch (Throwable th) {
                th = th;
                j = jC;
                c7398rW2 = c7398rW2H;
                AbstractC3708dj.p(c7398rW2, j);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            j = jC;
            c7398rW2 = c7398rW2H;
        }
    }
}
