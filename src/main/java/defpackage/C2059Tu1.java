package defpackage;

/* JADX INFO: renamed from: Tu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2059Tu1 extends AbstractC2371Wu1 {
    public static final C2059Tu1 c = new C2059Tu1(0, 2, 1);

    @Override // defpackage.AbstractC2371Wu1
    public final void a(C1961Sw c1961Sw, InterfaceC5041ii interfaceC5041ii, C2878ad2 c2878ad2, C8711wQ c8711wQ) {
        ((InterfaceC0555Fi0) c1961Sw.f(1)).j(interfaceC5041ii.f(), c1961Sw.f(0));
    }

    @Override // defpackage.AbstractC2371Wu1
    public final String c(int i) {
        if (AbstractC9445z83.a(i, 0)) {
            return "value";
        }
        return AbstractC9445z83.a(i, 1) ? "block" : super.c(i);
    }
}
