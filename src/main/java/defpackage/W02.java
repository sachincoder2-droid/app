package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class W02 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ X02 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ W02(X02 x02, int i) {
        super(0);
        this.P = i;
        this.Q = x02;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                return Boolean.valueOf(this.Q.g() > 0);
            default:
                X02 x02 = this.Q;
                return Boolean.valueOf(x02.g() < x02.f());
        }
    }
}
