package defpackage;

/* JADX INFO: renamed from: yv1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9382yv1 {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public boolean g;
    public boolean p;
    public float q;
    public float r;
    public EnumC5004ia1 h = EnumC5004ia1.O;
    public int i = 1;
    public float j = 1.0f;
    public int k = -11567873;
    public int l = -9524993;
    public EnumC1543Ov1 m = EnumC1543Ov1.PERSONA;
    public String n = "M.A.Y.A";
    public C8846wv1 o = C8846wv1.i;
    public C3752du0 s = C3752du0.e;

    public final int a(int i) {
        return this.m.a() ? i : this.m.R;
    }

    public final boolean b() {
        EnumC5004ia1 enumC5004ia1 = this.h;
        return (enumC5004ia1 == EnumC5004ia1.O || enumC5004ia1 == EnumC5004ia1.S) ? false : true;
    }

    public final float c() {
        return (b() ? 1.0f : 0.55f) * (this.g ? 0.72f : 1.0f);
    }

    public final boolean d() {
        return this.h == EnumC5004ia1.R;
    }

    public final boolean e() {
        return this.i == 4;
    }

    public final int f(int i) {
        if (!this.m.a()) {
            i = this.m.Q;
        }
        return h(i);
    }

    public final int g(int i) {
        if (!this.m.a()) {
            i = this.m.P;
        }
        return h(i);
    }

    public final int h(int i) {
        int iC = AbstractC0094Ax.C(this.i);
        if (iC == 0) {
            return O93.c(0.45f, i, -12958368);
        }
        if (iC == 1) {
            return O93.c(this.j * 0.18f, i, -13703488);
        }
        if (iC == 2) {
            return O93.c(this.j * 0.26f, i, -13703488);
        }
        if (iC == 3) {
            return O93.c(this.j * 0.34f, i, -8626945);
        }
        if (iC == 4) {
            return O93.c(this.j * 0.16f, i, -1);
        }
        if (iC == 5) {
            return O93.c(0.72f, i, -1096636);
        }
        throw new C6288nN();
    }
}
