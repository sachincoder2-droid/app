package defpackage;

/* JADX INFO: renamed from: no0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6406no0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ InterfaceC0139Bi0 Q;
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6406no0(int i, String str, InterfaceC0139Bi0 interfaceC0139Bi0) {
        super(0);
        this.P = i;
        this.Q = interfaceC0139Bi0;
        this.R = str;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                this.Q.k(this.R);
                break;
            case 1:
                this.Q.k("play_match/".concat(this.R));
                break;
            case 2:
                this.Q.k(this.R);
                break;
            case 3:
                this.Q.k(this.R);
                break;
            case 4:
                this.Q.k(this.R);
                break;
            default:
                this.Q.k(this.R);
                break;
        }
        return UG2.a;
    }
}
