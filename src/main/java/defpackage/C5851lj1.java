package defpackage;

/* JADX INFO: renamed from: lj1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5851lj1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C6119mj1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5851lj1(C6119mj1 c6119mj1, int i) {
        super(1);
        this.P = i;
        this.Q = c6119mj1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                this.Q.j.k((String) obj);
                break;
            default:
                ((Number) obj).longValue();
                this.Q.d(EnumC6387nj1.Q);
                break;
        }
        return UG2.a;
    }
}
