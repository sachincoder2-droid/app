package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class OJ2 {
    public static final C2305We a = new C2305We(C2143Up1.a, 0, 0);

    public static final DE2 a(InterfaceC9234yM2 interfaceC9234yM2, C0950Jd c0950Jd) {
        InterfaceC2247Vp1 interfaceC2247Vp1;
        DE2 de2A = interfaceC9234yM2.a(c0950Jd);
        int length = c0950Jd.O.length();
        C0950Jd c0950Jd2 = de2A.a;
        int length2 = c0950Jd2.O.length();
        int iMin = Math.min(length, 100);
        int i = 0;
        while (true) {
            interfaceC2247Vp1 = de2A.b;
            if (i >= iMin) {
                break;
            }
            b(interfaceC2247Vp1.d(i), length2, i);
            i++;
        }
        b(interfaceC2247Vp1.d(length), length2, length);
        int iMin2 = Math.min(length2, 100);
        for (int i2 = 0; i2 < iMin2; i2++) {
            c(interfaceC2247Vp1.c(i2), length, i2);
        }
        c(interfaceC2247Vp1.c(length2), length, length2);
        return new DE2(c0950Jd2, new C2305We(interfaceC2247Vp1, c0950Jd.O.length(), c0950Jd2.O.length()));
    }

    public static final void b(int i, int i2, int i3) {
        if (i < 0 || i > i2) {
            throw new IllegalStateException(AbstractC3708dj.k(AbstractC1329Mu.k(i3, i, "OffsetMapping.originalToTransformed returned invalid mapping: ", " -> ", " is not in range of transformed text [0, "), i2, ']').toString());
        }
    }

    public static final void c(int i, int i2, int i3) {
        if (i < 0 || i > i2) {
            throw new IllegalStateException(AbstractC3708dj.k(AbstractC1329Mu.k(i3, i, "OffsetMapping.transformedToOriginal returned invalid mapping: ", " -> ", " is not in range of original text [0, "), i2, ']').toString());
        }
    }
}
