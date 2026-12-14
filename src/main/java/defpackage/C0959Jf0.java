package defpackage;

/* JADX INFO: renamed from: Jf0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0959Jf0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C0751Hf0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0959Jf0(C0751Hf0 c0751Hf0, int i) {
        super(0);
        this.P = i;
        this.Q = c0751Hf0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.Q.Q0();
                break;
            default:
                C0751Hf0 c0751Hf0 = this.Q;
                if (c0751Hf0.O.a0) {
                    AbstractC9445z83.c(c0751Hf0);
                }
                break;
        }
        return UG2.a;
    }
}
