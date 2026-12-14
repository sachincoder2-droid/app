package defpackage;

/* JADX INFO: renamed from: yu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9378yu1 extends AbstractC2371Wu1 {
    public static final C9378yu1 c = new C9378yu1(0, 2, 1);

    @Override // defpackage.AbstractC2371Wu1
    public final void a(C1961Sw c1961Sw, InterfaceC5041ii interfaceC5041ii, C2878ad2 c2878ad2, C8711wQ c8711wQ) {
        ((InterfaceC0139Bi0) c1961Sw.f(0)).k((InterfaceC7907tQ) c1961Sw.f(1));
    }

    @Override // defpackage.AbstractC2371Wu1
    public final String c(int i) {
        if (AbstractC9445z83.a(i, 0)) {
            return "anchor";
        }
        return AbstractC9445z83.a(i, 1) ? "composition" : super.c(i);
    }
}
