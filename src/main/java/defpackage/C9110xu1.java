package defpackage;

/* JADX INFO: renamed from: xu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9110xu1 extends AbstractC2371Wu1 {
    public static final C9110xu1 c = new C9110xu1(0, 1, 1);

    @Override // defpackage.AbstractC2371Wu1
    public final void a(C1961Sw c1961Sw, InterfaceC5041ii interfaceC5041ii, C2878ad2 c2878ad2, C8711wQ c8711wQ) {
        for (Object obj : (Object[]) c1961Sw.f(0)) {
            interfaceC5041ii.b(obj);
        }
    }

    @Override // defpackage.AbstractC2371Wu1
    public final String c(int i) {
        return AbstractC9445z83.a(i, 0) ? "nodes" : super.c(i);
    }
}
