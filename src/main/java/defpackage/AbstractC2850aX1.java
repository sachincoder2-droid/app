package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: renamed from: aX1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2850aX1 {
    public static final C3118bX1 a = new C3118bX1(AbstractC8255ui.a, C8289uq0.X);

    public static final long a(int i, int i2, int i3, boolean z) {
        if (!z) {
            return AbstractC5848li3.a(i, i2, 0, i3);
        }
        int iMin = Math.min(i, 262142);
        int iMin2 = Reader.READ_DONE;
        int iMin3 = i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i2, 262142);
        int iC = AbstractC5848li3.c(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
        if (i3 != Integer.MAX_VALUE) {
            iMin2 = Math.min(iC, i3);
        }
        return AbstractC5848li3.a(iMin, iMin3, Math.min(iC, 0), iMin2);
    }

    public static final C3118bX1 b(InterfaceC6916pi interfaceC6916pi, C1309Mp c1309Mp, C7639sQ c7639sQ, int i) {
        if (AbstractC2894ag3.b(interfaceC6916pi, AbstractC8255ui.a) && AbstractC2894ag3.b(c1309Mp, C8289uq0.X)) {
            c7639sQ.b0(-849081669);
            c7639sQ.r(false);
            return a;
        }
        c7639sQ.b0(-849030798);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && c7639sQ.g(interfaceC6916pi)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !c7639sQ.g(c1309Mp)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objQ = c7639sQ.Q();
        if (z3 || objQ == C6300nQ.a) {
            objQ = new C3118bX1(interfaceC6916pi, c1309Mp);
            c7639sQ.l0(objQ);
        }
        C3118bX1 c3118bX1 = (C3118bX1) objQ;
        c7639sQ.r(false);
        return c3118bX1;
    }
}
