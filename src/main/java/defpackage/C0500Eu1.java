package defpackage;

/* JADX INFO: renamed from: Eu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0500Eu1 extends AbstractC2371Wu1 {
    public static final C0500Eu1 c = new C0500Eu1(0, 2, 1);

    @Override // defpackage.AbstractC2371Wu1
    public final void a(C1961Sw c1961Sw, InterfaceC5041ii interfaceC5041ii, C2878ad2 c2878ad2, C8711wQ c8711wQ) {
        C2508Yc2 c2508Yc2 = (C2508Yc2) c1961Sw.f(1);
        C5695l9 c5695l9 = (C5695l9) c1961Sw.f(0);
        c2878ad2.d();
        c5695l9.getClass();
        c2878ad2.v(c2508Yc2, c2508Yc2.d(c5695l9));
        c2878ad2.j();
    }

    @Override // defpackage.AbstractC2371Wu1
    public final String c(int i) {
        if (AbstractC9445z83.a(i, 0)) {
            return "anchor";
        }
        return AbstractC9445z83.a(i, 1) ? "from" : super.c(i);
    }
}
