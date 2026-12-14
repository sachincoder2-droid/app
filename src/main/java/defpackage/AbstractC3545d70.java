package defpackage;

import java.util.Map;

/* JADX INFO: renamed from: d70, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3545d70 {
    public static final UF2 a;
    public static final C0149Bk2 b;
    public static final C0149Bk2 c;
    public static final C0149Bk2 d;

    static {
        C5120j10 c5120j10 = C5120j10.b0;
        C5120j10 c5120j11 = C5120j10.c0;
        UF2 uf2 = VJ2.a;
        a = new UF2(c5120j10, c5120j11);
        b = Ea3.f(0.0f, 400.0f, null, 5);
        Map map = AbstractC8430vM2.a;
        c = Ea3.f(0.0f, 400.0f, new WB0(Kf3.a(1, 1)), 1);
        d = Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1);
    }

    public static C4616h70 a(RF2 rf2, int i) {
        InterfaceC1262Md0 interfaceC1262Md0F = rf2;
        if ((i & 1) != 0) {
            interfaceC1262Md0F = Ea3.f(0.0f, 400.0f, null, 5);
        }
        return new C4616h70(new PE2(new C2294Wb0(0.0f, interfaceC1262Md0F), null, null, null, false, null, 62));
    }

    public static B80 b(RF2 rf2, int i) {
        InterfaceC1262Md0 interfaceC1262Md0F = rf2;
        if ((i & 1) != 0) {
            interfaceC1262Md0F = Ea3.f(0.0f, 400.0f, null, 5);
        }
        return new B80(new PE2(new C2294Wb0(0.0f, interfaceC1262Md0F), null, null, null, false, null, 62));
    }

    public static C4616h70 c(RF2 rf2, float f, int i) {
        InterfaceC1262Md0 interfaceC1262Md0F = rf2;
        if ((i & 1) != 0) {
            interfaceC1262Md0F = Ea3.f(0.0f, 400.0f, null, 5);
        }
        return new C4616h70(new PE2(null, null, null, new C5530kY1(f, BE2.b, interfaceC1262Md0F), false, null, 55));
    }

    public static B80 d(RF2 rf2, int i) {
        C1413Np c1413Np;
        InterfaceC1262Md0 interfaceC1262Md0F = rf2;
        if ((i & 1) != 0) {
            Map map = AbstractC8430vM2.a;
            interfaceC1262Md0F = Ea3.f(0.0f, 400.0f, new C3568dC0(Mf3.a(1, 1)), 1);
        }
        C1309Mp c1309Mp = C8289uq0.Z;
        C5120j10 c5120j10 = C5120j10.h0;
        if (AbstractC2894ag3.b(c1309Mp, C8289uq0.X)) {
            c1413Np = C8289uq0.P;
        } else {
            c1413Np = AbstractC2894ag3.b(c1309Mp, c1309Mp) ? C8289uq0.V : C8289uq0.S;
        }
        return new B80(new PE2(null, null, new C8123uD(c1413Np, new C2265Vu(3, c5120j10), interfaceC1262Md0F, true), null, false, null, 59));
    }
}
