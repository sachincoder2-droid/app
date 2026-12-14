package defpackage;

/* JADX INFO: renamed from: Ku1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1124Ku1 extends AbstractC2371Wu1 {
    public static final C1124Ku1 c = new C1124Ku1(2, 0, 2);

    @Override // defpackage.AbstractC2371Wu1
    public final void a(C1961Sw c1961Sw, InterfaceC5041ii interfaceC5041ii, C2878ad2 c2878ad2, C8711wQ c8711wQ) {
        interfaceC5041ii.g(c1961Sw.e(0), c1961Sw.e(1));
    }

    @Override // defpackage.AbstractC2371Wu1
    public final String b(int i) {
        if (AbstractC8909x83.d(i, 0)) {
            return "removeIndex";
        }
        return AbstractC8909x83.d(i, 1) ? "count" : super.b(i);
    }
}
