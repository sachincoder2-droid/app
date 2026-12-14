package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class U02 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ V02 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ U02(V02 v02, int i) {
        super(0);
        this.P = i;
        this.Q = v02;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                return Float.valueOf(this.Q.b0.g());
            default:
                return Float.valueOf(this.Q.b0.f());
        }
    }
}
