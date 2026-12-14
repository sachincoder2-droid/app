package defpackage;

import android.content.Context;
import android.content.Intent;
import android.provider.Settings;
import android.view.View;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class T03 {
    public static final float[] a = {38.2946f, 51.6963f, 73.5318f, 51.5014f, 56.0252f, 71.7366f, 41.5493f, 92.3655f, 70.7299f, 92.2041f};

    public static final InterfaceC6123mk1 a(InterfaceC9308ye0 interfaceC9308ye0, Object obj, PU pu, C7639sQ c7639sQ, int i, int i2) {
        if ((i2 & 2) != 0) {
            pu = O50.O;
        }
        PU pu2 = pu;
        boolean zI = c7639sQ.i(pu2) | c7639sQ.i(interfaceC9308ye0);
        Object objQ = c7639sQ.Q();
        if (zI || objQ == C6300nQ.a) {
            objQ = new C2212Vg2(pu2, interfaceC9308ye0, null);
            c7639sQ.l0(objQ);
        }
        return m(obj, interfaceC9308ye0, pu2, (InterfaceC0555Fi0) objQ, c7639sQ, ((i >> 3) & 14) | ((i << 3) & 112) | (i & 896));
    }

    public static final InterfaceC6123mk1 b(InterfaceC2336Wl2 interfaceC2336Wl2, C7639sQ c7639sQ) {
        return a(interfaceC2336Wl2, interfaceC2336Wl2.getValue(), O50.O, c7639sQ, 8, 0);
    }

    public static final C8266uk1 c() {
        C2231Vl1 c2231Vl1 = AbstractC1588Pg2.b;
        C8266uk1 c8266uk1 = (C8266uk1) c2231Vl1.i();
        if (c8266uk1 != null) {
            return c8266uk1;
        }
        C8266uk1 c8266uk2 = new C8266uk1(new C7371rQ[0]);
        c2231Vl1.x(c8266uk2);
        return c8266uk2;
    }

    public static final RY d(InterfaceC0035Ai0 interfaceC0035Ai0) {
        C2231Vl1 c2231Vl1 = AbstractC1588Pg2.a;
        return new RY(interfaceC0035Ai0, null);
    }

    public static final RY e(InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC1484Og2 interfaceC1484Og2) {
        C2231Vl1 c2231Vl1 = AbstractC1588Pg2.a;
        return new RY(interfaceC0035Ai0, interfaceC1484Og2);
    }

    public static boolean f(Context context) {
        Object nu1;
        try {
            nu1 = Settings.Secure.getString(context.getContentResolver(), "voice_interaction_service");
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str = (String) nu1;
        if (str == null) {
            return false;
        }
        return AbstractC5868ln2.l0(str, '/', str).equals(context.getPackageName());
    }

    public static boolean g(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "assistant");
        if (string == null) {
            return false;
        }
        return AbstractC5868ln2.l0(string, '/', string).equals(context.getPackageName());
    }

    public static final C9126xy1 h(Object obj, InterfaceC1484Og2 interfaceC1484Og2) {
        int i = T2.b;
        return new C9126xy1(obj, interfaceC1484Og2);
    }

    public static void j(Context context) {
        Iterator it = AbstractC6820pM.i(new Intent("android.settings.VOICE_INPUT_SETTINGS"), new Intent("android.settings.MANAGE_DEFAULT_APPS_SETTINGS"), new Intent("android.settings.SETTINGS")).iterator();
        while (it.hasNext()) {
            try {
                context.startActivity(((Intent) it.next()).addFlags(268435456));
                return;
            } catch (Exception unused) {
            }
        }
    }

    public static final InterfaceC6123mk1 k(C7639sQ c7639sQ, InterfaceC0555Fi0 interfaceC0555Fi0, Object obj) {
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = h(obj, H53.Y);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        UG2 ug2 = UG2.a;
        boolean zI = c7639sQ.i(interfaceC0555Fi0);
        Object objQ2 = c7639sQ.Q();
        if (zI || objQ2 == c6536oI) {
            objQ2 = new C1692Qg2(interfaceC0555Fi0, interfaceC6123mk1, null);
            c7639sQ.l0(objQ2);
        }
        A03.e(c7639sQ, (InterfaceC0555Fi0) objQ2, ug2);
        return interfaceC6123mk1;
    }

    public static final InterfaceC6123mk1 l(Object obj, Object obj2, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i) {
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = h(obj, H53.Y);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        boolean zI = c7639sQ.i(interfaceC0555Fi0);
        Object objQ2 = c7639sQ.Q();
        if (zI || objQ2 == c6536oI) {
            objQ2 = new C1796Rg2(interfaceC0555Fi0, interfaceC6123mk1, null);
            c7639sQ.l0(objQ2);
        }
        A03.e(c7639sQ, (InterfaceC0555Fi0) objQ2, obj2);
        return interfaceC6123mk1;
    }

    public static final InterfaceC6123mk1 m(Object obj, Object obj2, Object obj3, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ, int i) {
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = h(obj, H53.Y);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        boolean zI = c7639sQ.i(interfaceC0555Fi0);
        Object objQ2 = c7639sQ.Q();
        if (zI || objQ2 == c6536oI) {
            objQ2 = new C1900Sg2(interfaceC0555Fi0, interfaceC6123mk1, null);
            c7639sQ.l0(objQ2);
        }
        A03.f(obj2, obj3, (InterfaceC0555Fi0) objQ2, c7639sQ);
        return interfaceC6123mk1;
    }

    public static final InterfaceC6123mk1 n(Object obj, Object[] objArr, InterfaceC0555Fi0 interfaceC0555Fi0, C7639sQ c7639sQ) {
        Object objQ = c7639sQ.Q();
        C6536oI c6536oI = C6300nQ.a;
        if (objQ == c6536oI) {
            objQ = h(obj, H53.Y);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        boolean zI = c7639sQ.i(interfaceC0555Fi0);
        Object objQ2 = c7639sQ.Q();
        if (zI || objQ2 == c6536oI) {
            objQ2 = new C2004Tg2(interfaceC0555Fi0, interfaceC6123mk1, null);
            c7639sQ.l0(objQ2);
        }
        A03.h(objArrCopyOf, (InterfaceC0555Fi0) objQ2, c7639sQ);
        return interfaceC6123mk1;
    }

    public static final InterfaceC6123mk1 o(Object obj, C7639sQ c7639sQ) {
        Object objQ = c7639sQ.Q();
        if (objQ == C6300nQ.a) {
            objQ = h(obj, H53.Y);
            c7639sQ.l0(objQ);
        }
        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) objQ;
        interfaceC6123mk1.setValue(obj);
        return interfaceC6123mk1;
    }

    public static final View p(InterfaceC4458gY interfaceC4458gY) {
        if (((AbstractC2902ai1) interfaceC4458gY).O.a0) {
            return (View) KI0.a(S03.h(interfaceC4458gY));
        }
        Cf3.d("Cannot get View because the Modifier node is not currently attached.");
        throw null;
    }

    public static final C0539Fe0 q(InterfaceC0035Ai0 interfaceC0035Ai0) {
        return new C0539Fe0(new C2420Xg2(interfaceC0035Ai0, null), 1);
    }
}
