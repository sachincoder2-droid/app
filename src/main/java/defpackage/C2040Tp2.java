package defpackage;

/* JADX INFO: renamed from: Tp2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2040Tp2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ C5766lQ1 P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ InterfaceC8230ud R;
    public final /* synthetic */ AbstractC0430Ed S;
    public final /* synthetic */ C9570zd T;
    public final /* synthetic */ float U;
    public final /* synthetic */ InterfaceC0139Bi0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2040Tp2(C5766lQ1 c5766lQ1, Object obj, InterfaceC8230ud interfaceC8230ud, AbstractC0430Ed abstractC0430Ed, C9570zd c9570zd, float f, InterfaceC0139Bi0 interfaceC0139Bi0) {
        super(1);
        this.P = c5766lQ1;
        this.Q = obj;
        this.R = interfaceC8230ud;
        this.S = abstractC0430Ed;
        this.T = c9570zd;
        this.U = f;
        this.V = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        InterfaceC8230ud interfaceC8230ud = this.R;
        UF2 uf2D = interfaceC8230ud.d();
        Object objE = interfaceC8230ud.e();
        C1936Sp2 c1936Sp2 = new C1936Sp2(0, this.T);
        C9034xd c9034xd = new C9034xd(this.Q, uf2D, this.S, jLongValue, objE, jLongValue, c1936Sp2);
        AbstractC3013b73.f(c9034xd, jLongValue, this.U, this.R, this.T, this.V);
        this.P.O = c9034xd;
        return UG2.a;
    }
}
