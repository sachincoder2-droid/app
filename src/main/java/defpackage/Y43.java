package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class Y43 {
    public static final Object a = new Object();
    public static C6986pz0 b;

    public static final void a(int i, C7639sQ c7639sQ) {
        c7639sQ.d0(-463418859);
        if (i == 0 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            c7639sQ.b0(928703571);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = new T00(context);
                c7639sQ.l0(objQ);
            }
            T00 t00 = (T00) objQ;
            Object objI = AbstractC9355yo2.i(928705484, c7639sQ, false);
            if (objI == c6536oI) {
                objI = R03.d(0);
                c7639sQ.l0(objI);
            }
            C8322uy1 c8322uy1 = (C8322uy1) objI;
            c7639sQ.r(false);
            int iH = c8322uy1.h();
            c7639sQ.b0(928707133);
            boolean zE = c7639sQ.e(iH);
            Object objQ2 = c7639sQ.Q();
            H53 h53 = H53.Y;
            if (zE || objQ2 == c6536oI) {
                objQ2 = T03.h(AbstractC6552oM.k0(t00.k(), new BT(10)), h53);
                c7639sQ.l0(objQ2);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ2;
            Object objI2 = AbstractC9355yo2.i(928709395, c7639sQ, false);
            if (objI2 == c6536oI) {
                objI2 = T03.h(null, h53);
                c7639sQ.l0(objI2);
            }
            InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) objI2;
            Object objI3 = AbstractC9355yo2.i(928711507, c7639sQ, false);
            if (objI3 == c6536oI) {
                objI3 = T03.h(null, h53);
                c7639sQ.l0(objI3);
            }
            c7639sQ.r(false);
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(430256095, c7639sQ, new C9148y3(interfaceC6123mk1, context, t00, interfaceC6123mk2, (InterfaceC6123mk1) objI3, c8322uy1, 4)), c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new C7524s(i, 19);
        }
    }

    public static int b(String str) {
        if (str.length() != 2) {
            return -1;
        }
        int lowerCase = Character.toLowerCase(str.charAt(0)) - 'a';
        int iCharAt = str.charAt(1) - '1';
        if (lowerCase < 0 || lowerCase >= 8 || iCharAt < 0 || iCharAt >= 8) {
            return -1;
        }
        return (iCharAt * 8) + lowerCase;
    }
}
