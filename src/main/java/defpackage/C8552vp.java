package defpackage;

/* JADX INFO: renamed from: vp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8552vp extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ LA2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8552vp(LA2 la2, int i) {
        super(0);
        this.P = i;
        this.Q = la2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        FA2 fa2;
        switch (this.P) {
            case 0:
                LA2 la2 = this.Q;
                return Boolean.valueOf(la2 != null ? ((Boolean) new C8552vp(la2, 2).a()).booleanValue() : false);
            case 1:
                LA2 la3 = this.Q;
                return Boolean.valueOf(la3 != null ? ((Boolean) new C8552vp(la3, 2).a()).booleanValue() : false);
            default:
                LA2 la4 = this.Q;
                C0950Jd c0950Jd = la4.c;
                GA2 ga2 = (GA2) la4.b.getValue();
                return Boolean.valueOf(AbstractC2894ag3.b(c0950Jd, (ga2 == null || (fa2 = ga2.a) == null) ? null : fa2.a));
        }
    }
}
