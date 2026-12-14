package defpackage;

/* JADX INFO: renamed from: kr, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5613kr extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ long R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5613kr(Object obj, long j, long j2, Object obj2, int i) {
        super(1);
        this.P = i;
        this.S = obj;
        this.Q = j;
        this.R = j2;
        this.T = obj2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                JI0 ji0 = (JI0) obj;
                ji0.b();
                InterfaceC2990b30.u0(ji0, (AbstractC8032tt) this.S, this.Q, this.R, 0.0f, (AbstractC3525d30) this.T, 104);
                break;
            default:
                AbstractC4112fE1 abstractC4112fE1 = (AbstractC4112fE1) obj;
                long j = this.Q;
                long j2 = this.R;
                abstractC4112fE1.getClass();
                long jA = Kf3.a(((int) (j >> 32)) + ((int) (j2 >> 32)), ((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L)));
                AbstractC4380gE1 abstractC4380gE1 = (AbstractC4380gE1) this.S;
                AbstractC4112fE1.a(abstractC4112fE1, abstractC4380gE1);
                abstractC4380gE1.p0(WB0.c(jA, abstractC4380gE1.S), 0.0f, (InterfaceC0139Bi0) this.T);
                break;
        }
        return UG2.a;
    }
}
