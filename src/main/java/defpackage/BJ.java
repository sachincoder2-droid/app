package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class BJ extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BJ(int i, int i2, int i3) {
        super(0);
        this.P = i3;
        this.Q = i;
        this.R = i2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                return Float.valueOf(AbstractC9316yf3.h(this.Q / this.R, 0.0f, 1.0f));
            case 1:
                return new DJ0(this.Q, this.R);
            default:
                return new C9224yK0(this.Q, this.R);
        }
    }
}
