package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class K53 {
    public static final int[][] a = {new int[]{-15050241, -5878273, -4199425, -9193217}, new int[]{-45814, -18386, -3393, -25032}, new int[]{-16429569, -11675137, -2492417, -10041345}};
    public static C6986pz0 b;

    public static C8783wg1 a(C8783wg1 c8783wg1, EnumC8144uI0 enumC8144uI0, ZA2 za2, GY gy, InterfaceC7175qg0 interfaceC7175qg0) {
        if (c8783wg1 != null && enumC8144uI0 == c8783wg1.a && AbstractC2894ag3.b(za2, c8783wg1.b) && gy.a() == c8783wg1.c.a() && interfaceC7175qg0 == c8783wg1.d) {
            return c8783wg1;
        }
        C8783wg1 c8783wg2 = C8783wg1.h;
        if (c8783wg2 != null && enumC8144uI0 == c8783wg2.a && AbstractC2894ag3.b(za2, c8783wg2.b) && gy.a() == c8783wg2.c.a() && interfaceC7175qg0 == c8783wg2.d) {
            return c8783wg2;
        }
        C8783wg1 c8783wg3 = new C8783wg1(enumC8144uI0, Va3.e(za2, enumC8144uI0), new HY(gy.a(), gy.p()), interfaceC7175qg0);
        C8783wg1.h = c8783wg3;
        return c8783wg3;
    }

    public static final C6986pz0 b() {
        C6986pz0 c6986pz0 = b;
        if (c6986pz0 != null) {
            return c6986pz0;
        }
        C6450nz0 c6450nz0 = new C6450nz0("Rounded.Star", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i = ZJ2.a;
        C0453Ei2 c0453Ei2 = new C0453Ei2(C8427vM.b);
        C0724Gy1 c0724Gy1D = NK.d(12.0f, 17.27f, 4.15f, 2.51f);
        c0724Gy1D.d(0.76f, 0.46f, 1.69f, -0.22f, 1.49f, -1.08f);
        c0724Gy1D.h(-1.1f, -4.72f);
        c0724Gy1D.h(3.67f, -3.18f);
        c0724Gy1D.d(0.67f, -0.58f, 0.31f, -1.68f, -0.57f, -1.75f);
        c0724Gy1D.h(-4.83f, -0.41f);
        c0724Gy1D.h(-1.89f, -4.46f);
        c0724Gy1D.d(-0.34f, -0.81f, -1.5f, -0.81f, -1.84f, 0.0f);
        c0724Gy1D.g(9.19f, 8.63f);
        c0724Gy1D.g(4.36f, 9.04f);
        c0724Gy1D.d(-0.88f, 0.07f, -1.24f, 1.17f, -0.57f, 1.75f);
        c0724Gy1D.h(3.67f, 3.18f);
        c0724Gy1D.h(-1.1f, 4.72f);
        c0724Gy1D.d(-0.2f, 0.86f, 0.73f, 1.54f, 1.49f, 1.08f);
        c0724Gy1D.g(12.0f, 17.27f);
        c0724Gy1D.b();
        C6450nz0.a(c6450nz0, c0724Gy1D.O, "", c0453Ei2, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 14336);
        C6986pz0 c6986pz0B = c6450nz0.b();
        b = c6986pz0B;
        return c6986pz0B;
    }

    public static float c(float f) {
        if (f <= 1.0E-12f) {
            return -120.0f;
        }
        return (float) (Math.log10(f) * 10.0d);
    }

    public static void d(int i, int i2, float[] fArr) {
        fArr[i2] = ((i >> 16) & 255) / 255.0f;
        fArr[i2 + 1] = ((i >> 8) & 255) / 255.0f;
        fArr[i2 + 2] = (i & 255) / 255.0f;
    }
}
