package defpackage;

/* JADX INFO: renamed from: jo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5333jo extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ int S;
    public final /* synthetic */ Object T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5333jo(Object obj, boolean z, int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.T = obj;
        this.Q = z;
        this.R = i;
        this.S = i2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        int i = this.P;
        C7639sQ c7639sQ = (C7639sQ) obj;
        ((Number) obj2).intValue();
        switch (i) {
            case 0:
                AbstractC7693sc3.a(this.Q, (InterfaceC0035Ai0) this.T, c7639sQ, this.R | 1, this.S);
                break;
            case 1:
                AbstractC2874ac3.b((InterfaceC0139Bi0) this.T, this.Q, c7639sQ, Gf3.e(this.R | 1), this.S);
                break;
            case 2:
                AbstractC6622oc3.c((String) this.T, this.Q, c7639sQ, Gf3.e(this.R | 1), this.S);
                break;
            case 3:
                AbstractC5312ji3.m((C6956pr2) this.T, this.Q, c7639sQ, Gf3.e(this.R | 1), this.S);
                break;
            default:
                AbstractC1984Tb2.b(this.Q, (JN) ((InterfaceC0555Fi0) this.T), c7639sQ, Gf3.e(this.R | 1), this.S);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5333jo(boolean z, InterfaceC0347Di0 interfaceC0347Di0, int i, int i2, int i3) {
        super(2);
        this.P = i3;
        this.Q = z;
        this.T = interfaceC0347Di0;
        this.R = i;
        this.S = i2;
    }
}
