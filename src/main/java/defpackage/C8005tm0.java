package defpackage;

/* JADX INFO: renamed from: tm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8005tm0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;
    public final /* synthetic */ InterfaceC0139Bi0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8005tm0(InterfaceC0139Bi0 interfaceC0139Bi0, InterfaceC0139Bi0 interfaceC0139Bi1, int i) {
        super(1);
        this.P = i;
        this.Q = interfaceC0139Bi0;
        this.R = interfaceC0139Bi1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        int i;
        switch (this.P) {
            case 0:
                C0549Fg2 c0549Fg2 = (C0549Fg2) obj;
                synchronized (AbstractC0757Hg2.b) {
                    i = AbstractC0757Hg2.d;
                    AbstractC0757Hg2.d = i + 1;
                }
                return new C5855lk1(i, c0549Fg2, this.Q, this.R);
            case 1:
                this.Q.k(obj);
                this.R.k(obj);
                return UG2.a;
            default:
                this.Q.k(obj);
                this.R.k(obj);
                return UG2.a;
        }
    }
}
