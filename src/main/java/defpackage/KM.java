package defpackage;

import com.google.crypto.tink.shaded.protobuf.Reader;

/* JADX INFO: loaded from: classes.dex */
public abstract class KM {
    public static final MM a = new MM(AbstractC8255ui.c, C8289uq0.a0);

    public static final MM a(InterfaceC7451ri interfaceC7451ri, W8 w8, C7639sQ c7639sQ, int i) {
        if (AbstractC2894ag3.b(interfaceC7451ri, AbstractC8255ui.c) && AbstractC2894ag3.b(w8, C8289uq0.a0)) {
            c7639sQ.b0(345962472);
            c7639sQ.r(false);
            return a;
        }
        c7639sQ.b0(346016319);
        boolean z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && c7639sQ.g(interfaceC7451ri)) || (i & 6) == 4;
        if ((((i & 112) ^ 48) <= 32 || !c7639sQ.g(w8)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object objQ = c7639sQ.Q();
        if (z3 || objQ == C6300nQ.a) {
            objQ = new MM(interfaceC7451ri, w8);
            c7639sQ.l0(objQ);
        }
        MM mm = (MM) objQ;
        c7639sQ.r(false);
        return mm;
    }

    public static final long b(int i, int i2, int i3, boolean z) {
        if (!z) {
            return AbstractC5848li3.a(0, i3, i, i2);
        }
        int iMin = Math.min(i, 262142);
        int iMin2 = Reader.READ_DONE;
        int iMin3 = i2 == Integer.MAX_VALUE ? Integer.MAX_VALUE : Math.min(i2, 262142);
        int iC = AbstractC5848li3.c(iMin3 == Integer.MAX_VALUE ? iMin : iMin3);
        if (i3 != Integer.MAX_VALUE) {
            iMin2 = Math.min(iC, i3);
        }
        return AbstractC5848li3.a(Math.min(iC, 0), iMin2, iMin, iMin3);
    }
}
