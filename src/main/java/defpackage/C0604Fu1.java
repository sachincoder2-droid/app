package defpackage;

/* JADX INFO: renamed from: Fu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0604Fu1 extends AbstractC2371Wu1 {
    public static final C0604Fu1 c = new C0604Fu1(0, 3, 1);

    @Override // defpackage.AbstractC2371Wu1
    public final void a(C1961Sw c1961Sw, InterfaceC5041ii interfaceC5041ii, C2878ad2 c2878ad2, C8711wQ c8711wQ) {
        C2508Yc2 c2508Yc2 = (C2508Yc2) c1961Sw.f(1);
        C5695l9 c5695l9 = (C5695l9) c1961Sw.f(0);
        C4755he0 c4755he0 = (C4755he0) c1961Sw.f(2);
        C2878ad2 c2878ad2H = c2508Yc2.h();
        try {
            if (!c4755he0.b.A()) {
                AbstractC5255jW2.c("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
                throw null;
            }
            c4755he0.a.z(interfaceC5041ii, c2878ad2H, c8711wQ);
            c2878ad2H.e(true);
            c2878ad2.d();
            c5695l9.getClass();
            c2878ad2.v(c2508Yc2, c2508Yc2.d(c5695l9));
            c2878ad2.j();
        } catch (Throwable th) {
            c2878ad2H.e(false);
            throw th;
        }
    }

    @Override // defpackage.AbstractC2371Wu1
    public final String c(int i) {
        if (AbstractC9445z83.a(i, 0)) {
            return "anchor";
        }
        if (AbstractC9445z83.a(i, 1)) {
            return "from";
        }
        return AbstractC9445z83.a(i, 2) ? "fixups" : super.c(i);
    }
}
