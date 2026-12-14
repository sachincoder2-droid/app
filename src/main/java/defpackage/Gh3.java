package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class Gh3 {
    public static C6986pz0 a;

    public static final C6986pz0 a() {
        C6986pz0 c6986pz0 = a;
        if (c6986pz0 != null) {
            return c6986pz0;
        }
        C6450nz0 c6450nz0 = new C6450nz0("Rounded.Security", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = ZJ2.a;
        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
        C0724Gy1 c0724Gy1D = NK.d(11.19f, 1.36f, -7.0f, 3.11f);
        c0724Gy1D.c(3.47f, 4.79f, 3.0f, 5.51f, 3.0f, 6.3f);
        c0724Gy1D.l(11.0f);
        c0724Gy1D.d(0.0f, 5.55f, 3.84f, 10.74f, 9.0f, 12.0f);
        c0724Gy1D.d(5.16f, -1.26f, 9.0f, -6.45f, 9.0f, -12.0f);
        c0724Gy1D.l(6.3f);
        c0724Gy1D.d(0.0f, -0.79f, -0.47f, -1.51f, -1.19f, -1.83f);
        c0724Gy1D.h(-7.0f, -3.11f);
        c0724Gy1D.d(-0.51f, -0.23f, -1.11f, -0.23f, -1.62f, 0.0f);
        c0724Gy1D.b();
        c0724Gy1D.i(12.0f, 11.99f);
        c0724Gy1D.f(7.0f);
        c0724Gy1D.d(-0.53f, 4.12f, -3.28f, 7.79f, -7.0f, 8.94f);
        c0724Gy1D.l(12.0f);
        c0724Gy1D.e(5.0f);
        c0724Gy1D.l(6.3f);
        c0724Gy1D.h(7.0f, -3.11f);
        c0724Gy1D.m(8.8f);
        c0724Gy1D.b();
        C6450nz0.a(c6450nz0, c0724Gy1D.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C6986pz0 c6986pz0B = c6450nz0.b();
        a = c6986pz0B;
        return c6986pz0B;
    }

    public static final void b(Object[] objArr, int i, int i2) {
        while (i < i2) {
            objArr[i] = null;
            i++;
        }
    }
}
