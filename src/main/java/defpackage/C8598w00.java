package defpackage;

/* JADX INFO: renamed from: w00, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C8598w00 extends AbstractC2773aE0 {
    public final /* synthetic */ int S;
    public final Object T;

    public /* synthetic */ C8598w00(Object obj, int i) {
        this.S = i;
        this.T = obj;
    }

    @Override // defpackage.InterfaceC7584sC0
    public final void b(Throwable th) {
        switch (this.S) {
            case 0:
                ((InterfaceC8062u00) this.T).a();
                break;
            case 1:
                ((InterfaceC7584sC0) this.T).b(th);
                break;
            case 2:
                C5181jE0 c5181jE0 = this.R;
                if (c5181jE0 == null) {
                    c5181jE0 = null;
                }
                Object objZ = c5181jE0.Z();
                boolean z = objZ instanceof C5752lN;
                C2181Uz c2181Uz = (C2181Uz) this.T;
                if (!z) {
                    c2181Uz.l(AbstractC5659l13.f(objZ));
                } else {
                    c2181Uz.l(new NU1(((C5752lN) objZ).a));
                }
                break;
            default:
                ((InterfaceC4174fU) this.T).l(UG2.a);
                break;
        }
    }
}
