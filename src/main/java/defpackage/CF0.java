package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class CF0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C7328rF0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CF0(C7328rF0 c7328rF0, int i) {
        super(0);
        this.P = i;
        this.Q = c7328rF0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                C7328rF0 c7328rF0 = this.Q;
                c7328rF0.b.setValue(Boolean.valueOf(!c7328rF0.d()));
                break;
            case 1:
                C7328rF0 c7328rF1 = this.Q;
                c7328rF1.e.i(c7328rF1.e.h() + 1);
                break;
            case 2:
                C7328rF0 c7328rF2 = this.Q;
                c7328rF2.b.setValue(Boolean.valueOf(!c7328rF2.d()));
                break;
            default:
                C7328rF0 c7328rF3 = this.Q;
                c7328rF3.e.i(c7328rF3.e.h() + 1);
                break;
        }
        return UG2.a;
    }
}
