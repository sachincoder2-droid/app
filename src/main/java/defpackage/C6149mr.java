package defpackage;

/* JADX INFO: renamed from: mr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6149mr extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ AbstractC8032tt Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ float S;
    public final /* synthetic */ float T;
    public final /* synthetic */ long U;
    public final /* synthetic */ long V;
    public final /* synthetic */ C8279un2 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6149mr(boolean z, AbstractC8032tt abstractC8032tt, long j, float f, float f2, long j2, long j3, C8279un2 c8279un2) {
        super(1);
        this.P = z;
        this.Q = abstractC8032tt;
        this.R = j;
        this.S = f;
        this.T = f2;
        this.U = j2;
        this.V = j3;
        this.W = c8279un2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws Throwable {
        long j;
        JI0 ji0 = (JI0) obj;
        ji0.b();
        if (this.P) {
            InterfaceC2990b30.o0(ji0, this.Q, 0L, 0L, this.R, 0.0f, null, 246);
        } else {
            long j2 = this.R;
            float fB = LU.b(j2);
            float f = this.S;
            if (fB < f) {
                float f2 = this.T;
                C4898iA c4898iA = ji0.O;
                float fD = C2088Ub2.d(c4898iA.d());
                float f3 = this.T;
                float f4 = fD - f3;
                float fB2 = C2088Ub2.b(c4898iA.d()) - f3;
                AbstractC8032tt abstractC8032tt = this.Q;
                long j3 = this.R;
                C7398rW2 c7398rW2 = c4898iA.P;
                long jC = c7398rW2.C();
                c7398rW2.t().o();
                try {
                    ((LW1) c7398rW2.P).w(f2, f2, f4, fB2, 0);
                    try {
                        InterfaceC2990b30.o0(ji0, abstractC8032tt, 0L, 0L, j3, 0.0f, null, 246);
                        AbstractC3708dj.p(c7398rW2, jC);
                    } catch (Throwable th) {
                        th = th;
                        j = jC;
                        AbstractC3708dj.p(c7398rW2, j);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = jC;
                }
            } else {
                InterfaceC2990b30.o0(ji0, this.Q, this.U, this.V, C4401gJ2.g(f, j2), 0.0f, this.W, 208);
            }
        }
        return UG2.a;
    }
}
