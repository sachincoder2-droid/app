package defpackage;

/* JADX INFO: renamed from: Nk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1396Nk2 {
    public final C9126xy1 a;
    public float b;
    public boolean c;
    public float d;
    public EnumC0773Hk2 e;
    public EnumC0773Hk2 f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;
    public boolean m;
    public final C8590vy1 n;
    public C1292Mk2 o;

    public C1396Nk2() {
        EnumC0773Hk2 enumC0773Hk2 = EnumC0773Hk2.P;
        this.a = T03.h(enumC0773Hk2, H53.Y);
        this.b = 1.0f;
        this.e = enumC0773Hk2;
        this.f = enumC0773Hk2;
        this.g = 1.8f;
        this.j = 1.6f;
        this.k = 1.0f;
        this.n = S03.e(0L);
    }

    public final float a() {
        float f;
        float f2 = this.h;
        float f3 = this.i - f2;
        float f4 = this.j / 1.6f;
        if (f4 < 0.0f) {
            f4 = 0.0f;
        } else if (f4 > 1.0f) {
            f4 = 1.0f;
        }
        if (f4 < 0.5f) {
            f = 4.0f * f4 * f4 * f4;
        } else {
            float f5 = (f4 * (-2.0f)) + 2.0f;
            f = 1.0f - (((f5 * f5) * f5) / 2.0f);
        }
        return (f * f3) + f2;
    }

    public final EnumC0773Hk2 b() {
        return (EnumC0773Hk2) this.a.getValue();
    }

    public final void c() {
        this.e = b();
        this.f = b();
        this.g = 1.8f;
        this.h = b().O;
        this.i = b().O;
        this.j = 1.6f;
        this.k = this.b;
    }
}
