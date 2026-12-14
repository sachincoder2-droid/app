package defpackage;

/* JADX INFO: renamed from: p13, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6731p13 {
    public static final long[] a = {600, 1800};

    public static C0665Gj2 a(C1185Lj2 c1185Lj2, int[] iArr) {
        int i;
        int iC = AbstractC0094Ax.C(c1185Lj2.e);
        if (iC == 0) {
            int i2 = -1;
            if (iArr.length >= 3 && AbstractC0450Ei.G(iArr) == 80) {
                return new C0665Gj2(2, -1);
            }
            if (iArr.length == 2 && (i = iArr[1]) > 0) {
                i2 = i;
            }
            return new C0665Gj2(1, i2);
        }
        if (iC != 1) {
            throw new C6288nN();
        }
        int i3 = c1185Lj2.f;
        if (i3 <= 0 || iArr.length != 3 || iArr[0] != 1 || iArr[1] != i3 || iArr[2] != 80) {
            return null;
        }
        C3208br2 c3208br2 = C3312cF0.a;
        if (i3 >= 1) {
            return new C0665Gj2(3, ((i3 - 1) * 160) + 400);
        }
        throw new IllegalArgumentException(AbstractC6494o8.j("frames ", i3).toString());
    }

    public static String b(String str, String str2, InterfaceC0139Bi0 interfaceC0139Bi0) {
        String strX0 = AbstractC5868ln2.x0(str2, '.');
        String strG = NK.g(str, ".", strX0);
        if (!((Boolean) interfaceC0139Bi0.k(strG)).booleanValue()) {
            return strG;
        }
        int i = 2;
        while (i < 1000) {
            String strI = AbstractC1258Mc0.i(str, i, "-", ".", strX0);
            if (!((Boolean) interfaceC0139Bi0.k(strI)).booleanValue()) {
                return strI;
            }
            i++;
        }
        return AbstractC1258Mc0.i(str, i, "-", ".", strX0);
    }
}
