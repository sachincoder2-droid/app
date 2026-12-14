package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;
import androidx.compose.foundation.layout.d;
import androidx.compose.material3.a;
import com.getmaya.android.R;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7530s1 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;
    public final /* synthetic */ Object V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7530s1(int i, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, Object obj, Object obj2, Object obj3) {
        super(3);
        this.P = i;
        this.S = obj;
        this.V = obj2;
        this.W = interfaceC6123mk1;
        this.Q = interfaceC6123mk2;
        this.R = obj3;
        this.T = interfaceC6123mk3;
        this.U = interfaceC6123mk4;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:48:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:51:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:53:0x0365  */
    /* JADX WARN: Code duplicated, block: B:55:0x036c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0374  */
    /* JADX WARN: Code duplicated, block: B:62:0x0394  */
    /* JADX WARN: Code duplicated, block: B:68:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:70:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:73:0x03db  */
    /* JADX WARN: Code duplicated, block: B:78:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:81:0x0487  */
    /* JADX WARN: Code duplicated, block: B:85:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:89:0x0511  */
    /* JADX WARN: Code duplicated, block: B:91:0x0517  */
    /* JADX WARN: Code duplicated, block: B:93:0x0523  */
    /* JADX WARN: Code duplicated, block: B:95:0x0527  */
    private final Object c(Object obj, Object obj2, Object obj3) {
        InterfaceC6123mk1 interfaceC6123mk1;
        MP mp;
        MP mp2;
        ZA2 za2;
        long j;
        MP mp3;
        String strValueOf;
        String str;
        ZA2 za3;
        C3118bX1 c3118bX1B;
        int i;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        MP mp4;
        MM mmA;
        int i2;
        AB1 ab1N2;
        InterfaceC3170bi1 interfaceC3170bi1C2;
        InterfaceC6123mk1 interfaceC6123mk2;
        Object objQ;
        boolean zG;
        Object objQ2;
        Object obj4 = this.S;
        Object obj5 = this.U;
        Object obj6 = this.T;
        Object obj7 = this.Q;
        int i3 = 5;
        Object obj8 = this.W;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_chess_new_title, c7639sQ), null, false, true, AbstractC0143Bj0.l, null, c7639sQ, 27648, 38);
            AbstractC7956tb3.g(AbstractC5952m63.i(R.string.toolsui_chess_colour, c7639sQ), null, 0L, c7639sQ, 0);
            c7639sQ.b0(587156860);
            List listI = AbstractC6820pM.i(Integer.valueOf(R.string.toolsui_chess_colour_white), Integer.valueOf(R.string.toolsui_chess_colour_black), Integer.valueOf(R.string.toolsui_chess_colour_random));
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listI, 10));
            Iterator it = listI.iterator();
            while (it.hasNext()) {
                arrayList.add(new C7477ro0(AbstractC5952m63.i(((Number) it.next()).intValue(), c7639sQ), null));
            }
            c7639sQ.r(false);
            C8322uy1 c8322uy1 = (C8322uy1) obj8;
            int iH = c8322uy1.h();
            c7639sQ.b0(587160039);
            Object objQ3 = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ3 == c6536oI) {
                objQ3 = new C0030Ah(i3, c8322uy1);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            AbstractC7956tb3.c(arrayList, iH, (InterfaceC0139Bi0) objQ3, null, null, c7639sQ, 392, 24);
            AbstractC7956tb3.g(AbstractC5952m63.i(R.string.toolsui_chess_level, c7639sQ), null, 0L, c7639sQ, 0);
            c7639sQ.b0(587171879);
            Object objQ4 = c7639sQ.Q();
            InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) obj7;
            if (objQ4 == c6536oI) {
                objQ4 = new MB(interfaceC6123mk3, 19);
                c7639sQ.l0(objQ4);
            }
            InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ4;
            c7639sQ.r(false);
            C4264fo0 c4264fo0 = ((Boolean) interfaceC6123mk3.getValue()).booleanValue() ? AbstractC4532go0.o : AbstractC4532go0.p;
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1H = d.h(c2527Yh1, AbstractC0039Aj0.f1, 0.0f, 2);
            Boolean bool = (Boolean) interfaceC6123mk3.getValue();
            bool.getClass();
            float f = 18;
            float f2 = 6;
            Bb3.e(interfaceC0035Ai0, c4264fo0, interfaceC3170bi1H, false, false, bool, null, new C2175Ux1(f, f2, f, f2), ZF2.m(-295029613, c7639sQ, new C3410cd((C9471zF) this.R, 5)), c7639sQ, 113271174, 72);
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) obj6;
            float fFloatValue = ((Number) interfaceC6123mk4.getValue()).floatValue();
            C7875tI c7875tI = new C7875tI(200.0f, 2000.0f);
            C0637Gc2 c0637Gc2 = C0637Gc2.a;
            long j2 = C0247Cj0.q;
            C0117Bc2 c0117Bc2C = C0637Gc2.c(j2, j2, C0247Cj0.r, C0247Cj0.c, C0247Cj0.h, c7639sQ, 992);
            InterfaceC3170bi1 interfaceC3170bi1A = O93.a(c2527Yh1, ((Boolean) interfaceC6123mk3.getValue()).booleanValue() ? 0.5f : 1.0f);
            c7639sQ.b0(587190322);
            Object objQ5 = c7639sQ.Q();
            if (objQ5 == c6536oI) {
                interfaceC6123mk1 = interfaceC6123mk3;
                objQ5 = new C6201n3(interfaceC6123mk4, interfaceC6123mk1, 3);
                c7639sQ.l0(objQ5);
            } else {
                interfaceC6123mk1 = interfaceC6123mk3;
            }
            c7639sQ.r(false);
            InterfaceC6123mk1 interfaceC6123mk5 = interfaceC6123mk1;
            AbstractC1364Nc2.a(fFloatValue, (InterfaceC0139Bi0) objQ5, interfaceC3170bi1A, false, c7875tI, 17, null, c0117Bc2C, null, c7639sQ, 196656, 328);
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            C1309Mp c1309Mp = C8289uq0.Y;
            Ki3 ki3 = AbstractC8255ui.a;
            C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ, 48);
            int i4 = c7639sQ.P;
            AB1 ab1N3 = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD1 = C4962iQ.b;
            boolean z = c7639sQ.a instanceof InterfaceC5041ii;
            if (!z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD1);
            } else {
                c7639sQ.o0();
            }
            MP mp5 = C4962iQ.f;
            Ve3.g(c7639sQ, mp5, c3118bX1B2);
            MP mp6 = C4962iQ.e;
            Ve3.g(c7639sQ, mp6, ab1N3);
            MP mp7 = C4962iQ.g;
            if (c7639sQ.O) {
                mp = mp5;
            } else {
                mp = mp5;
                if (!AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i4))) {
                }
                mp2 = C4962iQ.d;
                Ve3.g(c7639sQ, mp2, interfaceC3170bi1C3);
                za2 = AbstractC0143Bj0.M;
                j = C0247Cj0.j;
                mp3 = mp;
                DA2.b("200", null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, 0, 1572864, 65530);
                if (((Boolean) interfaceC6123mk5.getValue()).booleanValue()) {
                    strValueOf = "";
                } else {
                    List list = O60.k;
                    strValueOf = String.valueOf(F63.d((int) ((Number) interfaceC6123mk4.getValue()).floatValue()));
                }
                str = strValueOf;
                za3 = AbstractC0143Bj0.t;
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                DA2.b(str, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j2, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, za3, c7639sQ, 0, 1572864, 65016);
                DA2.b("2000", null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, 0, 1572864, 65530);
                c7639sQ.r(true);
                InterfaceC3170bi1 interfaceC3170bi1D2 = d.d(c2527Yh1, 1.0f);
                c3118bX1B = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ, 48);
                i = c7639sQ.P;
                ab1N = c7639sQ.n();
                interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D2);
                if (z) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c4643hD0 = c4643hD1;
                    c7639sQ.m(c4643hD0);
                } else {
                    c4643hD0 = c4643hD1;
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp3, c3118bX1B);
                Ve3.g(c7639sQ, mp6, ab1N);
                if (c7639sQ.O && AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                    mp4 = mp7;
                } else {
                    mp4 = mp7;
                    AbstractC6494o8.n(i, c7639sQ, i, mp4);
                }
                Ve3.g(c7639sQ, mp2, interfaceC3170bi1C);
                if (1.0f > 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                LayoutWeightElement layoutWeightElement = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
                mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                i2 = c7639sQ.P;
                ab1N2 = c7639sQ.n();
                interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement);
                if (z) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ.f0();
                if (c7639sQ.O) {
                    c7639sQ.m(c4643hD0);
                } else {
                    c7639sQ.o0();
                }
                Ve3.g(c7639sQ, mp3, mmA);
                Ve3.g(c7639sQ, mp6, ab1N2);
                if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                    AbstractC6494o8.n(i2, c7639sQ, i2, mp4);
                }
                Ve3.g(c7639sQ, mp2, interfaceC3170bi1C2);
                DA2.b(AbstractC5952m63.i(R.string.toolsui_chess_coach, c7639sQ), null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.Z, c7639sQ, 0, 1572864, 65530);
                DA2.b(AbstractC5952m63.i(R.string.toolsui_chess_coach_hint, c7639sQ), null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, 0, 1572864, 65530);
                c7639sQ.r(true);
                AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 10));
                interfaceC6123mk2 = (InterfaceC6123mk1) obj5;
                boolean zBooleanValue = ((Boolean) interfaceC6123mk2.getValue()).booleanValue();
                c7639sQ.b0(-221204411);
                objQ = c7639sQ.Q();
                if (objQ == c6536oI) {
                    objQ = new C7540s3(interfaceC6123mk2, 18);
                    c7639sQ.l0(objQ);
                }
                c7639sQ.r(false);
                a.a(zBooleanValue, (InterfaceC0139Bi0) objQ, null, null, false, AbstractC9564zb3.i(c7639sQ), null, c7639sQ, 48, 92);
                c7639sQ.r(true);
                String strI = AbstractC5952m63.i(R.string.toolsui_chess_start, c7639sQ);
                c7639sQ.b0(587244275);
                zG = c7639sQ.g((InterfaceC0763Hi0) obj4);
                objQ2 = c7639sQ.Q();
                if (zG || objQ2 == c6536oI) {
                    objQ2 = new C2397Xb((InterfaceC0763Hi0) obj4, (C8322uy1) obj8, (InterfaceC6123mk1) obj7, (InterfaceC6123mk1) obj6, (InterfaceC6123mk1) obj5, 3);
                    c7639sQ.l0(objQ2);
                }
                c7639sQ.r(false);
                AbstractC7956tb3.q(strI, (InterfaceC0035Ai0) objQ2, null, null, false, c7639sQ, 0, 28);
                AbstractC7956tb3.r(AbstractC5952m63.i(R.string.toolsui_chess_cancel, c7639sQ), (InterfaceC0035Ai0) this.V, null, null, null, false, c7639sQ, 0, 60);
            }
            AbstractC6494o8.n(i4, c7639sQ, i4, mp7);
            mp2 = C4962iQ.d;
            Ve3.g(c7639sQ, mp2, interfaceC3170bi1C3);
            za2 = AbstractC0143Bj0.M;
            j = C0247Cj0.j;
            mp3 = mp;
            DA2.b("200", null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, 0, 1572864, 65530);
            if (((Boolean) interfaceC6123mk5.getValue()).booleanValue()) {
                strValueOf = "";
            } else {
                List list2 = O60.k;
                strValueOf = String.valueOf(F63.d((int) ((Number) interfaceC6123mk4.getValue()).floatValue()));
            }
            str = strValueOf;
            za3 = AbstractC0143Bj0.t;
            if (1.0f > 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            DA2.b(str, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), j2, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, za3, c7639sQ, 0, 1572864, 65016);
            DA2.b("2000", null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, 0, 1572864, 65530);
            c7639sQ.r(true);
            InterfaceC3170bi1 interfaceC3170bi1D3 = d.d(c2527Yh1, 1.0f);
            c3118bX1B = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ, 48);
            i = c7639sQ.P;
            ab1N = c7639sQ.n();
            interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1D3);
            if (z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c4643hD0 = c4643hD1;
                c7639sQ.m(c4643hD0);
            } else {
                c4643hD0 = c4643hD1;
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp3, c3118bX1B);
            Ve3.g(c7639sQ, mp6, ab1N);
            if (c7639sQ.O) {
                mp4 = mp7;
                AbstractC6494o8.n(i, c7639sQ, i, mp4);
            } else {
                mp4 = mp7;
                AbstractC6494o8.n(i, c7639sQ, i, mp4);
            }
            Ve3.g(c7639sQ, mp2, interfaceC3170bi1C);
            if (1.0f > 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            LayoutWeightElement layoutWeightElement2 = new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true);
            mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
            i2 = c7639sQ.P;
            ab1N2 = c7639sQ.n();
            interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, layoutWeightElement2);
            if (z) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, mp3, mmA);
            Ve3.g(c7639sQ, mp6, ab1N2);
            if (c7639sQ.O) {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp4);
            } else {
                AbstractC6494o8.n(i2, c7639sQ, i2, mp4);
            }
            Ve3.g(c7639sQ, mp2, interfaceC3170bi1C2);
            DA2.b(AbstractC5952m63.i(R.string.toolsui_chess_coach, c7639sQ), null, C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.Z, c7639sQ, 0, 1572864, 65530);
            DA2.b(AbstractC5952m63.i(R.string.toolsui_chess_coach_hint, c7639sQ), null, j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ, 0, 1572864, 65530);
            c7639sQ.r(true);
            AbstractC4857i13.a(c7639sQ, d.p(c2527Yh1, 10));
            interfaceC6123mk2 = (InterfaceC6123mk1) obj5;
            boolean zBooleanValue2 = ((Boolean) interfaceC6123mk2.getValue()).booleanValue();
            c7639sQ.b0(-221204411);
            objQ = c7639sQ.Q();
            if (objQ == c6536oI) {
                objQ = new C7540s3(interfaceC6123mk2, 18);
                c7639sQ.l0(objQ);
            }
            c7639sQ.r(false);
            a.a(zBooleanValue2, (InterfaceC0139Bi0) objQ, null, null, false, AbstractC9564zb3.i(c7639sQ), null, c7639sQ, 48, 92);
            c7639sQ.r(true);
            String strI2 = AbstractC5952m63.i(R.string.toolsui_chess_start, c7639sQ);
            c7639sQ.b0(587244275);
            zG = c7639sQ.g((InterfaceC0763Hi0) obj4);
            objQ2 = c7639sQ.Q();
            if (zG) {
                objQ2 = new C2397Xb((InterfaceC0763Hi0) obj4, (C8322uy1) obj8, (InterfaceC6123mk1) obj7, (InterfaceC6123mk1) obj6, (InterfaceC6123mk1) obj5, 3);
                c7639sQ.l0(objQ2);
            } else {
                objQ2 = new C2397Xb((InterfaceC0763Hi0) obj4, (C8322uy1) obj8, (InterfaceC6123mk1) obj7, (InterfaceC6123mk1) obj6, (InterfaceC6123mk1) obj5, 3);
                c7639sQ.l0(objQ2);
            }
            c7639sQ.r(false);
            AbstractC7956tb3.q(strI2, (InterfaceC0035Ai0) objQ2, null, null, false, c7639sQ, 0, 28);
            AbstractC7956tb3.r(AbstractC5952m63.i(R.string.toolsui_chess_cancel, c7639sQ), (InterfaceC0035Ai0) this.V, null, null, null, false, c7639sQ, 0, 60);
        }
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:43:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:45:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:46:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:49:0x033b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0342  */
    /* JADX WARN: Code duplicated, block: B:52:0x0346  */
    /* JADX WARN: Code duplicated, block: B:57:0x0367  */
    /* JADX WARN: Code duplicated, block: B:60:0x038f  */
    /* JADX WARN: Code duplicated, block: B:62:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:63:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:66:0x040e  */
    /* JADX WARN: Code duplicated, block: B:68:0x041a  */
    /* JADX WARN: Code duplicated, block: B:71:0x045d  */
    /* JADX WARN: Code duplicated, block: B:73:0x047d  */
    /* JADX WARN: Code duplicated, block: B:82:0x049c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0490 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v24 */
    private final Object e(Object obj, Object obj2, Object obj3) throws Throwable {
        C7639sQ c7639sQ;
        float f;
        int i;
        boolean z;
        ?? r4;
        Throwable th;
        C1404Nm2 c1404Nm2;
        int iIntValue;
        C2527Yh1 c2527Yh1;
        boolean z2;
        C3118bX1 c3118bX1B;
        int i2;
        AB1 ab1N;
        InterfaceC3170bi1 interfaceC3170bi1C;
        C4643hD0 c4643hD0;
        MP mp;
        String str;
        ZA2 za2B0;
        C4506gi c4506gi;
        long j;
        String strG;
        long j2;
        C2527Yh1 c2527Yh2;
        C7639sQ c7639sQ2 = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
            c7639sQ2.V();
        } else {
            String strJ = AbstractC5952m63.j(R.string.settings_safety_ffeat_gallery_intro, new Object[]{"1500"}, c7639sQ2);
            ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
            C4506gi c4506gi2 = C4506gi.a;
            c4506gi2.a();
            DA2.b(strJ, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ2, 0, 0, 65530);
            C2527Yh1 c2527Yh3 = C2527Yh1.b;
            float f2 = 10;
            AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh3, f2));
            boolean zBooleanValue = ((Boolean) ((InterfaceC6123mk1) this.Q).getValue()).booleanValue();
            InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.T;
            if (zBooleanValue) {
                c7639sQ = c7639sQ2;
                f = f2;
                InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) this.V;
                if (((InterfaceC4780hj0) interfaceC2232Vl2.getValue()) instanceof C4512gj0) {
                    c7639sQ.b0(-474704117);
                    C4512gj0 c4512gj0 = (C4512gj0) ((InterfaceC4780hj0) interfaceC2232Vl2.getValue());
                    String strJ2 = AbstractC5952m63.j(R.string.settings_safety_ffeat_gallery_checking, new Object[]{String.valueOf(c4512gj0.a), String.valueOf(c4512gj0.b)}, c7639sQ);
                    ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    c4506gi2.a();
                    DA2.b(strJ2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ, 0, 0, 65530);
                    c2527Yh3 = c2527Yh3;
                    AbstractC4857i13.a(c7639sQ, d.f(c2527Yh3, 4));
                    c7639sQ.b0(-985132547);
                    boolean zG = c7639sQ.g(c4512gj0);
                    Object objQ = c7639sQ.Q();
                    if (zG || objQ == C6300nQ.a) {
                        z = false;
                        objQ = new C3931ea0(c4512gj0, 0);
                        c7639sQ.l0(objQ);
                    } else {
                        z = false;
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ;
                    c7639sQ.r(z);
                    InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh3, 1.0f);
                    c4506gi2.a();
                    AbstractC3341cM1.b(interfaceC0035Ai0, interfaceC3170bi1D, C4506gi.c().k, 0L, 0, 0.0f, null, c7639sQ, 48, 120);
                    AbstractC6905pf3.c(BQ.p0, null, false, null, null, null, null, null, null, AbstractC8703wO.d, c7639sQ, 805306374, 510);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(-473962845);
                    C8322uy1 c8322uy1 = (C8322uy1) this.W;
                    boolean z3 = c8322uy1.h() > 0 && (((List) interfaceC6123mk1.getValue()).isEmpty() ^ true);
                    C2175Ux1 c2175Ux1 = AbstractC0186Bu.a;
                    c4506gi2.a();
                    C0082Au c0082AuA = AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ, 14);
                    IH.c(new E0((Context) this.S, 21), d.d(c2527Yh3, 1.0f), z3, RW1.b(14), c0082AuA, null, null, null, null, ZF2.m(1910120310, c7639sQ, new C7982th(2, c8322uy1)), c7639sQ, 805306416, 480);
                    InterfaceC4780hj0 interfaceC4780hj0 = (InterfaceC4780hj0) interfaceC2232Vl2.getValue();
                    C3976ej0 c3976ej0 = interfaceC4780hj0 instanceof C3976ej0 ? (C3976ej0) interfaceC4780hj0 : null;
                    if (c3976ej0 != null) {
                        String strI = AbstractC5952m63.i(AbstractC6885pb3.o(c3976ej0.a), c7639sQ);
                        ZA2 za2B3 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        c4506gi2.a();
                        DA2.b(strI, null, C4506gi.c().o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B3, c7639sQ, 0, 0, 65530);
                    }
                    i = 0;
                    c7639sQ.r(false);
                }
                r4 = 1;
                if (!((List) interfaceC6123mk1.getValue()).isEmpty()) {
                    th = null;
                    AbstractC2904ai3.f(null, c7639sQ, i);
                    for (C5911ly1 c5911ly1 : (List) interfaceC6123mk1.getValue()) {
                        c1404Nm2 = (C1404Nm2) c5911ly1.O;
                        iIntValue = ((Number) c5911ly1.P).intValue();
                        c2527Yh1 = c2527Yh3;
                        InterfaceC3170bi1 interfaceC3170bi1A = AbstractC7183qh3.a(d.d(c2527Yh1, 1.0f), RW1.b(f));
                        if (iIntValue > 0) {
                            z2 = r4;
                        } else {
                            z2 = 0;
                        }
                        InterfaceC3170bi1 interfaceC3170bi1O = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.e(interfaceC3170bi1A, z2, null, null, new D1(28, (InterfaceC0139Bi0) this.R, c1404Nm2), 6), 0.0f, 8, r4);
                        c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                        i2 = c7639sQ.P;
                        ab1N = c7639sQ.n();
                        interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O);
                        InterfaceC5228jQ.g.getClass();
                        c4643hD0 = C4962iQ.b;
                        if (c7639sQ.a instanceof InterfaceC5041ii) {
                            Throwable th2 = th;
                            AbstractC2904ai3.m();
                            throw th2;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
                        Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                        mp = C4962iQ.g;
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                            AbstractC6494o8.n(i2, c7639sQ, i2, mp);
                        }
                        Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                        str = c1404Nm2.b;
                        za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                        c4506gi = C4506gi.a;
                        c4506gi.a();
                        j = C4506gi.c().p;
                        if (1.0f > 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        Throwable th3 = th;
                        DA2.b(str, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), r4), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65528);
                        if (iIntValue > 0) {
                            c7639sQ.b0(-1866955656);
                            strG = AbstractC5952m63.h(R.plurals.settings_safety_ffeat_gallery_count, iIntValue, new Object[]{String.valueOf(iIntValue)}, c7639sQ);
                            c7639sQ.r(false);
                        } else {
                            strG = AbstractC7896tN0.g(c7639sQ, -1866952029, R.string.settings_safety_ffeat_gallery_none_yet, c7639sQ, false);
                        }
                        ZA2 za2B4 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        if (iIntValue > 0) {
                            c4506gi.a();
                            j2 = C4506gi.c().k;
                        } else {
                            c4506gi.a();
                            j2 = C4506gi.c().q;
                        }
                        DA2.b(strG, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B4, c7639sQ, 0, 0, 65530);
                        c7639sQ.b0(-1866940856);
                        if (iIntValue > 0) {
                            C6986pz0 c6986pz0T = AbstractC6726p03.t();
                            c4506gi.a();
                            c2527Yh2 = c2527Yh1;
                            AbstractC3760dw0.a(c6986pz0T, null, d.l(c2527Yh2, 16), C4506gi.c().k, c7639sQ, 432, 0);
                        } else {
                            c2527Yh2 = c2527Yh1;
                        }
                        c7639sQ.r(false);
                        c7639sQ.r(true);
                        r4 = 1;
                        c2527Yh3 = c2527Yh2;
                        th = th3;
                    }
                }
            } else {
                c7639sQ2.b0(-475073978);
                C2175Ux1 c2175Ux2 = AbstractC0186Bu.a;
                c4506gi2.a();
                c7639sQ = c7639sQ2;
                f = f2;
                IH.c(new C8518vh((BU0) this.U, 12), d.d(c2527Yh3, 1.0f), false, null, AbstractC0186Bu.a(C4506gi.c().k, 0L, 0L, 0L, c7639sQ2, 14), null, null, null, null, AbstractC8703wO.c, c7639sQ2, 805306416, 492);
                c7639sQ.r(false);
            }
            c2527Yh3 = c2527Yh3;
            i = 0;
            r4 = 1;
            if (!((List) interfaceC6123mk1.getValue()).isEmpty()) {
                th = null;
                AbstractC2904ai3.f(null, c7639sQ, i);
                while (r27.hasNext()) {
                    c1404Nm2 = (C1404Nm2) c5911ly1.O;
                    iIntValue = ((Number) c5911ly1.P).intValue();
                    c2527Yh1 = c2527Yh3;
                    InterfaceC3170bi1 interfaceC3170bi1A2 = AbstractC7183qh3.a(d.d(c2527Yh1, 1.0f), RW1.b(f));
                    if (iIntValue > 0) {
                        z2 = r4;
                    } else {
                        z2 = 0;
                    }
                    InterfaceC3170bi1 interfaceC3170bi1O2 = androidx.compose.foundation.layout.a.o(androidx.compose.foundation.a.e(interfaceC3170bi1A2, z2, null, null, new D1(28, (InterfaceC0139Bi0) this.R, c1404Nm2), 6), 0.0f, 8, r4);
                    c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                    i2 = c7639sQ.P;
                    ab1N = c7639sQ.n();
                    interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1O2);
                    InterfaceC5228jQ.g.getClass();
                    c4643hD0 = C4962iQ.b;
                    if (c7639sQ.a instanceof InterfaceC5041ii) {
                        Throwable th4 = th;
                        AbstractC2904ai3.m();
                        throw th4;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
                    Ve3.g(c7639sQ, C4962iQ.e, ab1N);
                    mp = C4962iQ.g;
                    if (c7639sQ.O) {
                        AbstractC6494o8.n(i2, c7639sQ, i2, mp);
                    } else {
                        AbstractC6494o8.n(i2, c7639sQ, i2, mp);
                    }
                    Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
                    str = c1404Nm2.b;
                    za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                    c4506gi = C4506gi.a;
                    c4506gi.a();
                    j = C4506gi.c().p;
                    if (1.0f > 0.0d) {
                        throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                    }
                    Throwable th5 = th;
                    DA2.b(str, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), r4), j, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65528);
                    if (iIntValue > 0) {
                        c7639sQ.b0(-1866955656);
                        strG = AbstractC5952m63.h(R.plurals.settings_safety_ffeat_gallery_count, iIntValue, new Object[]{String.valueOf(iIntValue)}, c7639sQ);
                        c7639sQ.r(false);
                    } else {
                        strG = AbstractC7896tN0.g(c7639sQ, -1866952029, R.string.settings_safety_ffeat_gallery_none_yet, c7639sQ, false);
                    }
                    ZA2 za2B5 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                    if (iIntValue > 0) {
                        c4506gi.a();
                        j2 = C4506gi.c().k;
                    } else {
                        c4506gi.a();
                        j2 = C4506gi.c().q;
                    }
                    DA2.b(strG, null, j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B5, c7639sQ, 0, 0, 65530);
                    c7639sQ.b0(-1866940856);
                    if (iIntValue > 0) {
                        C6986pz0 c6986pz0T2 = AbstractC6726p03.t();
                        c4506gi.a();
                        c2527Yh2 = c2527Yh1;
                        AbstractC3760dw0.a(c6986pz0T2, null, d.l(c2527Yh2, 16), C4506gi.c().k, c7639sQ, 432, 0);
                    } else {
                        c2527Yh2 = c2527Yh1;
                    }
                    c7639sQ.r(false);
                    c7639sQ.r(true);
                    r4 = 1;
                    c2527Yh3 = c2527Yh2;
                    th = th5;
                }
            }
        }
        return UG2.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        C4643hD0 c4643hD0;
        C7639sQ c7639sQ;
        boolean z;
        InterfaceC0035Ai0 interfaceC0035Ai0;
        c cVar = (c) obj;
        C7639sQ c7639sQ2 = (C7639sQ) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= c7639sQ2.g(cVar) ? 4 : 2;
        }
        if ((iIntValue & 91) == 18 && c7639sQ2.F()) {
            c7639sQ2.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            FillElement fillElement = d.c;
            AbstractC6106mg3.a(fillElement, C3461co0.m0, c7639sQ2, 54);
            float fB = cVar.b();
            float f = 24;
            Db3.c((C4804hp0) this.S, C0247Cj0.i0, true, androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.a.q(c2527Yh1, f, 0.0f, 0.0f, 0.0f, 14), 0.0f, 0.13033175f * fB, 1), c7639sQ2, 384);
            Db3.b(androidx.compose.foundation.layout.a.k(d.d(c2527Yh1, 1.0f), 0.0f, 0.41469195f * fB, 1), c7639sQ2, 0);
            long j = C0247Cj0.j0;
            C1413Np c1413Np = C8289uq0.Q;
            b bVar = b.a;
            Db3.c((C4804hp0) this.Q, j, false, androidx.compose.foundation.layout.a.k(androidx.compose.foundation.layout.a.q(bVar.b(c2527Yh1, c1413Np), 0.0f, 0.0f, f, 0.0f, 11), 0.0f, 0.6635071f * fB, 1), c7639sQ2, 384);
            WeakHashMap weakHashMap = C7930tV2.v;
            InterfaceC3170bi1 interfaceC3170bi1A = AbstractC8198uV2.a(fillElement, UF0.o(c7639sQ2).k);
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i = c7639sQ2.P;
            AB1 ab1N = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1A);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD1 = C4962iQ.b;
            boolean z2 = c7639sQ2.a instanceof InterfaceC5041ii;
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ2.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD1);
            } else {
                c7639sQ2.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ2, mp, interfaceC2611Zc1E);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ2, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ2, i, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C);
            float f2 = 16;
            InterfaceC3170bi1 interfaceC3170bi1Q = androidx.compose.foundation.layout.a.q(d.d(c2527Yh1, 1.0f), f2, 18, f2, 0.0f, 8);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ2, 48);
            int i2 = c7639sQ2.P;
            AB1 ab1N2 = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1Q);
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ2.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD1);
            } else {
                c7639sQ2.o0();
            }
            Ve3.g(c7639sQ2, mp, c3118bX1B);
            Ve3.g(c7639sQ2, mp2, ab1N2);
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ2, i2, mp3);
            }
            Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C2);
            String strI = AbstractC5952m63.i(R.string.toolsui_gz_vs_found, c7639sQ2);
            ZA2 za2 = AbstractC0143Bj0.v;
            long j2 = C0247Cj0.n;
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            DA2.b(strI, AbstractC5673l42.b(new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), false, C3461co0.n0), j2, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2, c7639sQ2, 0, 1572864, 65528);
            DA2.b((String) this.T, androidx.compose.foundation.layout.a.n(androidx.compose.foundation.a.b(c2527Yh1, C0247Cj0.h0, RW1.b(AbstractC0039Aj0.C0)), 10, 5), C0247Cj0.i, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC0143Bj0.w, c7639sQ2, 0, 1572864, 65528);
            c7639sQ2.r(true);
            float f3 = 28;
            InterfaceC3170bi1 interfaceC3170bi1B = AbstractC5673l42.b(androidx.compose.foundation.layout.a.q(bVar.b(c2527Yh1, C8289uq0.V), f2, 0.0f, f2, f3, 2), true, C3461co0.o0);
            float f4 = 6;
            MM mmA = KM.a(AbstractC8255ui.g(f4), C8289uq0.b0, c7639sQ2, 54);
            int i3 = c7639sQ2.P;
            AB1 ab1N3 = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1B);
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ2.f0();
            if (c7639sQ2.O) {
                c4643hD0 = c4643hD1;
                c7639sQ2.m(c4643hD0);
            } else {
                c4643hD0 = c4643hD1;
                c7639sQ2.o0();
            }
            Ve3.g(c7639sQ2, mp, mmA);
            Ve3.g(c7639sQ2, mp2, ab1N3);
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ2, i3, mp3);
            }
            Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C3);
            C4643hD0 c4643hD2 = c4643hD0;
            DA2.b((String) this.U, null, C0247Cj0.k0, 0L, null, null, null, 0L, null, new C9131xz2(3), 0L, 0, false, 0, 0, null, AbstractC0143Bj0.E, c7639sQ2, 0, 1572864, 65018);
            String str = (String) this.V;
            if (str != null) {
                c7639sQ2.b0(916254525);
                InterfaceC3170bi1 interfaceC3170bi1L = d.l(c2527Yh1, AbstractC0039Aj0.A0);
                QW1 qw1 = RW1.a;
                InterfaceC3170bi1 interfaceC3170bi1B2 = androidx.compose.foundation.a.b(Bb3.j(AbstractC0039Aj0.B0, C0247Cj0.o, interfaceC3170bi1L, qw1), j2, qw1);
                InterfaceC2611Zc1 interfaceC2611Zc1E2 = AbstractC1837Rr.e(C8289uq0.S, false);
                int i4 = c7639sQ2.P;
                AB1 ab1N4 = c7639sQ2.n();
                InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ2, interfaceC3170bi1B2);
                if (!z2) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ2.f0();
                if (c7639sQ2.O) {
                    c7639sQ2.m(c4643hD2);
                } else {
                    c7639sQ2.o0();
                }
                Ve3.g(c7639sQ2, mp, interfaceC2611Zc1E2);
                Ve3.g(c7639sQ2, mp2, ab1N4);
                if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ2, i4, mp3);
                }
                Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C4);
                DA2.b(str, null, C0247Cj0.p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, AbstractC9564zb3.h(AbstractC0143Bj0.e, c7639sQ2), c7639sQ2, 0, 0, 65530);
                c7639sQ = c7639sQ2;
                z = true;
                c7639sQ.r(true);
                c7639sQ.r(false);
            } else {
                c7639sQ = c7639sQ2;
                z = true;
                String str2 = (String) this.R;
                if (str2 == null || (interfaceC0035Ai0 = (InterfaceC0035Ai0) this.W) == null) {
                    c7639sQ.b0(917036097);
                    c7639sQ.r(false);
                } else {
                    c7639sQ.b0(916773744);
                    Bb3.f(str2, interfaceC0035Ai0, AbstractC4532go0.a, d.h(c2527Yh1, AbstractC0039Aj0.m0, 0.0f, 2), false, false, new C2175Ux1(f3, f4, f3, f4), c7639sQ, 1576320, 48);
                    c7639sQ.r(false);
                }
            }
            c7639sQ.r(z);
            c7639sQ.r(z);
        }
        return UG2.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ;
        boolean z;
        C7639sQ c7639sQ2 = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
            c7639sQ2.V();
        } else {
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
            int i = c7639sQ2.P;
            AB1 ab1N = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            boolean z2 = c7639sQ2.a instanceof InterfaceC5041ii;
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ2.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ2.o0();
            }
            MP mp = C4962iQ.f;
            Ve3.g(c7639sQ2, mp, interfaceC2611Zc1E);
            MP mp2 = C4962iQ.e;
            Ve3.g(c7639sQ2, mp2, ab1N);
            MP mp3 = C4962iQ.g;
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ2, i, mp3);
            }
            MP mp4 = C4962iQ.d;
            Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C);
            b bVar = b.a;
            c7639sQ2.b0(-1587544763);
            InterfaceC0659Gi0 interfaceC0659Gi0 = (InterfaceC0659Gi0) this.S;
            if (interfaceC0659Gi0 != null) {
                interfaceC0659Gi0.i(bVar, c7639sQ2, 6);
            }
            c7639sQ2.r(false);
            MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ2, 0);
            int i2 = c7639sQ2.P;
            AB1 ab1N2 = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ2.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ2.o0();
            }
            Ve3.g(c7639sQ2, mp, mmA);
            Ve3.g(c7639sQ2, mp2, ab1N2);
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ2, i2, mp3);
            }
            Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C2);
            C1309Mp c1309Mp = C8289uq0.Y;
            Ki3 ki3 = AbstractC8255ui.a;
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ2, 48);
            int i3 = c7639sQ2.P;
            AB1 ab1N3 = c7639sQ2.n();
            InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
            if (!z2) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ2.f0();
            if (c7639sQ2.O) {
                c7639sQ2.m(c4643hD0);
            } else {
                c7639sQ2.o0();
            }
            Ve3.g(c7639sQ2, mp, c3118bX1B);
            Ve3.g(c7639sQ2, mp2, ab1N3);
            if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i3))) {
                AbstractC6494o8.n(i3, c7639sQ2, i3, mp3);
            }
            Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C3);
            C4506gi c4506gi = C4506gi.a;
            c4506gi.a();
            AbstractC3760dw0.a((C6986pz0) this.V, null, d.l(c2527Yh1, 12), C4506gi.c().q, c7639sQ2, 432, 0);
            float f = AbstractC7156qc1.a;
            AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh1, f));
            ZA2 za2R = C6536oI.R();
            c4506gi.a();
            DA2.b((String) this.R, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2R, c7639sQ2, 0, 3120, 55290);
            c7639sQ2.r(true);
            float f2 = AbstractC7156qc1.b;
            AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f2));
            ZA2 za2N = C6536oI.N();
            c4506gi.a();
            DA2.b((String) this.Q, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2N, c7639sQ2, 0, 3120, 55290);
            ZA2 za2R2 = C6536oI.R();
            c4506gi.a();
            DA2.b((String) this.T, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, za2R2, c7639sQ2, 0, 3120, 55290);
            c7639sQ2.b0(-274558207);
            String str = (String) this.U;
            if (str != null) {
                AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh1, f2));
                C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(ki3, c1309Mp, c7639sQ2, 48);
                int i4 = c7639sQ2.P;
                AB1 ab1N4 = c7639sQ2.n();
                InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ2, c2527Yh1);
                if (!z2) {
                    AbstractC2904ai3.m();
                    throw null;
                }
                c7639sQ2.f0();
                if (c7639sQ2.O) {
                    c7639sQ2.m(c4643hD0);
                } else {
                    c7639sQ2.o0();
                }
                Ve3.g(c7639sQ2, mp, c3118bX1B2);
                Ve3.g(c7639sQ2, mp2, ab1N4);
                if (c7639sQ2.O || !AbstractC2894ag3.b(c7639sQ2.Q(), Integer.valueOf(i4))) {
                    AbstractC6494o8.n(i4, c7639sQ2, i4, mp3);
                }
                Ve3.g(c7639sQ2, mp4, interfaceC3170bi1C4);
                c7639sQ2.b0(2053567278);
                C6986pz0 c6986pz0 = (C6986pz0) this.W;
                if (c6986pz0 != null) {
                    c4506gi.a();
                    AbstractC3760dw0.a(c6986pz0, null, d.l(c2527Yh1, 11), C4506gi.c().r, c7639sQ2, 432, 0);
                    AbstractC4857i13.a(c7639sQ2, d.p(c2527Yh1, f));
                }
                c7639sQ2.r(false);
                ZA2 za2R3 = C6536oI.R();
                c4506gi.a();
                DA2.b(str, null, C4506gi.c().r, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, za2R3, c7639sQ2, 0, 3072, 57338);
                c7639sQ = c7639sQ2;
                z = true;
                c7639sQ.r(true);
            } else {
                c7639sQ = c7639sQ2;
                z = true;
            }
            AbstractC9355yo2.l(c7639sQ, false, z, z);
        }
        return UG2.a;
    }

    private final Object l(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            for (C0303Cx0 c0303Cx0 : AbstractC0407Dx0.a) {
                JN jnM = ZF2.m(128197473, c7639sQ, new K(c0303Cx0, 17));
                c7639sQ.b0(500767294);
                boolean zG = c7639sQ.g(c0303Cx0);
                Object objQ = c7639sQ.Q();
                if (zG || objQ == C6300nQ.a) {
                    C3430ch c3430ch = new C3430ch(c0303Cx0, (InterfaceC6123mk1) this.Q, (InterfaceC6123mk1) this.T, (InterfaceC6123mk1) this.U, (InterfaceC6123mk1) this.S, (InterfaceC6123mk1) this.V, (InterfaceC6123mk1) this.R, (InterfaceC6123mk1) this.W, 6);
                    c7639sQ.l0(c3430ch);
                    objQ = c3430ch;
                }
                c7639sQ.r(false);
                AbstractC0630Gb.b(jnM, (InterfaceC0035Ai0) objQ, null, null, null, false, null, null, null, c7639sQ, 6, 508);
            }
        }
        return UG2.a;
    }

    private final Object m(Object obj, Object obj2, Object obj3) {
        NM nm = (NM) obj;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 14) == 0) {
            iIntValue |= c7639sQ.g(nm) ? 4 : 2;
        }
        int i = iIntValue;
        if ((i & 91) == 18 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C8322uy1 c8322uy1 = (C8322uy1) this.W;
            int iH = c8322uy1.h();
            long j = C8427vM.g;
            C4506gi.a.a();
            AbstractC1632Pr2.a(iH, null, j, C4506gi.c().p, 0, null, null, ZF2.m(1394340024, c7639sQ, new C3384cX0(0, c8322uy1)), c7639sQ, 12607872);
            AbstractC4857i13.a(c7639sQ, d.f(C2527Yh1.b, AbstractC7156qc1.d));
            int iH2 = c8322uy1.h();
            if (iH2 != 0) {
                C6536oI c6536oI = C6300nQ.a;
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.Q;
                if (iH2 == 1) {
                    Object objG = AbstractC6494o8.g(271756648, 271757732, c7639sQ);
                    if (objG == c6536oI) {
                        objG = new C1770Ra0(interfaceC6123mk1, 28);
                        c7639sQ.l0(objG);
                    }
                    c7639sQ.r(false);
                    AbstractC5257jX0.k(nm, (C5625ku) this.S, (List) this.V, (InterfaceC0139Bi0) objG, c7639sQ, (i & 14) | 3648);
                    c7639sQ.r(false);
                } else if (iH2 != 2) {
                    C5625ku c5625ku = (C5625ku) this.S;
                    if (iH2 == 3) {
                        c7639sQ.b0(271760935);
                        FL0.c(nm, c5625ku, c7639sQ, (i & 14) | 64);
                        c7639sQ.r(false);
                    } else if (iH2 != 4) {
                        c7639sQ.b0(271763274);
                        AbstractC5257jX0.m(nm, c5625ku, c7639sQ, (i & 14) | 64);
                        c7639sQ.r(false);
                    } else {
                        c7639sQ.b0(271762025);
                        AbstractC7482rp1.b(nm, c5625ku, c7639sQ, (i & 14) | 64);
                        c7639sQ.r(false);
                    }
                } else {
                    Object objG2 = AbstractC6494o8.g(271758793, 271759908, c7639sQ);
                    if (objG2 == c6536oI) {
                        objG2 = new C1770Ra0(interfaceC6123mk1, 29);
                        c7639sQ.l0(objG2);
                    }
                    c7639sQ.r(false);
                    AbstractC5257jX0.i(nm, (C5625ku) this.S, (List) this.V, (InterfaceC0139Bi0) objG2, c7639sQ, (i & 14) | 3648);
                    c7639sQ.r(false);
                }
            } else {
                c7639sQ.b0(271754225);
                AbstractC5257jX0.h(nm, (C5625ku) this.S, (List) ((InterfaceC2232Vl2) this.R).getValue(), (C9644zu) this.T, (FT) this.U, c7639sQ, (i & 14) | 37440);
                c7639sQ.r(false);
            }
        }
        return UG2.a;
    }

    private final Object n(Object obj, Object obj2, Object obj3) {
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C8201uW1 c8201uW1 = (C8201uW1) this.S;
            String str = c8201uW1.b;
            boolean zO = AbstractC8011tn2.o(str);
            String str2 = c8201uW1.a;
            if (zO) {
                str = str2;
            }
            SF1 sf1 = (SF1) this.Q;
            if (sf1 instanceof QF1) {
                c7639sQ.b0(-793933049);
                AbstractC7956tb3.h(AbstractC5952m63.j(R.string.toolsui_pmatch_add_sent, new Object[]{str}, c7639sQ), null, false, true, AbstractC0143Bj0.a0, null, c7639sQ, 27648, 38);
                c7639sQ.r(false);
            } else if ((sf1 instanceof OF1) && AbstractC2894ag3.b(((OF1) sf1).a, "already")) {
                c7639sQ.b0(-793925340);
                AbstractC7956tb3.h(AbstractC5952m63.i(R.string.toolsui_pmatch_add_already, c7639sQ), null, false, true, AbstractC0143Bj0.a0, null, c7639sQ, 27648, 38);
                c7639sQ.r(false);
            } else {
                c7639sQ.b0(1158265240);
                AbstractC7956tb3.h(AbstractC5952m63.j(R.string.toolsui_pmatch_add_q, new Object[]{str}, c7639sQ), null, false, true, AbstractC0143Bj0.a0, null, c7639sQ, 27648, 38);
                AbstractC7956tb3.r(AbstractC5952m63.i(R.string.toolsui_pmatch_add_friend, c7639sQ), new C2397Xb((C8201uW1) this.U, (C3166bh2) this.T, (C3639dU) ((WU) this.R), (C3166bh2) this.V, (C5730lH1) this.W, 15), null, AbstractC6726p03.L(), AbstractC4532go0.r, (AbstractC2894ag3.b(((C3166bh2) this.T).get(str2), Boolean.TRUE) || ((C8201uW1) this.U) == null) ? false : true, c7639sQ, 24576, 4);
                if (sf1 != null) {
                    AbstractC6622oc3.c(AbstractC6622oc3.p(sf1, c7639sQ), true, c7639sQ, 48, 0);
                }
                c7639sQ.r(false);
            }
        }
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0239  */
    /* JADX WARN: Code duplicated, block: B:118:0x0268  */
    /* JADX WARN: Code duplicated, block: B:120:0x0275  */
    /* JADX WARN: Code duplicated, block: B:122:0x027d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0280  */
    /* JADX WARN: Code duplicated, block: B:125:0x0283  */
    /* JADX WARN: Code duplicated, block: B:126:0x0298  */
    /* JADX WARN: Code duplicated, block: B:128:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:129:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:132:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:133:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:135:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:136:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:138:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:139:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:145:0x0323  */
    /* JADX WARN: Code duplicated, block: B:21:0x009f  */
    /* JADX WARN: Code duplicated, block: B:32:0x00db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:68:0x0167 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x0169 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x01c7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x01c9  */
    private final Object o(Object obj, Object obj2, Object obj3) throws Throwable {
        C1206Lp c1206Lp;
        C2527Yh1 c2527Yh1;
        boolean z;
        InterfaceC2232Vl2 interfaceC2232Vl2;
        GF1 gf1;
        SF1 sf1;
        GF1 gf2;
        SF1 sf2;
        GF1 gf3;
        SF1 sf3;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            HF1 hf1 = (HF1) ((InterfaceC2232Vl2) this.Q).getValue();
            C5730lH1 c5730lH1 = (C5730lH1) this.S;
            AbstractC6622oc3.a(hf1, new C7185qi0(c5730lH1, 9), null, c7639sQ, 0);
            InterfaceC2232Vl2 interfaceC2232Vl3 = (InterfaceC2232Vl2) this.T;
            FW1 fw1 = (FW1) interfaceC2232Vl3.getValue();
            C3315cG c3315cG = (C3315cG) ((InterfaceC2232Vl2) this.U).getValue();
            InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.R;
            InterfaceC2232Vl2 interfaceC2232Vl4 = (InterfaceC2232Vl2) this.V;
            if (fw1 != null) {
                if (fw1.h == GW1.LOBBY) {
                    c7639sQ.b0(923780026);
                    XI1 xi1 = ((C5998mH1) interfaceC2232Vl4.getValue()).a;
                    String str = xi1 != null ? xi1.a : null;
                    Th3.d(fw1, (C5730lH1) this.S, str != null ? str : "", new C5734lI1(c5730lH1, (TZ0) interfaceC0035Ai0, 0), c7639sQ, 72);
                    c7639sQ.r(false);
                } else if (fw1 == null && AbstractC2894ag3.b(fw1.b, "snakes")) {
                    c7639sQ.b0(923789167);
                    XI1 xi2 = ((C5998mH1) interfaceC2232Vl4.getValue()).a;
                    String str2 = xi2 != null ? xi2.a : null;
                    AbstractC7529s03.e(fw1, (C5730lH1) this.S, str2 != null ? str2 : "", (C5998mH1) interfaceC2232Vl4.getValue(), c7639sQ, 4168);
                    c7639sQ.r(false);
                } else if (fw1 == null && AbstractC2894ag3.b(fw1.b, "carrom")) {
                    c7639sQ.b0(923797550);
                    XI1 xi3 = ((C5998mH1) interfaceC2232Vl4.getValue()).a;
                    String str3 = xi3 != null ? xi3.a : null;
                    String str4 = str3 == null ? "" : str3;
                    C5998mH1 c5998mH1 = (C5998mH1) interfaceC2232Vl4.getValue();
                    XI1 xi4 = ((C5998mH1) interfaceC2232Vl4.getValue()).a;
                    String str5 = xi4 != null ? xi4.a : null;
                    if (str5 == null) {
                        str5 = "";
                    }
                    C8201uW1 c8201uW1G = fw1.g(str5);
                    String str6 = c8201uW1G != null ? c8201uW1G.a : null;
                    if (str6 == null) {
                        str6 = "";
                    }
                    boolean zD = c5998mH1.d(str6);
                    C5998mH1 c5998mH2 = (C5998mH1) interfaceC2232Vl4.getValue();
                    XI1 xi5 = ((C5998mH1) interfaceC2232Vl4.getValue()).a;
                    String str7 = xi5 != null ? xi5.a : null;
                    if (str7 == null) {
                        str7 = "";
                    }
                    C8201uW1 c8201uW1G2 = fw1.g(str7);
                    String str8 = c8201uW1G2 != null ? c8201uW1G2.a : null;
                    AbstractC9589zg3.a(fw1, (C5730lH1) this.S, str4, zD, c5998mH2.c(str8 != null ? str8 : ""), c7639sQ, 72);
                    c7639sQ.r(false);
                } else if (c3315cG == null && fw1 != null && AbstractC2894ag3.b(fw1.a, c3315cG.a)) {
                    c7639sQ.b0(923805246);
                    XI1 xi6 = ((C5998mH1) interfaceC2232Vl4.getValue()).a;
                    String str9 = xi6 != null ? xi6.a : null;
                    if (str9 == null) {
                        str9 = "";
                    }
                    C5998mH1 c5998mH3 = (C5998mH1) interfaceC2232Vl4.getValue();
                    C8201uW1 c8201uW1 = c3315cG.f;
                    String str10 = c8201uW1 != null ? c8201uW1.a : null;
                    if (str10 == null) {
                        str10 = "";
                    }
                    boolean zD2 = c5998mH3.d(str10);
                    C5998mH1 c5998mH4 = (C5998mH1) interfaceC2232Vl4.getValue();
                    String str11 = c8201uW1 != null ? c8201uW1.a : null;
                    AbstractC6086mc3.h(c3315cG, fw1, (C5730lH1) this.S, str9, zD2, c5998mH4.c(str11 != null ? str11 : ""), c7639sQ, 584);
                    c7639sQ.r(false);
                } else if (fw1 == null && AbstractC2894ag3.b(fw1.b, "ludo")) {
                    c7639sQ.b0(-1426505078);
                    XI1 xi7 = ((C5998mH1) interfaceC2232Vl4.getValue()).a;
                    String str12 = xi7 != null ? xi7.a : null;
                    if (str12 == null) {
                        str12 = "";
                    }
                    C8201uW1 c8201uW1G3 = fw1.g(str12);
                    String str13 = c8201uW1G3 != null ? c8201uW1G3.a : null;
                    if (str13 == null) {
                        str13 = "";
                    }
                    XI1 xi8 = ((C5998mH1) interfaceC2232Vl4.getValue()).a;
                    String str14 = xi8 != null ? xi8.a : null;
                    AbstractC7455ri3.a(fw1, (C5730lH1) this.S, str14 != null ? str14 : "", ((C5998mH1) interfaceC2232Vl4.getValue()).d(str13), ((C5998mH1) interfaceC2232Vl4.getValue()).c(str13), c7639sQ, 72);
                    c7639sQ.r(false);
                } else {
                    c1206Lp = C8289uq0.b0;
                    c2527Yh1 = C2527Yh1.b;
                    if (fw1 != null) {
                        c7639sQ.b0(-1426238664);
                        z = false;
                        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(99834963, c7639sQ, new C3410cd(fw1, 21)), c7639sQ, 14155782, 62);
                        c7639sQ.r(false);
                    } else {
                        z = false;
                        interfaceC2232Vl2 = (InterfaceC2232Vl2) this.W;
                        if (((GF1) interfaceC2232Vl2.getValue()) == null) {
                            gf1 = (GF1) interfaceC2232Vl2.getValue();
                            if (gf1 != null) {
                                sf1 = gf1.b;
                            } else {
                                sf1 = null;
                            }
                            if (sf1 instanceof QF1) {
                                c7639sQ.b0(923855443);
                                AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_making, c7639sQ));
                                c7639sQ.r(false);
                            } else {
                                gf2 = (GF1) interfaceC2232Vl2.getValue();
                                if (gf2 != null) {
                                    sf2 = gf2.b;
                                } else {
                                    sf2 = null;
                                }
                                if (sf2 != null) {
                                    c7639sQ.b0(-1425148239);
                                    Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(-1353631504, c7639sQ, new C8261uj0((InterfaceC6123mk1) interfaceC2232Vl2, 1)), c7639sQ, 14155782, 62);
                                    c7639sQ.r(false);
                                } else {
                                    c7639sQ.b0(923870351);
                                    Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, AbstractC4422gP.b, c7639sQ, 14155782, 62);
                                    c7639sQ.r(false);
                                }
                            }
                        } else {
                            gf3 = (GF1) interfaceC2232Vl2.getValue();
                            if (gf3 != null) {
                                sf3 = gf3.b;
                            } else {
                                sf3 = null;
                            }
                            if (sf3 == null) {
                                c7639sQ.b0(923851798);
                                AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_accepting, c7639sQ));
                                c7639sQ.r(false);
                            } else {
                                gf1 = (GF1) interfaceC2232Vl2.getValue();
                                if (gf1 != null) {
                                    sf1 = gf1.b;
                                } else {
                                    sf1 = null;
                                }
                                if (sf1 instanceof QF1) {
                                    c7639sQ.b0(923855443);
                                    AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_making, c7639sQ));
                                    c7639sQ.r(false);
                                } else {
                                    gf2 = (GF1) interfaceC2232Vl2.getValue();
                                    if (gf2 != null) {
                                        sf2 = gf2.b;
                                    } else {
                                        sf2 = null;
                                    }
                                    if (sf2 != null) {
                                        c7639sQ.b0(-1425148239);
                                        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(-1353631504, c7639sQ, new C8261uj0((InterfaceC6123mk1) interfaceC2232Vl2, 1)), c7639sQ, 14155782, 62);
                                        c7639sQ.r(false);
                                    } else {
                                        c7639sQ.b0(923870351);
                                        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, AbstractC4422gP.b, c7639sQ, 14155782, 62);
                                        c7639sQ.r(false);
                                    }
                                }
                            }
                        }
                    }
                }
                z = false;
            } else if (fw1 == null) {
                if (fw1 == null) {
                    if (c3315cG == null) {
                        if (fw1 == null) {
                        }
                        c1206Lp = C8289uq0.b0;
                        c2527Yh1 = C2527Yh1.b;
                        if (fw1 != null) {
                            c7639sQ.b0(-1426238664);
                            z = false;
                            Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(99834963, c7639sQ, new C3410cd(fw1, 21)), c7639sQ, 14155782, 62);
                            c7639sQ.r(false);
                        } else {
                            z = false;
                            interfaceC2232Vl2 = (InterfaceC2232Vl2) this.W;
                            if (((GF1) interfaceC2232Vl2.getValue()) == null) {
                                gf1 = (GF1) interfaceC2232Vl2.getValue();
                                if (gf1 != null) {
                                    sf1 = gf1.b;
                                } else {
                                    sf1 = null;
                                }
                                if (sf1 instanceof QF1) {
                                    c7639sQ.b0(923855443);
                                    AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_making, c7639sQ));
                                    c7639sQ.r(false);
                                } else {
                                    gf2 = (GF1) interfaceC2232Vl2.getValue();
                                    if (gf2 != null) {
                                        sf2 = gf2.b;
                                    } else {
                                        sf2 = null;
                                    }
                                    if (sf2 != null) {
                                        c7639sQ.b0(-1425148239);
                                        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(-1353631504, c7639sQ, new C8261uj0((InterfaceC6123mk1) interfaceC2232Vl2, 1)), c7639sQ, 14155782, 62);
                                        c7639sQ.r(false);
                                    } else {
                                        c7639sQ.b0(923870351);
                                        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, AbstractC4422gP.b, c7639sQ, 14155782, 62);
                                        c7639sQ.r(false);
                                    }
                                }
                            } else {
                                gf3 = (GF1) interfaceC2232Vl2.getValue();
                                if (gf3 != null) {
                                    sf3 = gf3.b;
                                } else {
                                    sf3 = null;
                                }
                                if (sf3 == null) {
                                    c7639sQ.b0(923851798);
                                    AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_accepting, c7639sQ));
                                    c7639sQ.r(false);
                                } else {
                                    gf1 = (GF1) interfaceC2232Vl2.getValue();
                                    if (gf1 != null) {
                                        sf1 = gf1.b;
                                    } else {
                                        sf1 = null;
                                    }
                                    if (sf1 instanceof QF1) {
                                        c7639sQ.b0(923855443);
                                        AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_making, c7639sQ));
                                        c7639sQ.r(false);
                                    } else {
                                        gf2 = (GF1) interfaceC2232Vl2.getValue();
                                        if (gf2 != null) {
                                            sf2 = gf2.b;
                                        } else {
                                            sf2 = null;
                                        }
                                        if (sf2 != null) {
                                            c7639sQ.b0(-1425148239);
                                            Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(-1353631504, c7639sQ, new C8261uj0((InterfaceC6123mk1) interfaceC2232Vl2, 1)), c7639sQ, 14155782, 62);
                                            c7639sQ.r(false);
                                        } else {
                                            c7639sQ.b0(923870351);
                                            Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, AbstractC4422gP.b, c7639sQ, 14155782, 62);
                                            c7639sQ.r(false);
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        if (fw1 == null) {
                        }
                        c1206Lp = C8289uq0.b0;
                        c2527Yh1 = C2527Yh1.b;
                        if (fw1 != null) {
                            c7639sQ.b0(-1426238664);
                            z = false;
                            Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(99834963, c7639sQ, new C3410cd(fw1, 21)), c7639sQ, 14155782, 62);
                            c7639sQ.r(false);
                        } else {
                            z = false;
                            interfaceC2232Vl2 = (InterfaceC2232Vl2) this.W;
                            if (((GF1) interfaceC2232Vl2.getValue()) == null) {
                                gf1 = (GF1) interfaceC2232Vl2.getValue();
                                if (gf1 != null) {
                                    sf1 = gf1.b;
                                } else {
                                    sf1 = null;
                                }
                                if (sf1 instanceof QF1) {
                                    c7639sQ.b0(923855443);
                                    AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_making, c7639sQ));
                                    c7639sQ.r(false);
                                } else {
                                    gf2 = (GF1) interfaceC2232Vl2.getValue();
                                    if (gf2 != null) {
                                        sf2 = gf2.b;
                                    } else {
                                        sf2 = null;
                                    }
                                    if (sf2 != null) {
                                        c7639sQ.b0(-1425148239);
                                        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(-1353631504, c7639sQ, new C8261uj0((InterfaceC6123mk1) interfaceC2232Vl2, 1)), c7639sQ, 14155782, 62);
                                        c7639sQ.r(false);
                                    } else {
                                        c7639sQ.b0(923870351);
                                        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, AbstractC4422gP.b, c7639sQ, 14155782, 62);
                                        c7639sQ.r(false);
                                    }
                                }
                            } else {
                                gf3 = (GF1) interfaceC2232Vl2.getValue();
                                if (gf3 != null) {
                                    sf3 = gf3.b;
                                } else {
                                    sf3 = null;
                                }
                                if (sf3 == null) {
                                    c7639sQ.b0(923851798);
                                    AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_accepting, c7639sQ));
                                    c7639sQ.r(false);
                                } else {
                                    gf1 = (GF1) interfaceC2232Vl2.getValue();
                                    if (gf1 != null) {
                                        sf1 = gf1.b;
                                    } else {
                                        sf1 = null;
                                    }
                                    if (sf1 instanceof QF1) {
                                        c7639sQ.b0(923855443);
                                        AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_making, c7639sQ));
                                        c7639sQ.r(false);
                                    } else {
                                        gf2 = (GF1) interfaceC2232Vl2.getValue();
                                        if (gf2 != null) {
                                            sf2 = gf2.b;
                                        } else {
                                            sf2 = null;
                                        }
                                        if (sf2 != null) {
                                            c7639sQ.b0(-1425148239);
                                            Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(-1353631504, c7639sQ, new C8261uj0((InterfaceC6123mk1) interfaceC2232Vl2, 1)), c7639sQ, 14155782, 62);
                                            c7639sQ.r(false);
                                        } else {
                                            c7639sQ.b0(923870351);
                                            Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, AbstractC4422gP.b, c7639sQ, 14155782, 62);
                                            c7639sQ.r(false);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (c3315cG == null) {
                    if (fw1 == null) {
                    }
                    c1206Lp = C8289uq0.b0;
                    c2527Yh1 = C2527Yh1.b;
                    if (fw1 != null) {
                        c7639sQ.b0(-1426238664);
                        z = false;
                        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(99834963, c7639sQ, new C3410cd(fw1, 21)), c7639sQ, 14155782, 62);
                        c7639sQ.r(false);
                    } else {
                        z = false;
                        interfaceC2232Vl2 = (InterfaceC2232Vl2) this.W;
                        if (((GF1) interfaceC2232Vl2.getValue()) == null) {
                            gf1 = (GF1) interfaceC2232Vl2.getValue();
                            if (gf1 != null) {
                                sf1 = gf1.b;
                            } else {
                                sf1 = null;
                            }
                            if (sf1 instanceof QF1) {
                                c7639sQ.b0(923855443);
                                AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_making, c7639sQ));
                                c7639sQ.r(false);
                            } else {
                                gf2 = (GF1) interfaceC2232Vl2.getValue();
                                if (gf2 != null) {
                                    sf2 = gf2.b;
                                } else {
                                    sf2 = null;
                                }
                                if (sf2 != null) {
                                    c7639sQ.b0(-1425148239);
                                    Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(-1353631504, c7639sQ, new C8261uj0((InterfaceC6123mk1) interfaceC2232Vl2, 1)), c7639sQ, 14155782, 62);
                                    c7639sQ.r(false);
                                } else {
                                    c7639sQ.b0(923870351);
                                    Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, AbstractC4422gP.b, c7639sQ, 14155782, 62);
                                    c7639sQ.r(false);
                                }
                            }
                        } else {
                            gf3 = (GF1) interfaceC2232Vl2.getValue();
                            if (gf3 != null) {
                                sf3 = gf3.b;
                            } else {
                                sf3 = null;
                            }
                            if (sf3 == null) {
                                c7639sQ.b0(923851798);
                                AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_accepting, c7639sQ));
                                c7639sQ.r(false);
                            } else {
                                gf1 = (GF1) interfaceC2232Vl2.getValue();
                                if (gf1 != null) {
                                    sf1 = gf1.b;
                                } else {
                                    sf1 = null;
                                }
                                if (sf1 instanceof QF1) {
                                    c7639sQ.b0(923855443);
                                    AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_making, c7639sQ));
                                    c7639sQ.r(false);
                                } else {
                                    gf2 = (GF1) interfaceC2232Vl2.getValue();
                                    if (gf2 != null) {
                                        sf2 = gf2.b;
                                    } else {
                                        sf2 = null;
                                    }
                                    if (sf2 != null) {
                                        c7639sQ.b0(-1425148239);
                                        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(-1353631504, c7639sQ, new C8261uj0((InterfaceC6123mk1) interfaceC2232Vl2, 1)), c7639sQ, 14155782, 62);
                                        c7639sQ.r(false);
                                    } else {
                                        c7639sQ.b0(923870351);
                                        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, AbstractC4422gP.b, c7639sQ, 14155782, 62);
                                        c7639sQ.r(false);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    if (fw1 == null) {
                    }
                    c1206Lp = C8289uq0.b0;
                    c2527Yh1 = C2527Yh1.b;
                    if (fw1 != null) {
                        c7639sQ.b0(-1426238664);
                        z = false;
                        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(99834963, c7639sQ, new C3410cd(fw1, 21)), c7639sQ, 14155782, 62);
                        c7639sQ.r(false);
                    } else {
                        z = false;
                        interfaceC2232Vl2 = (InterfaceC2232Vl2) this.W;
                        if (((GF1) interfaceC2232Vl2.getValue()) == null) {
                            gf1 = (GF1) interfaceC2232Vl2.getValue();
                            if (gf1 != null) {
                                sf1 = gf1.b;
                            } else {
                                sf1 = null;
                            }
                            if (sf1 instanceof QF1) {
                                c7639sQ.b0(923855443);
                                AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_making, c7639sQ));
                                c7639sQ.r(false);
                            } else {
                                gf2 = (GF1) interfaceC2232Vl2.getValue();
                                if (gf2 != null) {
                                    sf2 = gf2.b;
                                } else {
                                    sf2 = null;
                                }
                                if (sf2 != null) {
                                    c7639sQ.b0(-1425148239);
                                    Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(-1353631504, c7639sQ, new C8261uj0((InterfaceC6123mk1) interfaceC2232Vl2, 1)), c7639sQ, 14155782, 62);
                                    c7639sQ.r(false);
                                } else {
                                    c7639sQ.b0(923870351);
                                    Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, AbstractC4422gP.b, c7639sQ, 14155782, 62);
                                    c7639sQ.r(false);
                                }
                            }
                        } else {
                            gf3 = (GF1) interfaceC2232Vl2.getValue();
                            if (gf3 != null) {
                                sf3 = gf3.b;
                            } else {
                                sf3 = null;
                            }
                            if (sf3 == null) {
                                c7639sQ.b0(923851798);
                                AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_accepting, c7639sQ));
                                c7639sQ.r(false);
                            } else {
                                gf1 = (GF1) interfaceC2232Vl2.getValue();
                                if (gf1 != null) {
                                    sf1 = gf1.b;
                                } else {
                                    sf1 = null;
                                }
                                if (sf1 instanceof QF1) {
                                    c7639sQ.b0(923855443);
                                    AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_making, c7639sQ));
                                    c7639sQ.r(false);
                                } else {
                                    gf2 = (GF1) interfaceC2232Vl2.getValue();
                                    if (gf2 != null) {
                                        sf2 = gf2.b;
                                    } else {
                                        sf2 = null;
                                    }
                                    if (sf2 != null) {
                                        c7639sQ.b0(-1425148239);
                                        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(-1353631504, c7639sQ, new C8261uj0((InterfaceC6123mk1) interfaceC2232Vl2, 1)), c7639sQ, 14155782, 62);
                                        c7639sQ.r(false);
                                    } else {
                                        c7639sQ.b0(923870351);
                                        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, AbstractC4422gP.b, c7639sQ, 14155782, 62);
                                        c7639sQ.r(false);
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (fw1 == null) {
                if (c3315cG == null) {
                    if (fw1 == null) {
                    }
                    c1206Lp = C8289uq0.b0;
                    c2527Yh1 = C2527Yh1.b;
                    if (fw1 != null) {
                        c7639sQ.b0(-1426238664);
                        z = false;
                        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(99834963, c7639sQ, new C3410cd(fw1, 21)), c7639sQ, 14155782, 62);
                        c7639sQ.r(false);
                    } else {
                        z = false;
                        interfaceC2232Vl2 = (InterfaceC2232Vl2) this.W;
                        if (((GF1) interfaceC2232Vl2.getValue()) == null) {
                            gf1 = (GF1) interfaceC2232Vl2.getValue();
                            if (gf1 != null) {
                                sf1 = gf1.b;
                            } else {
                                sf1 = null;
                            }
                            if (sf1 instanceof QF1) {
                                c7639sQ.b0(923855443);
                                AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_making, c7639sQ));
                                c7639sQ.r(false);
                            } else {
                                gf2 = (GF1) interfaceC2232Vl2.getValue();
                                if (gf2 != null) {
                                    sf2 = gf2.b;
                                } else {
                                    sf2 = null;
                                }
                                if (sf2 != null) {
                                    c7639sQ.b0(-1425148239);
                                    Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(-1353631504, c7639sQ, new C8261uj0((InterfaceC6123mk1) interfaceC2232Vl2, 1)), c7639sQ, 14155782, 62);
                                    c7639sQ.r(false);
                                } else {
                                    c7639sQ.b0(923870351);
                                    Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, AbstractC4422gP.b, c7639sQ, 14155782, 62);
                                    c7639sQ.r(false);
                                }
                            }
                        } else {
                            gf3 = (GF1) interfaceC2232Vl2.getValue();
                            if (gf3 != null) {
                                sf3 = gf3.b;
                            } else {
                                sf3 = null;
                            }
                            if (sf3 == null) {
                                c7639sQ.b0(923851798);
                                AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_accepting, c7639sQ));
                                c7639sQ.r(false);
                            } else {
                                gf1 = (GF1) interfaceC2232Vl2.getValue();
                                if (gf1 != null) {
                                    sf1 = gf1.b;
                                } else {
                                    sf1 = null;
                                }
                                if (sf1 instanceof QF1) {
                                    c7639sQ.b0(923855443);
                                    AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_making, c7639sQ));
                                    c7639sQ.r(false);
                                } else {
                                    gf2 = (GF1) interfaceC2232Vl2.getValue();
                                    if (gf2 != null) {
                                        sf2 = gf2.b;
                                    } else {
                                        sf2 = null;
                                    }
                                    if (sf2 != null) {
                                        c7639sQ.b0(-1425148239);
                                        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(-1353631504, c7639sQ, new C8261uj0((InterfaceC6123mk1) interfaceC2232Vl2, 1)), c7639sQ, 14155782, 62);
                                        c7639sQ.r(false);
                                    } else {
                                        c7639sQ.b0(923870351);
                                        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, AbstractC4422gP.b, c7639sQ, 14155782, 62);
                                        c7639sQ.r(false);
                                    }
                                }
                            }
                        }
                    }
                } else {
                    if (fw1 == null) {
                    }
                    c1206Lp = C8289uq0.b0;
                    c2527Yh1 = C2527Yh1.b;
                    if (fw1 != null) {
                        c7639sQ.b0(-1426238664);
                        z = false;
                        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(99834963, c7639sQ, new C3410cd(fw1, 21)), c7639sQ, 14155782, 62);
                        c7639sQ.r(false);
                    } else {
                        z = false;
                        interfaceC2232Vl2 = (InterfaceC2232Vl2) this.W;
                        if (((GF1) interfaceC2232Vl2.getValue()) == null) {
                            gf1 = (GF1) interfaceC2232Vl2.getValue();
                            if (gf1 != null) {
                                sf1 = gf1.b;
                            } else {
                                sf1 = null;
                            }
                            if (sf1 instanceof QF1) {
                                c7639sQ.b0(923855443);
                                AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_making, c7639sQ));
                                c7639sQ.r(false);
                            } else {
                                gf2 = (GF1) interfaceC2232Vl2.getValue();
                                if (gf2 != null) {
                                    sf2 = gf2.b;
                                } else {
                                    sf2 = null;
                                }
                                if (sf2 != null) {
                                    c7639sQ.b0(-1425148239);
                                    Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(-1353631504, c7639sQ, new C8261uj0((InterfaceC6123mk1) interfaceC2232Vl2, 1)), c7639sQ, 14155782, 62);
                                    c7639sQ.r(false);
                                } else {
                                    c7639sQ.b0(923870351);
                                    Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, AbstractC4422gP.b, c7639sQ, 14155782, 62);
                                    c7639sQ.r(false);
                                }
                            }
                        } else {
                            gf3 = (GF1) interfaceC2232Vl2.getValue();
                            if (gf3 != null) {
                                sf3 = gf3.b;
                            } else {
                                sf3 = null;
                            }
                            if (sf3 == null) {
                                c7639sQ.b0(923851798);
                                AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_accepting, c7639sQ));
                                c7639sQ.r(false);
                            } else {
                                gf1 = (GF1) interfaceC2232Vl2.getValue();
                                if (gf1 != null) {
                                    sf1 = gf1.b;
                                } else {
                                    sf1 = null;
                                }
                                if (sf1 instanceof QF1) {
                                    c7639sQ.b0(923855443);
                                    AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_making, c7639sQ));
                                    c7639sQ.r(false);
                                } else {
                                    gf2 = (GF1) interfaceC2232Vl2.getValue();
                                    if (gf2 != null) {
                                        sf2 = gf2.b;
                                    } else {
                                        sf2 = null;
                                    }
                                    if (sf2 != null) {
                                        c7639sQ.b0(-1425148239);
                                        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(-1353631504, c7639sQ, new C8261uj0((InterfaceC6123mk1) interfaceC2232Vl2, 1)), c7639sQ, 14155782, 62);
                                        c7639sQ.r(false);
                                    } else {
                                        c7639sQ.b0(923870351);
                                        Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, AbstractC4422gP.b, c7639sQ, 14155782, 62);
                                        c7639sQ.r(false);
                                    }
                                }
                            }
                        }
                    }
                }
            } else if (c3315cG == null) {
                if (fw1 == null) {
                }
                c1206Lp = C8289uq0.b0;
                c2527Yh1 = C2527Yh1.b;
                if (fw1 != null) {
                    c7639sQ.b0(-1426238664);
                    z = false;
                    Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(99834963, c7639sQ, new C3410cd(fw1, 21)), c7639sQ, 14155782, 62);
                    c7639sQ.r(false);
                } else {
                    z = false;
                    interfaceC2232Vl2 = (InterfaceC2232Vl2) this.W;
                    if (((GF1) interfaceC2232Vl2.getValue()) == null) {
                        gf1 = (GF1) interfaceC2232Vl2.getValue();
                        if (gf1 != null) {
                            sf1 = gf1.b;
                        } else {
                            sf1 = null;
                        }
                        if (sf1 instanceof QF1) {
                            c7639sQ.b0(923855443);
                            AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_making, c7639sQ));
                            c7639sQ.r(false);
                        } else {
                            gf2 = (GF1) interfaceC2232Vl2.getValue();
                            if (gf2 != null) {
                                sf2 = gf2.b;
                            } else {
                                sf2 = null;
                            }
                            if (sf2 != null) {
                                c7639sQ.b0(-1425148239);
                                Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(-1353631504, c7639sQ, new C8261uj0((InterfaceC6123mk1) interfaceC2232Vl2, 1)), c7639sQ, 14155782, 62);
                                c7639sQ.r(false);
                            } else {
                                c7639sQ.b0(923870351);
                                Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, AbstractC4422gP.b, c7639sQ, 14155782, 62);
                                c7639sQ.r(false);
                            }
                        }
                    } else {
                        gf3 = (GF1) interfaceC2232Vl2.getValue();
                        if (gf3 != null) {
                            sf3 = gf3.b;
                        } else {
                            sf3 = null;
                        }
                        if (sf3 == null) {
                            c7639sQ.b0(923851798);
                            AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_accepting, c7639sQ));
                            c7639sQ.r(false);
                        } else {
                            gf1 = (GF1) interfaceC2232Vl2.getValue();
                            if (gf1 != null) {
                                sf1 = gf1.b;
                            } else {
                                sf1 = null;
                            }
                            if (sf1 instanceof QF1) {
                                c7639sQ.b0(923855443);
                                AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_making, c7639sQ));
                                c7639sQ.r(false);
                            } else {
                                gf2 = (GF1) interfaceC2232Vl2.getValue();
                                if (gf2 != null) {
                                    sf2 = gf2.b;
                                } else {
                                    sf2 = null;
                                }
                                if (sf2 != null) {
                                    c7639sQ.b0(-1425148239);
                                    Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(-1353631504, c7639sQ, new C8261uj0((InterfaceC6123mk1) interfaceC2232Vl2, 1)), c7639sQ, 14155782, 62);
                                    c7639sQ.r(false);
                                } else {
                                    c7639sQ.b0(923870351);
                                    Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, AbstractC4422gP.b, c7639sQ, 14155782, 62);
                                    c7639sQ.r(false);
                                }
                            }
                        }
                    }
                }
            } else {
                if (fw1 == null) {
                }
                c1206Lp = C8289uq0.b0;
                c2527Yh1 = C2527Yh1.b;
                if (fw1 != null) {
                    c7639sQ.b0(-1426238664);
                    z = false;
                    Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(99834963, c7639sQ, new C3410cd(fw1, 21)), c7639sQ, 14155782, 62);
                    c7639sQ.r(false);
                } else {
                    z = false;
                    interfaceC2232Vl2 = (InterfaceC2232Vl2) this.W;
                    if (((GF1) interfaceC2232Vl2.getValue()) == null) {
                        gf1 = (GF1) interfaceC2232Vl2.getValue();
                        if (gf1 != null) {
                            sf1 = gf1.b;
                        } else {
                            sf1 = null;
                        }
                        if (sf1 instanceof QF1) {
                            c7639sQ.b0(923855443);
                            AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_making, c7639sQ));
                            c7639sQ.r(false);
                        } else {
                            gf2 = (GF1) interfaceC2232Vl2.getValue();
                            if (gf2 != null) {
                                sf2 = gf2.b;
                            } else {
                                sf2 = null;
                            }
                            if (sf2 != null) {
                                c7639sQ.b0(-1425148239);
                                Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(-1353631504, c7639sQ, new C8261uj0((InterfaceC6123mk1) interfaceC2232Vl2, 1)), c7639sQ, 14155782, 62);
                                c7639sQ.r(false);
                            } else {
                                c7639sQ.b0(923870351);
                                Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, AbstractC4422gP.b, c7639sQ, 14155782, 62);
                                c7639sQ.r(false);
                            }
                        }
                    } else {
                        gf3 = (GF1) interfaceC2232Vl2.getValue();
                        if (gf3 != null) {
                            sf3 = gf3.b;
                        } else {
                            sf3 = null;
                        }
                        if (sf3 == null) {
                            c7639sQ.b0(923851798);
                            AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_accepting, c7639sQ));
                            c7639sQ.r(false);
                        } else {
                            gf1 = (GF1) interfaceC2232Vl2.getValue();
                            if (gf1 != null) {
                                sf1 = gf1.b;
                            } else {
                                sf1 = null;
                            }
                            if (sf1 instanceof QF1) {
                                c7639sQ.b0(923855443);
                                AbstractC6086mc3.i(0, c7639sQ, AbstractC5952m63.i(R.string.toolsui_play_room_making, c7639sQ));
                                c7639sQ.r(false);
                            } else {
                                gf2 = (GF1) interfaceC2232Vl2.getValue();
                                if (gf2 != null) {
                                    sf2 = gf2.b;
                                } else {
                                    sf2 = null;
                                }
                                if (sf2 != null) {
                                    c7639sQ.b0(-1425148239);
                                    Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(-1353631504, c7639sQ, new C8261uj0((InterfaceC6123mk1) interfaceC2232Vl2, 1)), c7639sQ, 14155782, 62);
                                    c7639sQ.r(false);
                                } else {
                                    c7639sQ.b0(923870351);
                                    Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, AbstractC4422gP.b, c7639sQ, 14155782, 62);
                                    c7639sQ.r(false);
                                }
                            }
                        }
                    }
                }
            }
            FW1 fw2 = (FW1) interfaceC2232Vl3.getValue();
            if (fw2 != null) {
                if (fw2.h == GW1.LOBBY) {
                    fw2 = null;
                }
            } else {
                fw2 = null;
            }
            c7639sQ.b0(923882717);
            if (fw2 != null) {
                AbstractC4191fY0.e(fw2, c5730lH1, c7639sQ, 72);
            }
            c7639sQ.r(z);
            AbstractC7956tb3.r(AbstractC5952m63.i(R.string.toolsui_play_close, c7639sQ), new C5734lI1(c5730lH1, (TZ0) interfaceC0035Ai0, 1), null, AbstractC6726p03.v(), null, false, c7639sQ, 0, 52);
        }
        return UG2.a;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    private final Object p(Object obj, Object obj2, Object obj3) {
        String strC;
        Object obj4 = this.S;
        Object obj5 = this.Q;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            C7328rF0 c7328rF0 = (C7328rF0) obj5;
            C5453kF0 c5453kF0A = c7328rF0.a();
            boolean z = false;
            if (c5453kF0A != null) {
                if (c5453kF0A.a != EnumC5721lF0.OK && c7328rF0.b()) {
                    strC = PU1.c(c7639sQ, -157185376, R.string.shell_setup_save_unchecked, c7639sQ, false);
                } else {
                    strC = PU1.c(c7639sQ, -157089183, R.string.shell_setup_save_continue, c7639sQ, false);
                }
            } else {
                strC = PU1.c(c7639sQ, -157089183, R.string.shell_setup_save_continue, c7639sQ, false);
            }
            boolean zB = c7328rF0.b();
            C6986pz0 c6986pz0J = AbstractC6726p03.J();
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            InterfaceC3170bi1 interfaceC3170bi1D = d.d(c2527Yh1, 1.0f);
            WU wu = (WU) this.R;
            String str = strC;
            AbstractC4624h83.a(str, new C2397Xb((C7328rF0) obj5, (C3639dU) wu, (Context) obj4, (S72) this.T, (C1591Ph1) ((InterfaceC0035Ai0) this.U)), interfaceC3170bi1D, zB, false, c6986pz0J, c7639sQ, 384, 16);
            InterfaceC3170bi1 interfaceC3170bi1Q = androidx.compose.foundation.layout.a.q(d.d(c2527Yh1, 1.0f), 0.0f, 4, 0.0f, 0.0f, 13);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.e, C8289uq0.X, c7639sQ, 6);
            int i = c7639sQ.P;
            AB1 ab1N = c7639sQ.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1Q);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw null;
            }
            c7639sQ.f0();
            if (c7639sQ.O) {
                c7639sQ.m(c4643hD0);
            } else {
                c7639sQ.o0();
            }
            Ve3.g(c7639sQ, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                AbstractC6494o8.n(i, c7639sQ, i, mp);
            }
            Ve3.g(c7639sQ, C4962iQ.d, interfaceC3170bi1C);
            c7639sQ.b0(-74557799);
            C3639dU c3639dU = AbstractC7065qG0.a;
            C0432Ed1 c0432Ed1 = C8648wA0.a;
            boolean zA = C8648wA0.a();
            AtomicBoolean atomicBoolean = (AtomicBoolean) this.V;
            Context context = (Context) obj4;
            InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) this.W;
            if (zA) {
                String strI = AbstractC5952m63.i(R.string.shell_setup_already_added, c7639sQ);
                C1591Ph1 c1591Ph1 = new C1591Ph1(atomicBoolean, context, (C3639dU) wu, (C1591Ph1) interfaceC0035Ai0);
                if (1.0f <= 0.0d) {
                    throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                }
                z = false;
                AbstractC4624h83.g(strI, c1591Ph1, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), c7639sQ, 0);
            }
            c7639sQ.r(z);
            String strI2 = AbstractC5952m63.i(R.string.shell_setup_skip, c7639sQ);
            TW0 tw0 = new TW0((Object) atomicBoolean, context, interfaceC0035Ai0, 26);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            AbstractC4624h83.g(strI2, tw0, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), c7639sQ, 0);
            c7639sQ.r(true);
        }
        return UG2.a;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        boolean z;
        C6536oI c6536oI;
        boolean z2;
        String strJ;
        String strJ2;
        Long lValueOf;
        String strJ3;
        boolean z3;
        String strC;
        C6536oI c6536oI2 = C6300nQ.a;
        UG2 ug2 = UG2.a;
        Object obj4 = this.R;
        Object obj5 = this.V;
        Object obj6 = this.W;
        Object obj7 = this.U;
        Object obj8 = this.Q;
        Object obj9 = this.T;
        Object obj10 = this.S;
        switch (this.P) {
            case 0:
                C7639sQ c7639sQ = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
                    c7639sQ.V();
                } else {
                    C2527Yh1 c2527Yh1 = C2527Yh1.b;
                    float f = AbstractC7156qc1.d;
                    float f2 = AbstractC7156qc1.c;
                    InterfaceC3170bi1 interfaceC3170bi1N = androidx.compose.foundation.layout.a.n(c2527Yh1, f, f2);
                    MM mmA = KM.a(AbstractC8255ui.c, C8289uq0.a0, c7639sQ, 0);
                    int i = c7639sQ.P;
                    AB1 ab1N = c7639sQ.n();
                    InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ, interfaceC3170bi1N);
                    InterfaceC5228jQ.g.getClass();
                    C4643hD0 c4643hD0 = C4962iQ.b;
                    boolean z4 = c7639sQ.a instanceof InterfaceC5041ii;
                    if (!z4) {
                        AbstractC2904ai3.m();
                        throw null;
                    }
                    c7639sQ.f0();
                    if (c7639sQ.O) {
                        c7639sQ.m(c4643hD0);
                    } else {
                        c7639sQ.o0();
                    }
                    MP mp = C4962iQ.f;
                    Ve3.g(c7639sQ, mp, mmA);
                    MP mp2 = C4962iQ.e;
                    Ve3.g(c7639sQ, mp2, ab1N);
                    MP mp3 = C4962iQ.g;
                    if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i))) {
                        AbstractC6494o8.n(i, c7639sQ, i, mp3);
                    }
                    MP mp4 = C4962iQ.d;
                    Ve3.g(c7639sQ, mp4, interfaceC3170bi1C);
                    if (((Boolean) ((InterfaceC6123mk1) obj8).getValue()).booleanValue()) {
                        c7639sQ.b0(-1091626225);
                        C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.Y, c7639sQ, 48);
                        int i2 = c7639sQ.P;
                        AB1 ab1N2 = c7639sQ.n();
                        InterfaceC3170bi1 interfaceC3170bi1C2 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                        if (!z4) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, mp, c3118bX1B);
                        Ve3.g(c7639sQ, mp2, ab1N2);
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i2))) {
                            AbstractC6494o8.n(i2, c7639sQ, i2, mp3);
                        }
                        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C2);
                        C6986pz0 c6986pz0N = AbstractC6726p03.n();
                        C4506gi c4506gi = C4506gi.a;
                        c4506gi.a();
                        AbstractC3760dw0.a(c6986pz0N, null, d.l(c2527Yh1, 18), C4506gi.c().n, c7639sQ, 432, 0);
                        String strF = NK.f(c2527Yh1, AbstractC7156qc1.b, c7639sQ, R.string.a11y_one_tap_on_title, c7639sQ);
                        ZA2 za2B0 = C6536oI.b0(16.0f, 24.0f, C1794Rg0.S, 0.0f);
                        c4506gi.a();
                        DA2.b(strF, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B0, c7639sQ, 0, 0, 65530);
                        c7639sQ.r(true);
                        String strH = AbstractC7896tN0.h(c2527Yh1, AbstractC7156qc1.a, c7639sQ, R.string.a11y_one_tap_on_body, c7639sQ);
                        ZA2 za2B1 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        c4506gi.a();
                        DA2.b(strH, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B1, c7639sQ, 0, 0, 65530);
                        c7639sQ.r(false);
                        z = true;
                    } else {
                        c7639sQ.b0(-1090854573);
                        String strI = AbstractC5952m63.i(R.string.a11y_one_tap_off_body, c7639sQ);
                        ZA2 za2B2 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                        C4506gi c4506gi2 = C4506gi.a;
                        c4506gi2.a();
                        DA2.b(strI, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B2, c7639sQ, 0, 0, 65530);
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
                        Context context = (Context) obj10;
                        String strE = AbstractC6079mb1.e("adb shell pm grant ", context.getPackageName(), " android.permission.WRITE_SECURE_SETTINGS");
                        ZA2 za2B = ZA2.b(C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), 0L, 0L, null, null, AbstractC7442rg0.R, null, 0L, null, 0, 0L, null, null, 16777183);
                        c4506gi2.a();
                        DA2.b(strE, null, C4506gi.c().p, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B, c7639sQ, 0, 0, 65530);
                        AbstractC4857i13.a(c7639sQ, d.f(c2527Yh1, f2));
                        C3118bX1 c3118bX1B2 = AbstractC2850aX1.b(AbstractC8255ui.a, C8289uq0.X, c7639sQ, 0);
                        int i3 = c7639sQ.P;
                        AB1 ab1N3 = c7639sQ.n();
                        InterfaceC3170bi1 interfaceC3170bi1C3 = AbstractC3172bi3.c(c7639sQ, c2527Yh1);
                        if (!z4) {
                            AbstractC2904ai3.m();
                            throw null;
                        }
                        c7639sQ.f0();
                        if (c7639sQ.O) {
                            c7639sQ.m(c4643hD0);
                        } else {
                            c7639sQ.o0();
                        }
                        Ve3.g(c7639sQ, mp, c3118bX1B2);
                        Ve3.g(c7639sQ, mp2, ab1N3);
                        if (c7639sQ.O || !AbstractC2894ag3.b(c7639sQ.Q(), Integer.valueOf(i3))) {
                            AbstractC6494o8.n(i3, c7639sQ, i3, mp3);
                        }
                        Ve3.g(c7639sQ, mp4, interfaceC3170bi1C3);
                        String strI2 = AbstractC5952m63.i(R.string.a11y_btn_copy_command, c7639sQ);
                        C6986pz0 c6986pz0Z = AbstractC6726p03.z();
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) obj9;
                        AbstractC3248c11.c(strI2, new C7262r1((InterfaceC6268nI) obj5, strE, interfaceC6123mk1, 0), new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), c6986pz0Z, false, 0L, c7639sQ, 0, 48);
                        String strF2 = NK.f(c2527Yh1, AbstractC7156qc1.b, c7639sQ, R.string.a11y_btn_use_root, c7639sQ);
                        C6986pz0 c6986pz0R = AbstractC6726p03.R();
                        InterfaceC6123mk1 interfaceC6123mk2 = (InterfaceC6123mk1) obj7;
                        boolean z5 = !AbstractC4088f83.c(interfaceC6123mk2);
                        if (1.0f <= 0.0d) {
                            throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
                        }
                        AbstractC3248c11.c(strF2, new C6191n1(context, interfaceC6123mk1, (C3639dU) ((WU) obj4), interfaceC6123mk2, (C8322uy1) obj6, 2), new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), c6986pz0R, z5, 0L, c7639sQ, 0, 32);
                        z = true;
                        c7639sQ.r(true);
                        c7639sQ.r(false);
                    }
                    c7639sQ.r(z);
                }
                return ug2;
            case 1:
                C7639sQ c7639sQ2 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
                    c7639sQ2.V();
                } else {
                    InterfaceC6123mk1 interfaceC6123mk3 = (InterfaceC6123mk1) obj8;
                    C3639dU c3639dU = (C3639dU) ((WU) obj4);
                    Context context2 = (Context) obj10;
                    AbstractC2904ai3.k(AbstractC5952m63.i(R.string.settings_core_adv_typing_human_label, c7639sQ2), ((Boolean) interfaceC6123mk3.getValue()).booleanValue(), new I3(6, c3639dU, interfaceC6123mk3, context2), AbstractC5952m63.i(R.string.settings_core_adv_typing_human_sub, c7639sQ2), null, false, "typing.human", c7639sQ2, 1572864, 48);
                    C2527Yh1 c2527Yh2 = C2527Yh1.b;
                    float f3 = 14;
                    AbstractC2904ai3.b(0, 2, c7639sQ2, null, AbstractC7896tN0.h(c2527Yh2, f3, c7639sQ2, R.string.settings_core_adv_typing_speed, c7639sQ2));
                    S72 s72 = (S72) obj5;
                    AbstractC3956ef0.a(Th3.j(c2527Yh2, "typing.speed", c7639sQ2), AbstractC8255ui.g(8), null, 0, 0, null, ZF2.m(356079327, c7639sQ2, new U4(0, c3639dU, (InterfaceC6123mk1) obj9, s72)), c7639sQ2, 1572912, 60);
                    AbstractC2904ai3.f(null, c7639sQ2, 0);
                    InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) obj7;
                    AbstractC2904ai3.k(AbstractC5952m63.i(R.string.settings_core_adv_typing_coding_label, c7639sQ2), ((Boolean) interfaceC6123mk4.getValue()).booleanValue(), new I3(7, c3639dU, interfaceC6123mk4, context2), AbstractC5952m63.i(R.string.settings_core_adv_typing_coding_sub, c7639sQ2), null, false, "typing.coding", c7639sQ2, 1572864, 48);
                    AbstractC2904ai3.b(0, 2, c7639sQ2, null, AbstractC7896tN0.h(c2527Yh2, f3, c7639sQ2, R.string.settings_core_adv_typing_apps, c7639sQ2));
                    InterfaceC6123mk1 interfaceC6123mk5 = (InterfaceC6123mk1) obj6;
                    IH.i((String) interfaceC6123mk5.getValue(), new G3(11, c3639dU, interfaceC6123mk5, s72), d.d(c2527Yh2, 1.0f), false, false, null, null, NN.a, null, null, null, null, null, false, null, null, null, false, 0, 0, null, AbstractC2904ai3.n(c7639sQ2), c7639sQ2, 12583296, 0, 0, 2097016);
                    AbstractC4857i13.a(c7639sQ2, d.f(c2527Yh2, 6));
                    String strI3 = AbstractC5952m63.i(R.string.settings_core_adv_typing_apps_note, c7639sQ2);
                    C4506gi.a.a();
                    DA2.b(strI3, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f), c7639sQ2, 0, 0, 65530);
                }
                return ug2;
            case 2:
                InterfaceC3385cX1 interfaceC3385cX1 = (InterfaceC3385cX1) obj;
                C7639sQ c7639sQ3 = (C7639sQ) obj2;
                int iIntValue = ((Number) obj3).intValue();
                if ((iIntValue & 14) == 0) {
                    iIntValue |= c7639sQ3.g(interfaceC3385cX1) ? 4 : 2;
                }
                if ((iIntValue & 91) == 18 && c7639sQ3.F()) {
                    c7639sQ3.V();
                } else {
                    InterfaceC2232Vl2 interfaceC2232Vl2 = (InterfaceC2232Vl2) obj6;
                    boolean z6 = ((C7847tB) interfaceC2232Vl2.getValue()).a || ((C7847tB) interfaceC2232Vl2.getValue()).b || ((Boolean) ((InterfaceC6123mk1) obj8).getValue()).booleanValue();
                    c7639sQ3.b0(579563025);
                    C3834eC c3834eC = (C3834eC) obj10;
                    if (c3834eC.a()) {
                        FW1 fw1 = (FW1) obj5;
                        boolean z7 = !(fw1 != null && fw1.c());
                        c7639sQ3.b0(579569504);
                        boolean z8 = c3834eC.h;
                        WU wu = (WU) obj4;
                        if (z7) {
                            AbstractC7956tb3.b(interfaceC3385cX1, AbstractC3409cc3.c(), AbstractC5952m63.j(R.string.toolsui_carrom_act_maya, new Object[]{"Maya"}, c7639sQ3), new JB(wu, 1), (!z8 || c3834eC.p || z6) ? false : true, AbstractC4532go0.v, c7639sQ3, (iIntValue & 14) | 196608, 0);
                        }
                        c7639sQ3.r(false);
                        c7639sQ3.b0(579578300);
                        if (z7) {
                            AbstractC7956tb3.b(interfaceC3385cX1, AbstractC9058xh3.a(), AbstractC5952m63.i(R.string.toolsui_carrom_act_suggest, c7639sQ3), new JB(wu, 2), z8 && !z6, null, c7639sQ3, iIntValue & 14, 16);
                        }
                        c7639sQ3.r(false);
                        C6986pz0 c6986pz0R2 = AbstractC6726p03.r();
                        String strI4 = AbstractC5952m63.i(R.string.toolsui_proom_act_resign, c7639sQ3);
                        c7639sQ3.b0(579587600);
                        Object objQ = c7639sQ3.Q();
                        c6536oI = c6536oI2;
                        if (objQ == c6536oI) {
                            objQ = new r((InterfaceC6123mk1) obj9, 29);
                            c7639sQ3.l0(objQ);
                        }
                        c7639sQ3.r(false);
                        AbstractC7956tb3.b(interfaceC3385cX1, c6986pz0R2, strI4, (InterfaceC0035Ai0) objQ, false, AbstractC4532go0.w, c7639sQ3, (iIntValue & 14) | 199680, 8);
                    } else {
                        c6536oI = c6536oI2;
                    }
                    int i4 = 0;
                    c7639sQ3.r(false);
                    C6986pz0 c6986pz0M = AbstractC6726p03.m();
                    String strI5 = AbstractC5952m63.i(R.string.toolsui_proom_act_chat, c7639sQ3);
                    c7639sQ3.b0(579592395);
                    Object objQ2 = c7639sQ3.Q();
                    if (objQ2 == c6536oI) {
                        objQ2 = new MB((InterfaceC6123mk1) obj7, i4);
                        c7639sQ3.l0(objQ2);
                    }
                    c7639sQ3.r(false);
                    AbstractC7956tb3.b(interfaceC3385cX1, c6986pz0M, strI5, (InterfaceC0035Ai0) objQ2, false, null, c7639sQ3, (iIntValue & 14) | 3072, 24);
                }
                return ug2;
            case 3:
                C7639sQ c7639sQ4 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ4.F()) {
                    c7639sQ4.V();
                } else {
                    c7639sQ4.b0(-645704265);
                    InterfaceC2232Vl2 interfaceC2232Vl3 = (InterfaceC2232Vl2) obj6;
                    if (((MA) interfaceC2232Vl3.getValue()).a) {
                        c7639sQ4.r(false);
                        C8387vC c8387vC = ((MA) interfaceC2232Vl3.getValue()).b;
                        c7639sQ4.b0(-645699817);
                        C1206Lp c1206Lp = C8289uq0.b0;
                        C2527Yh1 c2527Yh3 = C2527Yh1.b;
                        WU wu2 = (WU) obj4;
                        String str = (String) obj10;
                        if (c8387vC == null) {
                            c7639sQ4.b0(-645697401);
                            Object objQ3 = c7639sQ4.Q();
                            if (objQ3 == c6536oI2) {
                                List list = C4906iC.a;
                                objQ3 = C4906iC.b();
                                c7639sQ4.l0(objQ3);
                            }
                            c7639sQ4.r(false);
                            Eg3.a((C8387vC) objQ3, 0, null, false, C9616zn.k0, null, null, 0, null, AbstractC5952m63.i(R.string.toolsui_carrom_board_desc, c7639sQ4), null, c7639sQ4, 28088, 0, 1504);
                            Bb3.d(d.d(c2527Yh3, 1.0f), 0.0f, 0L, null, null, null, c1206Lp, ZF2.m(1398842415, c7639sQ4, new C0858Ig(str, (InterfaceC6123mk1) interfaceC2232Vl3, (C3639dU) wu2, 3)), c7639sQ4, 14155782, 62);
                            AbstractC4191fY0.d("carrom", null, c7639sQ4, 6);
                            if (((MA) interfaceC2232Vl3.getValue()).j + ((MA) interfaceC2232Vl3.getValue()).k > 0) {
                                AbstractC7956tb3.h(AbstractC5952m63.j(R.string.toolsui_carrom_record, new Object[]{String.valueOf(((MA) interfaceC2232Vl3.getValue()).j), String.valueOf(((MA) interfaceC2232Vl3.getValue()).k)}, c7639sQ4), null, false, false, null, null, c7639sQ4, 0, 62);
                            }
                            c7639sQ4.r(false);
                        } else {
                            c7639sQ4.r(false);
                            int i5 = ((MA) interfaceC2232Vl3.getValue()).c;
                            int i6 = 1 - ((MA) interfaceC2232Vl3.getValue()).c;
                            int iD = c8387vC.d(i6);
                            boolean zB = c8387vC.b();
                            int i7 = c8387vC.f;
                            boolean z9 = !zB && i7 == i6;
                            c7639sQ4.b0(-645664440);
                            if (((MA) interfaceC2232Vl3.getValue()).e && i7 == i6) {
                                strJ = AbstractC5952m63.j(R.string.toolsui_carrom_thinking, new Object[]{str}, c7639sQ4);
                                z2 = false;
                            } else {
                                z2 = false;
                                strJ = null;
                            }
                            c7639sQ4.r(z2);
                            AbstractC8785wg3.a((String) obj10, i6, iD, z9, strJ, false, c7639sQ4, 0, 32);
                            InterfaceC2611Zc1 interfaceC2611Zc1E = AbstractC1837Rr.e(C8289uq0.O, false);
                            int i8 = c7639sQ4.P;
                            AB1 ab1N4 = c7639sQ4.n();
                            InterfaceC3170bi1 interfaceC3170bi1C4 = AbstractC3172bi3.c(c7639sQ4, c2527Yh3);
                            InterfaceC5228jQ.g.getClass();
                            C4643hD0 c4643hD1 = C4962iQ.b;
                            if (!(c7639sQ4.a instanceof InterfaceC5041ii)) {
                                AbstractC2904ai3.m();
                                throw null;
                            }
                            c7639sQ4.f0();
                            if (c7639sQ4.O) {
                                c7639sQ4.m(c4643hD1);
                            } else {
                                c7639sQ4.o0();
                            }
                            Ve3.g(c7639sQ4, C4962iQ.f, interfaceC2611Zc1E);
                            Ve3.g(c7639sQ4, C4962iQ.e, ab1N4);
                            MP mp5 = C4962iQ.g;
                            if (c7639sQ4.O || !AbstractC2894ag3.b(c7639sQ4.Q(), Integer.valueOf(i8))) {
                                AbstractC6494o8.n(i8, c7639sQ4, i8, mp5);
                            }
                            Ve3.g(c7639sQ4, C4962iQ.d, interfaceC3170bi1C4);
                            b bVar = b.a;
                            C7147qa2 c7147qa2 = ((MA) interfaceC2232Vl3.getValue()).i;
                            InterfaceC6123mk1 interfaceC6123mk6 = (InterfaceC6123mk1) obj8;
                            boolean z10 = ((MA) interfaceC2232Vl3.getValue()).a() && !((Boolean) interfaceC6123mk6.getValue()).booleanValue();
                            C5976mC c5976mC = new C5976mC((C3639dU) wu2, 0);
                            C6879pa2 c6879pa2 = ((MA) interfaceC2232Vl3.getValue()).f;
                            C6879pa2 c6879pa3 = ((MA) interfaceC2232Vl3.getValue()).g;
                            String strI6 = AbstractC5952m63.i(R.string.toolsui_carrom_board_desc, c7639sQ4);
                            c7639sQ4.b0(1081693270);
                            Object objQ4 = c7639sQ4.Q();
                            if (objQ4 == c6536oI2) {
                                objQ4 = new C7540s3(interfaceC6123mk6, 15);
                                c7639sQ4.l0(objQ4);
                            }
                            c7639sQ4.r(false);
                            Eg3.a(c8387vC, i5, c7147qa2, z10, c5976mC, null, c6879pa2, i6, c6879pa3, strI6, (InterfaceC0139Bi0) objQ4, c7639sQ4, 520, 6, 32);
                            AbstractC8785wg3.b(((MA) interfaceC2232Vl3.getValue()).i, bVar.a(), c7639sQ4, 8);
                            c7639sQ4.r(true);
                            AbstractC8785wg3.a((String) obj5, i5, c8387vC.d(i5), !c8387vC.b() && i7 == i5, null, false, c7639sQ4, 0, 48);
                            if (c8387vC.b()) {
                                c7639sQ4.b0(1460086102);
                                c7639sQ4.r(false);
                                strJ2 = null;
                            } else if (((Boolean) interfaceC6123mk6.getValue()).booleanValue()) {
                                strJ2 = PU1.c(c7639sQ4, -645636170, R.string.toolsui_carrom_rolling, c7639sQ4, false);
                            } else if (((MA) interfaceC2232Vl3.getValue()).e && i7 == i5) {
                                c7639sQ4.b0(-645633220);
                                strJ2 = AbstractC5952m63.j(R.string.toolsui_carrom_thinking, new Object[]{str}, c7639sQ4);
                                c7639sQ4.r(false);
                            } else if (i7 == i5) {
                                c7639sQ4.b0(-645630482);
                                strJ2 = AbstractC5952m63.i(R.string.toolsui_carrom_turn_mine, c7639sQ4) + " · " + AbstractC5952m63.i(R.string.toolsui_carrom_how, c7639sQ4);
                                c7639sQ4.r(false);
                            } else {
                                c7639sQ4.b0(-645626564);
                                strJ2 = AbstractC5952m63.j(R.string.toolsui_carrom_turn_her, new Object[]{str}, c7639sQ4);
                                c7639sQ4.r(false);
                            }
                            if (c8387vC.b()) {
                                C7147qa2 c7147qa3 = ((MA) interfaceC2232Vl3.getValue()).i;
                                lValueOf = Long.valueOf(c7147qa3 != null ? c7147qa3.a : -1L);
                            } else {
                                lValueOf = null;
                            }
                            int i9 = c8387vC.g;
                            EnumC8377v92 enumC8377v92 = i9 == i5 ? EnumC8377v92.h0 : EnumC8377v92.i0;
                            C7147qa2 c7147qa4 = ((MA) interfaceC2232Vl3.getValue()).i;
                            AbstractC4738ha3.a(lValueOf, enumC8377v92, c7147qa4 != null ? c7147qa4.a() : 0L, c7639sQ4, 0);
                            Bb3.d(d.d(c2527Yh3, 1.0f), 0.0f, 0L, null, null, AbstractC8255ui.g(4), c1206Lp, ZF2.m(882404289, c7639sQ4, new UB(strJ2, c8387vC, i5, (String) obj10, (InterfaceC6123mk1) interfaceC2232Vl3, 1)), c7639sQ4, 14352390, 30);
                            if (c8387vC.b()) {
                                c7639sQ4.b0(1461312649);
                                if (i9 == i5) {
                                    strJ3 = PU1.c(c7639sQ4, -645595726, R.string.toolsui_carrom_won, c7639sQ4, false);
                                } else {
                                    c7639sQ4.b0(-645594152);
                                    strJ3 = AbstractC5952m63.j(R.string.toolsui_carrom_lost, new Object[]{str}, c7639sQ4);
                                    c7639sQ4.r(false);
                                }
                                AbstractC7956tb3.d(strJ3, AbstractC6726p03.s(), i9 == i5, null, AbstractC5952m63.j(R.string.toolsui_carrom_record, new Object[]{String.valueOf(((MA) interfaceC2232Vl3.getValue()).j), String.valueOf(((MA) interfaceC2232Vl3.getValue()).k)}, c7639sQ4), ZF2.m(419171839, c7639sQ4, new C3698dh((InterfaceC6123mk1) obj9, 5)), c7639sQ4, 196608, 8);
                                c7639sQ4.r(false);
                            } else {
                                c7639sQ4.b0(1461853847);
                                AbstractC7956tb3.a(null, ZF2.m(848058078, c7639sQ4, new C6780pC((String) obj10, ((MA) interfaceC2232Vl3.getValue()).e || ((Boolean) interfaceC6123mk6.getValue()).booleanValue(), (C3639dU) wu2, (InterfaceC6123mk1) interfaceC2232Vl3, (InterfaceC6123mk1) obj9, (InterfaceC6123mk1) obj7, 0)), c7639sQ4, 48);
                                c7639sQ4.r(false);
                            }
                        }
                    } else {
                        AbstractC7956tb3.p(null, c7639sQ4, 0);
                        c7639sQ4.r(false);
                    }
                }
                return ug2;
            case 4:
                return c(obj, obj2, obj3);
            case 5:
                return e(obj, obj2, obj3);
            case 6:
                return f(obj, obj2, obj3);
            case 7:
                return h(obj, obj2, obj3);
            case 8:
                C7639sQ c7639sQ5 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ5.F()) {
                    c7639sQ5.V();
                } else {
                    List<C0908Is1> list2 = (List) obj5;
                    String str2 = (String) obj4;
                    if ((list2 instanceof Collection) && list2.isEmpty()) {
                        z3 = true;
                    } else {
                        Iterator it = list2.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z3 = true;
                            } else if (AbstractC2894ag3.b(((C0908Is1) it.next()).a.a, str2)) {
                                z3 = false;
                            }
                        }
                    }
                    InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) obj6;
                    AbstractC6827pN2.e("Hunter TTS", z3, new C2397Xb((Context) obj10, (KF0) interfaceC0035Ai0, (InterfaceC6123mk1) obj8, (InterfaceC6123mk1) obj9, (InterfaceC6123mk1) obj7, 10), c7639sQ5, 6);
                    for (C0908Is1 c0908Is1 : list2) {
                        C7325rE1 c7325rE1 = c0908Is1.a;
                        AbstractC6827pN2.e(c7325rE1.b, AbstractC2894ag3.b(c7325rE1.a, str2), new C6727p1((Context) obj10, c0908Is1, (KF0) interfaceC0035Ai0, (InterfaceC6123mk1) obj8, (InterfaceC6123mk1) obj9, (InterfaceC6123mk1) obj7), c7639sQ5, 0);
                    }
                }
                return ug2;
            case 9:
                return l(obj, obj2, obj3);
            case 10:
                return m(obj, obj2, obj3);
            case 11:
                return n(obj, obj2, obj3);
            case 12:
                return o(obj, obj2, obj3);
            case TYPE_UINT32_VALUE:
                return p(obj, obj2, obj3);
            default:
                C7639sQ c7639sQ6 = (C7639sQ) obj2;
                if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ6.F()) {
                    c7639sQ6.V();
                    return ug2;
                }
                AbstractC2904ai3.b(0, 2, c7639sQ6, null, AbstractC5952m63.i(R.string.settings_safety_touchguard_photos_label, c7639sQ6));
                C8322uy1 c8322uy1 = (C8322uy1) obj6;
                String strH2 = AbstractC5952m63.h(R.plurals.settings_safety_touchguard_photos_count, c8322uy1.h(), new Object[]{String.valueOf(c8322uy1.h())}, c7639sQ6);
                ZA2 za2B3 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                C4506gi c4506gi3 = C4506gi.a;
                c4506gi3.a();
                DA2.b(strH2, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B3, c7639sQ6, 0, 0, 65530);
                float fH = c8322uy1.h();
                C7875tI c7875tI = new C7875tI(0.0f, 6.0f);
                C0637Gc2 c0637Gc2 = C0637Gc2.a;
                c4506gi3.a();
                long j = C4506gi.c().k;
                c4506gi3.a();
                C0117Bc2 c0117Bc2C = C0637Gc2.c(j, C4506gi.c().k, 0L, 0L, 0L, c7639sQ6, 1020);
                c7639sQ6.b0(237963168);
                Object objQ5 = c7639sQ6.Q();
                if (objQ5 == c6536oI2) {
                    objQ5 = new C0030Ah(11, c8322uy1);
                    c7639sQ6.l0(objQ5);
                }
                c7639sQ6.r(false);
                FD2 fd2 = (FD2) obj10;
                AbstractC1364Nc2.a(fH, (InterfaceC0139Bi0) objQ5, null, false, c7875tI, 5, new DD2(fd2, c8322uy1, 0), c0117Bc2C, null, c7639sQ6, 196656, 268);
                AbstractC2904ai3.f(null, c7639sQ6, 0);
                AbstractC2904ai3.b(0, 2, c7639sQ6, null, AbstractC5952m63.i(R.string.settings_safety_touchguard_siren_label, c7639sQ6));
                C8322uy1 c8322uy2 = (C8322uy1) obj5;
                if (c8322uy2.h() <= 0) {
                    strC = PU1.c(c7639sQ6, 237981446, R.string.settings_safety_touchguard_siren_off, c7639sQ6, false);
                } else {
                    c7639sQ6.b0(237984258);
                    String strJ4 = AbstractC5952m63.j(R.string.settings_safety_touchguard_siren_on, new Object[]{String.valueOf(c8322uy2.h()), "7"}, c7639sQ6);
                    c7639sQ6.r(false);
                    strC = strJ4;
                }
                ZA2 za2B4 = C6536oI.b0(13.0f, 18.0f, C1794Rg0.T, 0.0f);
                c4506gi3.a();
                DA2.b(strC, null, C4506gi.c().q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, za2B4, c7639sQ6, 0, 0, 65530);
                float fH2 = c8322uy2.h();
                C7875tI c7875tI2 = new C7875tI(0.0f, 120.0f);
                c4506gi3.a();
                long j2 = C4506gi.c().k;
                c4506gi3.a();
                C0117Bc2 c0117Bc2C2 = C0637Gc2.c(j2, C4506gi.c().k, 0L, 0L, 0L, c7639sQ6, 1020);
                c7639sQ6.b0(237996994);
                Object objQ6 = c7639sQ6.Q();
                if (objQ6 == c6536oI2) {
                    objQ6 = new C0030Ah(12, c8322uy2);
                    c7639sQ6.l0(objQ6);
                }
                c7639sQ6.r(false);
                AbstractC1364Nc2.a(fH2, (InterfaceC0139Bi0) objQ6, null, false, c7875tI2, 0, new DD2(fd2, c8322uy2, 1), c0117Bc2C2, null, c7639sQ6, 48, 300);
                AbstractC2904ai3.f(null, c7639sQ6, 0);
                InterfaceC6123mk1 interfaceC6123mk7 = (InterfaceC6123mk1) obj8;
                AbstractC2904ai3.k(AbstractC5952m63.i(R.string.settings_safety_touchguard_warn_first_label, c7639sQ6), ((Boolean) interfaceC6123mk7.getValue()).booleanValue(), new CD2(fd2, interfaceC6123mk7, 2), AbstractC5952m63.i(R.string.settings_safety_touchguard_warn_first_sub, c7639sQ6), null, false, "touch_guard.warn_first", c7639sQ6, 1572864, 48);
                AbstractC2904ai3.f(null, c7639sQ6, 0);
                InterfaceC6123mk1 interfaceC6123mk8 = (InterfaceC6123mk1) obj9;
                AbstractC2904ai3.k(AbstractC5952m63.i(R.string.settings_safety_touchguard_relock_label, c7639sQ6), ((Boolean) interfaceC6123mk8.getValue()).booleanValue(), new CD2(fd2, interfaceC6123mk8, 3), AbstractC5952m63.i(R.string.settings_safety_touchguard_relock_sub, c7639sQ6), null, false, "touch_guard.relock", c7639sQ6, 1572864, 48);
                AbstractC2904ai3.f(null, c7639sQ6, 0);
                InterfaceC6123mk1 interfaceC6123mk9 = (InterfaceC6123mk1) obj7;
                AbstractC2904ai3.k(AbstractC5952m63.i(R.string.settings_safety_touchguard_torch_label, c7639sQ6), ((Boolean) interfaceC6123mk9.getValue()).booleanValue(), new CD2(fd2, interfaceC6123mk9, 4), AbstractC5952m63.i(R.string.settings_safety_touchguard_torch_sub, c7639sQ6), null, false, "touch_guard.torch", c7639sQ6, 1572864, 48);
                AbstractC2904ai3.f(null, c7639sQ6, 0);
                InterfaceC6123mk1 interfaceC6123mk10 = (InterfaceC6123mk1) obj4;
                AbstractC2904ai3.k(AbstractC5952m63.j(R.string.settings_safety_touchguard_alert_label, new Object[]{"3"}, c7639sQ6), ((Boolean) interfaceC6123mk10.getValue()).booleanValue(), new CD2(fd2, interfaceC6123mk10, 5), AbstractC5952m63.i(R.string.settings_safety_touchguard_alert_sub, c7639sQ6), null, false, "touch_guard.alert", c7639sQ6, 1572864, 48);
                return ug2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7530s1(C5625ku c5625ku, C9644zu c9644zu, FT ft, List list, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(3);
        this.P = 10;
        this.S = c5625ku;
        this.T = c9644zu;
        this.U = ft;
        this.V = list;
        this.W = c8322uy1;
        this.R = interfaceC6123mk1;
        this.Q = interfaceC6123mk2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7530s1(C7328rF0 c7328rF0, C3639dU c3639dU, Context context, S72 s72, C1591Ph1 c1591Ph1, AtomicBoolean atomicBoolean, C1591Ph1 c1591Ph2) {
        super(3);
        this.P = 13;
        this.Q = c7328rF0;
        this.R = c3639dU;
        this.S = context;
        this.T = s72;
        this.U = c1591Ph1;
        this.V = atomicBoolean;
        this.W = c1591Ph2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7530s1(InterfaceC6123mk1 interfaceC6123mk1, C3639dU c3639dU, Context context, InterfaceC6123mk1 interfaceC6123mk2, S72 s72, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4) {
        super(3);
        this.P = 1;
        this.Q = interfaceC6123mk1;
        this.R = c3639dU;
        this.S = context;
        this.T = interfaceC6123mk2;
        this.V = s72;
        this.U = interfaceC6123mk3;
        this.W = interfaceC6123mk4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7530s1(InterfaceC6123mk1 interfaceC6123mk1, BU0 bu0, InterfaceC6123mk1 interfaceC6123mk2, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk3, Context context, InterfaceC0139Bi0 interfaceC0139Bi0) {
        super(3);
        this.P = 5;
        this.Q = interfaceC6123mk1;
        this.U = bu0;
        this.V = interfaceC6123mk2;
        this.W = c8322uy1;
        this.T = interfaceC6123mk3;
        this.S = context;
        this.R = interfaceC0139Bi0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7530s1(InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7) {
        super(3);
        this.P = 9;
        this.Q = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.S = interfaceC6123mk4;
        this.V = interfaceC6123mk5;
        this.R = interfaceC6123mk6;
        this.W = interfaceC6123mk7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7530s1(C8322uy1 c8322uy1, FD2 fd2, C8322uy1 c8322uy2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4) {
        super(3);
        this.P = 14;
        this.W = c8322uy1;
        this.S = fd2;
        this.V = c8322uy2;
        this.Q = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.R = interfaceC6123mk4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7530s1(C8201uW1 c8201uW1, SF1 sf1, C3166bh2 c3166bh2, C8201uW1 c8201uW2, C3639dU c3639dU, C3166bh2 c3166bh3, C5730lH1 c5730lH1) {
        super(3);
        this.P = 11;
        this.S = c8201uW1;
        this.Q = sf1;
        this.T = c3166bh2;
        this.U = c8201uW2;
        this.R = c3639dU;
        this.V = c3166bh3;
        this.W = c5730lH1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7530s1(Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6268nI interfaceC6268nI, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, C3639dU c3639dU, C8322uy1 c8322uy1) {
        super(3);
        this.P = 0;
        this.S = context;
        this.Q = interfaceC6123mk1;
        this.V = interfaceC6268nI;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
        this.R = c3639dU;
        this.W = c8322uy1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7530s1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Serializable serializable, Object obj6, int i) {
        super(3);
        this.P = i;
        this.S = obj;
        this.Q = obj2;
        this.T = obj3;
        this.U = obj4;
        this.V = obj5;
        this.R = serializable;
        this.W = obj6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7530s1(String str, String str2, InterfaceC6123mk1 interfaceC6123mk1, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4) {
        super(3);
        this.P = 3;
        this.S = str;
        this.V = str2;
        this.W = interfaceC6123mk1;
        this.R = c3639dU;
        this.Q = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
        this.U = interfaceC6123mk4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7530s1(List list, String str, Context context, KF0 kf0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(3);
        this.P = 8;
        this.V = list;
        this.R = str;
        this.S = context;
        this.W = kf0;
        this.Q = interfaceC6123mk1;
        this.T = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
    }
}
