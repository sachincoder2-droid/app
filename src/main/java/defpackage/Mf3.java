package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class Mf3 {
    public static C6986pz0 a;
    public static C6986pz0 b;

    public static final long a(int i, int i2) {
        return (((long) i2) & 4294967295L) | (((long) i) << 32);
    }

    public static final C6298nP1 b(long j, long j2) {
        return new C6298nP1(C1935Sp1.e(j), C1935Sp1.f(j), C2088Ub2.d(j2) + C1935Sp1.e(j), C2088Ub2.b(j2) + C1935Sp1.f(j));
    }

    public static final C6986pz0 c() {
        C6986pz0 c6986pz0 = b;
        if (c6986pz0 != null) {
            return c6986pz0;
        }
        C6450nz0 c6450nz0 = new C6450nz0("Rounded.Warning", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = ZJ2.a;
        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
        C0724Gy1 c0724Gy1 = new C0724Gy1();
        c0724Gy1.i(4.47f, 21.0f);
        c0724Gy1.f(15.06f);
        c0724Gy1.d(1.54f, 0.0f, 2.5f, -1.67f, 1.73f, -3.0f);
        c0724Gy1.g(13.73f, 4.99f);
        c0724Gy1.d(-0.77f, -1.33f, -2.69f, -1.33f, -3.46f, 0.0f);
        c0724Gy1.g(2.74f, 18.0f);
        c0724Gy1.d(-0.77f, 1.33f, 0.19f, 3.0f, 1.73f, 3.0f);
        c0724Gy1.b();
        c0724Gy1.i(12.0f, 14.0f);
        c0724Gy1.d(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
        c0724Gy1.m(-2.0f);
        c0724Gy1.d(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
        c0724Gy1.k(1.0f, 0.45f, 1.0f, 1.0f);
        c0724Gy1.m(2.0f);
        c0724Gy1.d(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
        c0724Gy1.b();
        c0724Gy1.i(13.0f, 18.0f);
        c0724Gy1.f(-2.0f);
        c0724Gy1.m(-2.0f);
        c0724Gy1.f(2.0f);
        c0724Gy1.m(2.0f);
        c0724Gy1.b();
        C6450nz0.a(c6450nz0, c0724Gy1.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C6986pz0 c6986pz0B = c6450nz0.b();
        b = c6986pz0B;
        return c6986pz0B;
    }

    public static final long d(long j) {
        return AbstractC4986iW.a((int) (j >> 32), (int) (j & 4294967295L));
    }
}
