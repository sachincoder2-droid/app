package defpackage;

/* JADX INFO: renamed from: Hu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0812Hu1 extends AbstractC2371Wu1 {
    public static final C0812Hu1 c = new C0812Hu1(3, 0, 2);

    @Override // defpackage.AbstractC2371Wu1
    public final void a(C1961Sw c1961Sw, InterfaceC5041ii interfaceC5041ii, C2878ad2 c2878ad2, C8711wQ c8711wQ) {
        interfaceC5041ii.e(c1961Sw.e(0), c1961Sw.e(1), c1961Sw.e(2));
    }

    @Override // defpackage.AbstractC2371Wu1
    public final String b(int i) {
        if (AbstractC8909x83.d(i, 0)) {
            return "from";
        }
        if (AbstractC8909x83.d(i, 1)) {
            return "to";
        }
        return AbstractC8909x83.d(i, 2) ? "count" : super.b(i);
    }
}
