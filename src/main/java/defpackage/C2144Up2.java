package defpackage;

/* JADX INFO: renamed from: Up2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2144Up2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ C5766lQ1 P;
    public final /* synthetic */ float Q;
    public final /* synthetic */ InterfaceC8230ud R;
    public final /* synthetic */ C9570zd S;
    public final /* synthetic */ InterfaceC0139Bi0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2144Up2(C5766lQ1 c5766lQ1, float f, InterfaceC8230ud interfaceC8230ud, C9570zd c9570zd, InterfaceC0139Bi0 interfaceC0139Bi0) {
        super(1);
        this.P = c5766lQ1;
        this.Q = f;
        this.R = interfaceC8230ud;
        this.S = c9570zd;
        this.T = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        AbstractC3013b73.f((C9034xd) this.P.O, jLongValue, this.Q, this.R, this.S, this.T);
        return UG2.a;
    }
}
