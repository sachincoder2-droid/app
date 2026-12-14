package defpackage;

/* JADX INFO: renamed from: uu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8306uu1 extends AbstractC2371Wu1 {
    public static final C8306uu1 c = new C8306uu1(0, 4, 1);

    @Override // defpackage.AbstractC2371Wu1
    public final void a(C1961Sw c1961Sw, InterfaceC5041ii interfaceC5041ii, C2878ad2 c2878ad2, C8711wQ c8711wQ) {
        AbstractC3442cj1 abstractC3442cj1 = (AbstractC3442cj1) c1961Sw.f(2);
        AbstractC8175uQ abstractC8175uQ = (AbstractC8175uQ) c1961Sw.f(1);
        abstractC8175uQ.j(abstractC3442cj1);
        AbstractC5255jW2.d("Could not resolve state for movable content");
        throw null;
    }

    @Override // defpackage.AbstractC2371Wu1
    public final String c(int i) {
        if (AbstractC9445z83.a(i, 0)) {
            return "resolvedState";
        }
        if (AbstractC9445z83.a(i, 1)) {
            return "resolvedCompositionContext";
        }
        if (AbstractC9445z83.a(i, 2)) {
            return "from";
        }
        return AbstractC9445z83.a(i, 3) ? "to" : super.c(i);
    }
}
