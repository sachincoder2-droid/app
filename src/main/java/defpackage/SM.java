package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class SM extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ TM Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SM(TM tm, int i) {
        super(1);
        this.P = i;
        this.Q = tm;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                long j = ((C1935Sp1) obj).a;
                InterfaceC0035Ai0 interfaceC0035Ai0 = this.Q.x0;
                if (interfaceC0035Ai0 != null) {
                    interfaceC0035Ai0.a();
                }
                break;
            case 1:
                long j2 = ((C1935Sp1) obj).a;
                InterfaceC0035Ai0 interfaceC0035Ai1 = this.Q.w0;
                if (interfaceC0035Ai1 != null) {
                    interfaceC0035Ai1.a();
                }
                break;
            default:
                long j3 = ((C1935Sp1) obj).a;
                TM tm = this.Q;
                if (tm.h0) {
                    tm.i0.a();
                }
                break;
        }
        return UG2.a;
    }
}
