package defpackage;

/* JADX INFO: renamed from: Oa2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1460Oa2 {
    public static final C0149Bk2 a = Ea3.f(0.0f, 0.0f, null, 7);

    public static final InterfaceC2232Vl2 a(long j, InterfaceC1262Md0 interfaceC1262Md0, String str, C7639sQ c7639sQ, int i, int i2) {
        if ((i2 & 2) != 0) {
            interfaceC1262Md0 = a;
        }
        InterfaceC1262Md0 interfaceC1262Md1 = interfaceC1262Md0;
        if ((i2 & 4) != 0) {
            str = "ColorAnimation";
        }
        String str2 = str;
        boolean zG = c7639sQ.g(C8427vM.f(j));
        Object objQ = c7639sQ.Q();
        if (zG || objQ == C6300nQ.a) {
            CM cmF = C8427vM.f(j);
            DG dg = DG.n0;
            I i3 = new I(cmF, 16);
            UF2 uf2 = VJ2.a;
            UF2 uf3 = new UF2(dg, i3);
            c7639sQ.l0(uf3);
            objQ = uf3;
        }
        return AbstractC3143bd.c(new C8427vM(j), (UF2) objQ, interfaceC1262Md1, null, str2, null, c7639sQ, ((i << 3) & 896) | ((i << 6) & 57344), 8);
    }
}
