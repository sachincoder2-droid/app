package defpackage;

/* JADX INFO: renamed from: lZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5801lZ0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ WM0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5801lZ0(WU wu, WM0 wm0, int i) {
        super(0);
        this.P = i;
        this.Q = wu;
        this.R = wm0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                AbstractC5030if3.f(this.Q, null, 0, new ZY0(this.R, null), 3);
                break;
            default:
                AbstractC5030if3.f(this.Q, null, 0, new C6873pZ0(this.R, null), 3);
                break;
        }
        return UG2.a;
    }
}
