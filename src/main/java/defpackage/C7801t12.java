package defpackage;

/* JADX INFO: renamed from: t12, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7801t12 implements T02 {
    public final /* synthetic */ C9141y12 a;
    public final /* synthetic */ C8337v12 b;

    public C7801t12(C9141y12 c9141y12, C8337v12 c8337v12) {
        this.a = c9141y12;
        this.b = c8337v12;
    }

    @Override // defpackage.T02
    public final float a(float f) {
        C9141y12 c9141y12 = this.a;
        long jD = c9141y12.d(c9141y12.g(f));
        C9141y12 c9141y13 = this.b.a;
        c9141y13.g = 2;
        InterfaceC0820Hw1 interfaceC0820Hw1 = c9141y13.b;
        return c9141y12.c(c9141y12.f((interfaceC0820Hw1 == null || !(c9141y13.a.d() || c9141y13.a.a())) ? C9141y12.a(c9141y13, c9141y13.h, jD, 2) : interfaceC0820Hw1.k(jD, c9141y13.g, c9141y13.j)));
    }
}
