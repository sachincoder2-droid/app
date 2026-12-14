package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: Dn0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0367Dn0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public /* synthetic */ Object S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ int U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0367Dn0(int i, InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        super(2, interfaceC4174fU);
        this.T = context;
        this.U = i;
        this.V = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0367Dn0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C0367Dn0 c0367Dn0 = new C0367Dn0(this.U, interfaceC4174fU, this.T, this.V);
        c0367Dn0.S = obj;
        return c0367Dn0;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0199  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        NU1 nu1;
        Object nu2;
        Iterable<ZB0> iterable;
        Object nu3;
        Float f;
        Gg3.i(obj);
        C0457Ej2 c0457Ej2 = C0561Fj2.g;
        Context context = this.T;
        if (c0457Ej2.g(context) == null) {
            return new C0263Cn0("Speaker model abhi phone pe nahi hai — Settings → Voice Guardian se download karo.", 0.0f);
        }
        C9238yN2 c9238yN2 = C9238yN2.a;
        if (C9238yN2.I().isEmpty()) {
            return new C0263Cn0("Pehle apni awaaz record karo.", 0.0f);
        }
        List list = AbstractC0575Fn0.a;
        float[] fArrA = AbstractC0575Fn0.a(context, this.U);
        if (fArrA == null) {
            return new C0263Cn0("Mic nahi mila — Talk band karke dobara try karo.", 0.0f);
        }
        float[] fArrB = C2912ak2.d.k(context).b(fArrA);
        float length = fArrB.length / 16000.0f;
        if (length < 1.0f) {
            return new C0263Cn0(AbstractC6079mb1.e("Sirf ", String.format("%.1f", Arrays.copyOf(new Object[]{new Float(length)}, 1)), "s awaaz mili — poora vaakya bolo."), length);
        }
        C7898tN2 c7898tN2B = C9238yN2.B(fArrB, true);
        Float f2 = null;
        try {
            int i = C92.a;
            nu1 = null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        if (nu1 != null) {
            throw new ClassCastException();
        }
        try {
            C0457Ej2 c0457Ej3 = C0561Fj2.g;
            nu2 = C0457Ej2.j(context).a();
        } catch (Throwable th2) {
            nu2 = new NU1(th2);
        }
        if (nu2 instanceof NU1) {
            nu2 = "";
        }
        float f3 = c7898tN2B.c;
        new Float(f3);
        File file = AbstractC3806e6.a;
        String str = String.format("%.1f", Arrays.copyOf(new Object[]{new Float(length)}, 1));
        String str2 = String.format("%.3f", Arrays.copyOf(new Object[]{new Float(f3)}, 1));
        StringBuilder sb = new StringBuilder("GUARD selftest label=");
        AbstractC0707Gu0.p(sb, this.V, " voiced=", str, "s active=");
        AbstractC0707Gu0.p(sb, (String) nu2, " score=", str2, " conf=");
        sb.append(AbstractC7055qD2.v(c7898tN2B.h));
        sb.append(" shadow=- shadow_score=- shadow_raw=-");
        AbstractC3806e6.c(sb.toString());
        int length2 = fArrB.length;
        if (length2 < 16000) {
            iterable = Q50.O;
        } else {
            ZB0 zb0O = AbstractC9316yf3.o(0, length2 / 16000);
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(zb0O, 10));
            YB0 it = zb0O.iterator();
            while (it.Q) {
                int iA = it.a();
                arrayList.add(AbstractC9316yf3.o(iA * 16000, (iA + 1) * 16000));
            }
            iterable = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (ZB0 zb0 : iterable) {
            try {
                C9238yN2 c9238yN3 = C9238yN2.a;
                int i2 = zb0.O;
                int i3 = zb0.P + 1;
                AbstractC5813lb3.d(i3, fArrB.length);
                nu3 = C9238yN2.B(Arrays.copyOfRange(fArrB, i2, i3), false);
            } catch (Throwable th3) {
                nu3 = new NU1(th3);
            }
            if (nu3 instanceof NU1) {
                nu3 = null;
            }
            C7898tN2 c7898tN2 = (C7898tN2) nu3;
            if (c7898tN2 == null) {
                f = null;
            } else {
                if (c7898tN2.h == 5 || !AbstractC8011tn2.n(AbstractC5868ln2.s0(c7898tN2.f).toString(), AbstractC5868ln2.s0(c7898tN2B.f).toString())) {
                    c7898tN2 = null;
                }
                if (c7898tN2 != null) {
                    f = new Float(c7898tN2.c);
                } else {
                    f = null;
                }
            }
            if (f != null) {
                arrayList2.add(f);
            }
        }
        File file2 = AbstractC3806e6.a;
        int size = arrayList2.size();
        if (!arrayList2.isEmpty()) {
            List listJ0 = AbstractC6552oM.j0(arrayList2);
            f2 = (Float) listJ0.get(AbstractC9316yf3.i((int) Math.ceil((AbstractC9316yf3.h(0.1f, 0.0f, 1.0f) * listJ0.size()) - 1.0E-4f), 1, listJ0.size()) - 1);
        }
        AbstractC3806e6.c("GUARD selftest windows n=" + size + " p10=" + (f2 != null ? String.format("%.2f", Arrays.copyOf(new Object[]{new Float(f2.floatValue())}, 1)) : "-"));
        return new C0263Cn0(c7898tN2B, length, null, null, arrayList2);
    }
}
