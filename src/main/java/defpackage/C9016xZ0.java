package defpackage;

/* JADX INFO: renamed from: xZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9016xZ0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ C5398k30 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9016xZ0(WU wu, C5398k30 c5398k30, int i) {
        super(0);
        this.P = i;
        this.Q = wu;
        this.R = c5398k30;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                AbstractC5030if3.f(this.Q, null, 0, new C8748wZ0(this.R, null), 3);
                C1381Nh.O.c("drawer");
                return UG2.a;
            case 1:
                AbstractC5030if3.f(this.Q, null, 0, new AZ0(this.R, null), 3);
                return UG2.a;
            default:
                C5398k30 c5398k30 = this.R;
                if (((Boolean) ((InterfaceC0139Bi0) c5398k30.a.d).k(EnumC5666l30.O)).booleanValue()) {
                    AbstractC5030if3.f(this.Q, null, 0, new C6131mm1(c5398k30, null), 3);
                }
                return Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9016xZ0(C5398k30 c5398k30, C3639dU c3639dU) {
        super(0);
        this.P = 2;
        this.R = c5398k30;
        this.Q = c3639dU;
    }
}
