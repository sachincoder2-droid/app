package defpackage;

/* JADX INFO: renamed from: su1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7770su1 extends AbstractC2371Wu1 {
    public static final C7770su1 c = new C7770su1(0, 2, 1);

    @Override // defpackage.AbstractC2371Wu1
    public final void a(C1961Sw c1961Sw, InterfaceC5041ii interfaceC5041ii, C2878ad2 c2878ad2, C8711wQ c8711wQ) {
        C3033bC0 c3033bC0 = (C3033bC0) c1961Sw.f(1);
        int i = c3033bC0 != null ? c3033bC0.a : 0;
        C7855tD c7855tD = (C7855tD) c1961Sw.f(0);
        if (i > 0) {
            interfaceC5041ii = new C2039Tp1(interfaceC5041ii, i);
        }
        c7855tD.x(interfaceC5041ii, c2878ad2, c8711wQ);
    }

    @Override // defpackage.AbstractC2371Wu1
    public final String c(int i) {
        if (AbstractC9445z83.a(i, 0)) {
            return "changes";
        }
        return AbstractC9445z83.a(i, 1) ? "effectiveNodeIndex" : super.c(i);
    }
}
