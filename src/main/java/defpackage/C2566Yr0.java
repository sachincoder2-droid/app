package defpackage;

/* JADX INFO: renamed from: Yr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2566Yr0 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ long Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ boolean S;
    public final /* synthetic */ int T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2566Yr0(long j, InterfaceC0035Ai0 interfaceC0035Ai0, boolean z, int i) {
        super(2);
        this.Q = j;
        this.R = interfaceC0035Ai0;
        this.S = z;
        this.T = i;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        switch (this.P) {
            case 0:
                ((Number) obj2).intValue();
                int iE = Gf3.e(this.T | 1);
                boolean z = this.S;
                C7121qU0 c7121qU0 = (C7121qU0) this.R;
                AbstractC2670Zr0.h(z, this.Q, c7121qU0, (C7639sQ) obj, iE);
                break;
            default:
                ((Number) obj2).intValue();
                int iE2 = Gf3.e(this.T | 1);
                InterfaceC0035Ai0 interfaceC0035Ai0 = this.R;
                boolean z2 = this.S;
                AbstractC1383Nh1.c(this.Q, interfaceC0035Ai0, z2, (C7639sQ) obj, iE2);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2566Yr0(boolean z, long j, C7121qU0 c7121qU0, int i) {
        super(2);
        this.S = z;
        this.Q = j;
        this.R = c7121qU0;
        this.T = i;
    }
}
