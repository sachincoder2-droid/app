package defpackage;

/* JADX INFO: renamed from: i3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4863i3 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4863i3(int i, InterfaceC0139Bi0 interfaceC0139Bi0) {
        super(0);
        this.P = i;
        this.Q = interfaceC0139Bi0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.Q.k(EnumC8344v3.R);
                break;
            case 1:
                this.Q.k("");
                break;
            case 2:
                this.Q.k("face");
                break;
            case 3:
                this.Q.k("recovery");
                break;
            case 4:
                this.Q.k("voice");
                break;
            case 5:
                this.Q.k(Boolean.FALSE);
                break;
            case 6:
                this.Q.k("home");
                break;
            case 7:
                this.Q.k("scanner");
                break;
            case 8:
                this.Q.k("yaadein");
                break;
            case 9:
                this.Q.k("chat");
                break;
            case 10:
                this.Q.k("home");
                break;
            case 11:
                this.Q.k("scanner");
                break;
            case 12:
                this.Q.k("yaadein");
                break;
            case TYPE_UINT32_VALUE:
                this.Q.k("chat");
                break;
            case TYPE_ENUM_VALUE:
                QU1 qu1 = AbstractC0472En1.u0;
                this.Q.k(qu1);
                qu1.j0 = qu1.c0.n(qu1.f0, qu1.h0, qu1.g0);
                break;
            case TYPE_SFIXED32_VALUE:
                this.Q.k(-1);
                break;
            case 16:
                this.Q.k(1);
                break;
            default:
                this.Q.k('0');
                break;
        }
        return UG2.a;
    }
}
