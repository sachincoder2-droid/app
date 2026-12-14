package defpackage;

/* JADX INFO: renamed from: gA2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4365gA2 {
    public static final YJ1 f = Ih3.g(C3924eY1.q0, C2288Vz2.S);
    public final C8054ty1 a;
    public final C8054ty1 b = Xe3.c(0.0f);
    public C6298nP1 c = C6298nP1.e;
    public long d = SA2.b;
    public final C9126xy1 e;

    public C4365gA2(EnumC1855Rv1 enumC1855Rv1, float f2) {
        this.a = Xe3.c(f2);
        this.e = T03.h(enumC1855Rv1, H53.Y);
    }

    public final float a() {
        return this.a.h();
    }

    public final void b(EnumC1855Rv1 enumC1855Rv1, C6298nP1 c6298nP1, int i, int i2) {
        float f2;
        float f3 = i2 - i;
        this.b.i(f3);
        C6298nP1 c6298nP2 = this.c;
        float f4 = c6298nP2.a;
        float f5 = c6298nP1.a;
        C8054ty1 c8054ty1 = this.a;
        float f6 = c6298nP1.b;
        if (f5 != f4 || f6 != c6298nP2.b) {
            boolean z = enumC1855Rv1 == EnumC1855Rv1.O;
            if (z) {
                f5 = f6;
            }
            float f7 = z ? c6298nP1.d : c6298nP1.c;
            float fH = c8054ty1.h();
            float f8 = i;
            float f9 = fH + f8;
            if (f7 <= f9 && (f5 >= fH || f7 - f5 <= f8)) {
                f2 = (f5 >= fH || f7 - f5 > f8) ? 0.0f : f5 - fH;
            } else {
                f2 = f7 - f9;
            }
            c8054ty1.i(c8054ty1.h() + f2);
            this.c = c6298nP1;
        }
        c8054ty1.i(AbstractC9316yf3.h(c8054ty1.h(), 0.0f, f3));
    }
}
