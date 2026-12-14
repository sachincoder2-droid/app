package defpackage;

/* JADX INFO: renamed from: Co0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0267Co0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ float Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0267Co0(float f, int i) {
        super(0);
        this.P = i;
        this.Q = f;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                return Float.valueOf(AbstractC9316yf3.h(this.Q, 0.0f, 1.0f));
            default:
                return Float.valueOf(this.Q);
        }
    }
}
