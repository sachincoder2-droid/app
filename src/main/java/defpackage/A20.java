package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class A20 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ H20 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A20(H20 h20, int i) {
        super(0);
        this.P = i;
        this.Q = h20;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                InterfaceC8659wD interfaceC8659wD = this.Q.h0;
                if (interfaceC8659wD != null) {
                    interfaceC8659wD.s(C5125j20.a);
                }
                return UG2.a;
            default:
                return Boolean.valueOf(!this.Q.a1());
        }
    }
}
