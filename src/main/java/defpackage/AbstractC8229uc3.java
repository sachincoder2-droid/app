package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.Iterator;

/* JADX INFO: renamed from: uc3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8229uc3 {
    public static C6986pz0 a;
    public static C6986pz0 b;

    public static final void a(InterfaceC0035Ai0 interfaceC0035Ai0, C7639sQ c7639sQ, int i) {
        int i2;
        c7639sQ.d0(1227321729);
        if ((i & 14) == 0) {
            i2 = (c7639sQ.i(interfaceC0035Ai0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) == 2 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            Context context = (Context) c7639sQ.l(AndroidCompositionLocals_androidKt.b);
            AbstractC7693sc3.a(false, interfaceC0035Ai0, c7639sQ, (i2 << 3) & 112, 1);
            c7639sQ.b0(-527243512);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                Object obj = BG2.a;
                C8128uE0 c8128uE0 = EnumC8942xG2.P;
                String strA = BG2.a(context);
                c8128uE0.getClass();
                objQ = T03.h(C8128uE0.f(strA), H53.Y);
                c7639sQ.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
            Object objI = AbstractC9355yo2.i(-527241190, c7639sQ, false);
            if (objI == c6536oI) {
                Object obj2 = BG2.a;
                objI = BG2.e(context);
                c7639sQ.l0(objI);
            }
            c7639sQ.r(false);
            A03.i(null, false, 0.0f, 0.0f, null, ZF2.m(164522359, c7639sQ, new C8880x3(interfaceC0035Ai0, (EnumC8942xG2) objI, interfaceC6123mk1, context, 25)), c7639sQ, 196608, 31);
        }
        BO1 bo1V = c7639sQ.v();
        if (bo1V != null) {
            bo1V.d = new O4(i, 20, interfaceC0035Ai0);
        }
    }

    public static final void b(Context context, InterfaceC6123mk1 interfaceC6123mk1, EnumC8942xG2 enumC8942xG2) {
        Object nu1;
        interfaceC6123mk1.setValue(enumC8942xG2);
        Object obj = BG2.a;
        synchronized (BG2.a) {
            BG2.d(context);
            try {
                SharedPreferences.Editor editorEdit = BG2.g(context).edit();
                if (enumC8942xG2 == null) {
                    editorEdit.remove("ui_choice");
                } else {
                    editorEdit.putString("ui_choice", enumC8942xG2.O);
                }
                editorEdit.apply();
            } catch (Throwable unused) {
            }
            Object obj2 = BG2.a;
            try {
                nu1 = BG2.g(context).getString("conversation_language", null);
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            if (nu1 instanceof NU1) {
                nu1 = null;
            }
            String str = (String) nu1;
            C2544Yl2 c2544Yl2 = BG2.d;
            Object obj3 = BG2.a;
            EnumC8942xG2 enumC8942xG2H = BG2.h(enumC8942xG2 != null ? enumC8942xG2.O : null, str);
            c2544Yl2.getClass();
            c2544Yl2.j(null, enumC8942xG2H);
        }
    }

    public static final String c(EnumC8942xG2 enumC8942xG2) {
        String str;
        Object next;
        String str2;
        int iOrdinal = enumC8942xG2.ordinal();
        if (iOrdinal == 0) {
            return "Hinglish";
        }
        if (iOrdinal == 1) {
            str = "en";
        } else if (iOrdinal == 2) {
            str = "hi";
        } else if (iOrdinal == 3) {
            str = "bn";
        } else if (iOrdinal == 4) {
            str = "ur";
        } else {
            if (iOrdinal != 5) {
                throw new C6288nN();
            }
            str = "ne";
        }
        S72.g.getClass();
        Iterator it = S72.S0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((QH0) next).a, str));
        QH0 qh0 = (QH0) next;
        return (qh0 == null || (str2 = qh0.b) == null) ? enumC8942xG2.name() : str2;
    }

    public static InterfaceC3170bi1 d(InterfaceC3170bi1 interfaceC3170bi1, C2293Wb c2293Wb) {
        return interfaceC3170bi1.k(new PointerHoverIconModifierElement(c2293Wb, false));
    }
}
