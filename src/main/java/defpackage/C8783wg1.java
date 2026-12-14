package defpackage;

/* JADX INFO: renamed from: wg1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8783wg1 {
    public static C8783wg1 h;
    public final EnumC8144uI0 a;
    public final ZA2 b;
    public final GY c;
    public final InterfaceC7175qg0 d;
    public final ZA2 e;
    public float f = Float.NaN;
    public float g = Float.NaN;

    public C8783wg1(EnumC8144uI0 enumC8144uI0, ZA2 za2, HY hy, InterfaceC7175qg0 interfaceC7175qg0) {
        this.a = enumC8144uI0;
        this.b = za2;
        this.c = hy;
        this.d = interfaceC7175qg0;
        this.e = Va3.e(za2, enumC8144uI0);
    }

    public final long a(int i, long j) {
        int iJ;
        float f = this.g;
        float f2 = this.f;
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            float fB = Ca3.b(AbstractC9051xg1.a, this.e, AbstractC5848li3.b(0, 0, 15), this.c, this.d, null, 1, 96).b();
            float fB2 = Ca3.b(AbstractC9051xg1.b, this.e, AbstractC5848li3.b(0, 0, 15), this.c, this.d, null, 2, 96).b() - fB;
            this.g = fB;
            this.f = fB2;
            f2 = fB2;
            f = fB;
        }
        if (i != 1) {
            int iRound = Math.round((f2 * (i - 1)) + f);
            iJ = iRound >= 0 ? iRound : 0;
            int iH = C5772lS.h(j);
            if (iJ > iH) {
                iJ = iH;
            }
        } else {
            iJ = C5772lS.j(j);
        }
        return AbstractC5848li3.a(C5772lS.k(j), C5772lS.i(j), iJ, C5772lS.h(j));
    }
}
