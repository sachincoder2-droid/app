package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class N91 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ J91 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ N91(J91 j91, int i) {
        super(1);
        this.P = i;
        this.Q = j91;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                return Boolean.valueOf(((J91) obj).a == this.Q.a);
            default:
                return Boolean.valueOf(((J91) obj).a == this.Q.a);
        }
    }
}
