package defpackage;

/* JADX INFO: renamed from: iU0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4979iU0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5513kU0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4979iU0(C5513kU0 c5513kU0, int i) {
        super(0);
        this.P = i;
        this.Q = c5513kU0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                InterfaceC7876tI0 interfaceC7876tI0 = (InterfaceC7876tI0) this.Q.o0.getValue();
                return new C1935Sp1(interfaceC7876tI0 != null ? interfaceC7876tI0.T(0L) : 9205357640488583168L);
            case 1:
                return new C1935Sp1(this.Q.q0);
            default:
                this.Q.S0();
                return UG2.a;
        }
    }
}
