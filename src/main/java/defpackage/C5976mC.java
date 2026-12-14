package defpackage;

/* JADX INFO: renamed from: mC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5976mC extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WU Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5976mC(C3639dU c3639dU, int i) {
        super(1);
        this.P = i;
        this.Q = c3639dU;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                AbstractC5030if3.f(this.Q, null, 0, new C5708lC((C6879pa2) obj, null), 3);
                break;
            default:
                AbstractC5030if3.f(this.Q, null, 0, new C7117qT0(((Number) obj).intValue(), null), 3);
                break;
        }
        return UG2.a;
    }
}
