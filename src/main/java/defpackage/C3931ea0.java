package defpackage;

/* JADX INFO: renamed from: ea0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3931ea0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C4512gj0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3931ea0(C4512gj0 c4512gj0, int i) {
        super(0);
        this.P = i;
        this.Q = c4512gj0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                C4512gj0 c4512gj0 = this.Q;
                int i = c4512gj0.b;
                return Float.valueOf(i > 0 ? c4512gj0.a / i : 0.0f);
            default:
                C4512gj0 c4512gj1 = this.Q;
                int i2 = c4512gj1.b;
                return Float.valueOf(i2 > 0 ? c4512gj1.a / i2 : 0.0f);
        }
    }
}
