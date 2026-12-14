package defpackage;

/* JADX INFO: renamed from: lA1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5702lA1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5970mA1 Q;
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5702lA1(C5970mA1 c5970mA1, String str, int i) {
        super(0);
        this.P = i;
        this.Q = c5970mA1;
        this.R = str;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                return U73.b(this.Q.a, "GET", "/files/" + this.R, null, null, null, 28);
            case 1:
                return U73.b(this.Q.a, "POST", NK.h(new StringBuilder("/files/"), this.R, "/received"), null, null, null, 28);
            default:
                return U73.b(this.Q.a, "GET", "/files/" + this.R, null, null, null, 28);
        }
    }
}
