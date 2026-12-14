package defpackage;

import android.content.Context;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.d;
import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: ui0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8256ui0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ InterfaceC0035Ai0 P;
    public final /* synthetic */ InterfaceC0035Ai0 Q;
    public final /* synthetic */ InterfaceC0139Bi0 R;
    public final /* synthetic */ InterfaceC2232Vl2 S;
    public final /* synthetic */ C5730lH1 T;
    public final /* synthetic */ InterfaceC2232Vl2 U;
    public final /* synthetic */ InterfaceC2232Vl2 V;
    public final /* synthetic */ InterfaceC2232Vl2 W;
    public final /* synthetic */ WU X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ Context Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;
    public final /* synthetic */ InterfaceC6123mk1 b0;
    public final /* synthetic */ InterfaceC6123mk1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8256ui0(InterfaceC0035Ai0 interfaceC0035Ai0, TZ0 tz0, BZ0 bz0, InterfaceC6123mk1 interfaceC6123mk1, C5730lH1 c5730lH1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk5, Context context, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC6123mk1 interfaceC6123mk7, InterfaceC6123mk1 interfaceC6123mk8, InterfaceC6123mk1 interfaceC6123mk9) {
        super(3);
        this.P = interfaceC0035Ai0;
        this.Q = tz0;
        this.R = bz0;
        this.S = interfaceC6123mk1;
        this.T = c5730lH1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
        this.W = interfaceC6123mk4;
        this.X = c3639dU;
        this.Y = interfaceC6123mk5;
        this.Z = context;
        this.a0 = interfaceC6123mk6;
        this.b0 = interfaceC6123mk7;
        this.c0 = interfaceC6123mk8;
        this.d0 = interfaceC6123mk9;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0367  */
    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) throws Throwable {
        InterfaceC6123mk1 interfaceC6123mk1;
        WU wu;
        InterfaceC2232Vl2 interfaceC2232Vl2;
        Object obj4;
        C7639sQ c7639sQ;
        String str;
        Object next;
        boolean z;
        char c;
        int i = 0;
        C7639sQ c7639sQ2 = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ2.F()) {
            c7639sQ2.V();
        } else {
            AbstractC9564zb3.f(0, c7639sQ2, this.P, null, AbstractC5952m63.i(R.string.toolsui_play_friends_title, c7639sQ2), AbstractC5952m63.i(R.string.toolsui_gz_back, c7639sQ2));
            HF1 hf1 = (HF1) this.S.getValue();
            C5730lH1 c5730lH1 = this.T;
            Throwable th = null;
            AbstractC6622oc3.a(hf1, new C7185qi0(c5730lH1, i), null, c7639sQ2, 0);
            FW1 fw1 = (FW1) this.U.getValue();
            InterfaceC2232Vl2 interfaceC2232Vl3 = this.V;
            if (fw1 == null || fw1.h != GW1.PLAYING) {
                fw1 = null;
            } else {
                XI1 xi1 = ((C5998mH1) interfaceC2232Vl3.getValue()).a;
                String str2 = xi1 != null ? xi1.a : null;
                if (str2 == null) {
                    str2 = "";
                }
                if (fw1.e(str2)) {
                    fw1 = null;
                }
            }
            c7639sQ2.b0(677353132);
            if (fw1 != null) {
                String str3 = fw1.b;
                AbstractC8492vb3.g(str3, AbstractC5952m63.j(R.string.toolsui_play_room_open, new Object[]{AbstractC6622oc3.h(str3, c7639sQ2)}, c7639sQ2), AbstractC6552oM.Q(fw1.c, " / ", null, null, C3169bi0.T, 30), this.Q, null, c7639sQ2, 0);
            }
            c7639sQ2.r(false);
            c7639sQ2.b0(677363933);
            InterfaceC2232Vl2 interfaceC2232Vl4 = this.W;
            boolean z2 = !((List) interfaceC2232Vl4.getValue()).isEmpty();
            WU wu2 = this.X;
            InterfaceC6123mk1 interfaceC6123mk2 = this.Y;
            if (z2) {
                interfaceC6123mk1 = interfaceC6123mk2;
                wu = wu2;
                interfaceC2232Vl2 = interfaceC2232Vl4;
                AbstractC8492vb3.j(AbstractC5952m63.i(R.string.toolsui_play_invites, c7639sQ2), null, null, null, c7639sQ2, 0, 14);
                for (ED0 ed0 : (List) interfaceC2232Vl2.getValue()) {
                    TZ0 tz0 = (TZ0) this.Q;
                    C3639dU c3639dU = (C3639dU) wu;
                    C5730lH1 c5730lH2 = this.T;
                    InterfaceC6123mk1 interfaceC6123mk3 = this.Y;
                    V93.f(ed0, new C2397Xb((Object) ed0, (Object) c5730lH2, (HH0) tz0, (Object) c3639dU, interfaceC6123mk3, 6), new C7720si0(ed0, c5730lH2, c3639dU, interfaceC6123mk3, 0), new C7720si0(ed0, c5730lH2, c3639dU, interfaceC6123mk3, 1), new C7988ti0(c5730lH2, ed0, i), tz0, c7639sQ2, 0);
                    V93.e(interfaceC6123mk1, "inv:" + ed0.a, c7639sQ2);
                    th = th;
                }
            } else {
                interfaceC6123mk1 = interfaceC6123mk2;
                wu = wu2;
                interfaceC2232Vl2 = interfaceC2232Vl4;
            }
            Throwable th2 = th;
            c7639sQ2.r(false);
            AbstractC8492vb3.j(AbstractC5952m63.i(R.string.toolsui_play_me, c7639sQ2), null, null, null, c7639sQ2, 0, 14);
            C2527Yh1 c2527Yh1 = C2527Yh1.b;
            float f = 8;
            float f2 = 1.0f;
            Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, AbstractC8255ui.g(f), null, ZF2.m(-100032041, c7639sQ2, new C8880x3((InterfaceC6123mk1) interfaceC2232Vl3, this.Z, this.a0, interfaceC6123mk1, 13)), c7639sQ2, 12779526, 94);
            Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, null, ZF2.m(-968215154, c7639sQ2, new C4064f4(9, this.b0, c5730lH1)), c7639sQ2, 12582918, 126);
            C7639sQ c7639sQ3 = c7639sQ2;
            AbstractC8492vb3.j(AbstractC5952m63.i(R.string.toolsui_play_add, c7639sQ3), null, null, null, c7639sQ3, 0, 14);
            c7639sQ3.b0(677489632);
            Object objQ = c7639sQ3.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (objQ == c6536oI) {
                objQ = T03.h("", H53.Y);
                c7639sQ3.l0(objQ);
            }
            InterfaceC6123mk1 interfaceC6123mk4 = (InterfaceC6123mk1) objQ;
            c7639sQ3.r(false);
            C3118bX1 c3118bX1B = AbstractC2850aX1.b(AbstractC8255ui.g(f), C8289uq0.Y, c7639sQ3, 54);
            int i2 = c7639sQ3.P;
            AB1 ab1N = c7639sQ3.n();
            InterfaceC3170bi1 interfaceC3170bi1C = AbstractC3172bi3.c(c7639sQ3, c2527Yh1);
            InterfaceC5228jQ.g.getClass();
            C4643hD0 c4643hD0 = C4962iQ.b;
            if (!(c7639sQ3.a instanceof InterfaceC5041ii)) {
                AbstractC2904ai3.m();
                throw th2;
            }
            c7639sQ3.f0();
            if (c7639sQ3.O) {
                c7639sQ3.m(c4643hD0);
            } else {
                c7639sQ3.o0();
            }
            Ve3.g(c7639sQ3, C4962iQ.f, c3118bX1B);
            Ve3.g(c7639sQ3, C4962iQ.e, ab1N);
            MP mp = C4962iQ.g;
            if (c7639sQ3.O || !AbstractC2894ag3.b(c7639sQ3.Q(), Integer.valueOf(i2))) {
                AbstractC6494o8.n(i2, c7639sQ3, i2, mp);
            }
            Ve3.g(c7639sQ3, C4962iQ.d, interfaceC3170bi1C);
            String str4 = (String) interfaceC6123mk4.getValue();
            c7639sQ3.b0(-1236346185);
            Object objQ2 = c7639sQ3.Q();
            if (objQ2 == c6536oI) {
                objQ2 = new C1770Ra0(interfaceC6123mk4, 4);
                c7639sQ3.l0(objQ2);
            }
            InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ2;
            c7639sQ3.r(false);
            String strI = AbstractC5952m63.i(R.string.toolsui_play_add_hint, c7639sQ3);
            if (1.0f <= 0.0d) {
                throw new IllegalArgumentException("invalid weight 1.0; must be greater than zero".toString());
            }
            C3639dU c3639dU2 = (C3639dU) wu;
            C6536oI c6536oI2 = c6536oI;
            AbstractC9564zb3.c(str4, interfaceC0139Bi0, strI, new LayoutWeightElement(AbstractC9316yf3.e(1.0f, Float.MAX_VALUE), true), null, 0, new C6113mi0(interfaceC6123mk4, c5730lH1, c3639dU2, interfaceC6123mk1, 0), c7639sQ3, 48, 48);
            float f3 = 16;
            Bb3.f(AbstractC5952m63.i(R.string.toolsui_play_add_button, c7639sQ3), new C6113mi0(interfaceC6123mk4, c5730lH1, c3639dU2, interfaceC6123mk1, 1), AbstractC4532go0.l, d.h(c2527Yh1, AbstractC0039Aj0.W0, 0.0f, 2), !AbstractC8011tn2.o((String) interfaceC6123mk4.getValue()), false, new C2175Ux1(f3, f, f3, f), c7639sQ3, 1576320, 32);
            c7639sQ3.r(true);
            C5911ly1 c5911ly1 = (C5911ly1) interfaceC6123mk1.getValue();
            if (c5911ly1 == null || !AbstractC2894ag3.b(c5911ly1.O, "add")) {
                obj4 = th2;
            } else {
                boolean z3 = c5911ly1.P instanceof QF1;
                obj4 = c5911ly1;
                if (!z3) {
                    obj4 = th2;
                }
            }
            c7639sQ3.b0(677519859);
            if (obj4 != null) {
                AbstractC9564zb3.d(AbstractC5952m63.i(R.string.toolsui_play_add_sent, c7639sQ3), null, false, c7639sQ3, 0, 6);
            }
            c7639sQ3.r(false);
            V93.e(interfaceC6123mk1, "add", c7639sQ3);
            List list = ((C5998mH1) interfaceC2232Vl3.getValue()).c;
            ArrayList arrayList = new ArrayList();
            for (Object obj5 : list) {
                if (!((C5042ii0) obj5).c) {
                    arrayList.add(obj5);
                }
            }
            List list2 = ((C5998mH1) interfaceC2232Vl3.getValue()).c;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj6 : list2) {
                if (((C5042ii0) obj6).c) {
                    arrayList2.add(obj6);
                }
            }
            c7639sQ3.b0(677529434);
            if ((!arrayList.isEmpty()) || (!arrayList2.isEmpty())) {
                AbstractC8492vb3.j(AbstractC5952m63.i(R.string.toolsui_play_requests, c7639sQ3), null, null, null, c7639sQ3, 0, 14);
                c7639sQ3.b0(677533610);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Bb3.d(d.d(c2527Yh1, f2), 0.0f, 0L, null, null, AbstractC8255ui.g(f), null, ZF2.m(1767584203, c7639sQ3, new C8880x3((C5042ii0) it.next(), c5730lH1, c3639dU2, interfaceC6123mk1, 11)), c7639sQ3, 12779526, 94);
                    c7639sQ3 = c7639sQ3;
                    arrayList2 = arrayList2;
                    f2 = 1.0f;
                }
                c7639sQ = c7639sQ3;
                c7639sQ.r(false);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, null, ZF2.m(7056002, c7639sQ, new C3410cd((C5042ii0) it2.next(), 9)), c7639sQ, 12582918, 126);
                }
            } else {
                c7639sQ = c7639sQ3;
            }
            c7639sQ.r(false);
            AbstractC8492vb3.j(AbstractC5952m63.i(R.string.toolsui_play_friends, c7639sQ), null, null, null, c7639sQ, 0, 14);
            c7639sQ.b0(677568592);
            if (((C5998mH1) interfaceC2232Vl3.getValue()).b.isEmpty()) {
                AbstractC9564zb3.d(AbstractC5952m63.i(R.string.toolsui_play_friends_empty, c7639sQ), null, false, c7639sQ, 0, 6);
            }
            c7639sQ.r(false);
            c7639sQ.b0(677572893);
            for (C3971ei0 c3971ei0 : AbstractC6552oM.k0(((C5998mH1) interfaceC2232Vl3.getValue()).b, B52.b(C3169bi0.R, C3169bi0.S))) {
                F00 f00 = (F00) ((C5998mH1) interfaceC2232Vl3.getValue()).e.get(c3971ei0.a);
                int i3 = f00 != null ? f00.c : 0;
                Iterator it3 = ((List) interfaceC2232Vl2.getValue()).iterator();
                while (true) {
                    boolean zHasNext = it3.hasNext();
                    str = c3971ei0.a;
                    if (!zHasNext) {
                        next = th2;
                        break;
                    }
                    next = it3.next();
                    ED0 ed1 = (ED0) next;
                    if (ed1.c && AbstractC2894ag3.b(ed1.d.a, str) && !ed1.f.P) {
                        break;
                    }
                }
                ED0 ed2 = (ED0) next;
                c7639sQ.b0(677583185);
                InterfaceC0139Bi0 interfaceC0139Bi1 = this.R;
                boolean zG = c7639sQ.g(interfaceC0139Bi1) | c7639sQ.g(c3971ei0);
                Object objQ3 = c7639sQ.Q();
                C6536oI c6536oI3 = c6536oI2;
                if (zG || objQ3 == c6536oI3) {
                    objQ3 = new C1458Oa0(3, (BZ0) interfaceC0139Bi1, c3971ei0);
                    c7639sQ.l0(objQ3);
                }
                InterfaceC0035Ai0 interfaceC0035Ai0 = (InterfaceC0035Ai0) objQ3;
                c7639sQ.r(false);
                c7639sQ.b0(677584624);
                boolean zG2 = c7639sQ.g(c3971ei0);
                Object objQ4 = c7639sQ.Q();
                if (zG2 || objQ4 == c6536oI3) {
                    z = false;
                    objQ4 = new C6917pi0(c3971ei0, this.c0, 0);
                    c7639sQ.l0(objQ4);
                } else {
                    z = false;
                }
                InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) objQ4;
                c7639sQ.r(z);
                c7639sQ.b0(677586044);
                boolean zG3 = c7639sQ.g(c3971ei0);
                Object objQ5 = c7639sQ.Q();
                InterfaceC6123mk1 interfaceC6123mk5 = this.d0;
                if (zG3 || objQ5 == c6536oI3) {
                    objQ5 = new C6917pi0(c3971ei0, interfaceC6123mk5, 1);
                    c7639sQ.l0(objQ5);
                }
                InterfaceC0035Ai0 interfaceC0035Ai2 = (InterfaceC0035Ai0) objQ5;
                c7639sQ.r(false);
                c7639sQ.b0(677587803);
                boolean zG4 = c7639sQ.g(c3971ei0);
                Object objQ6 = c7639sQ.Q();
                if (zG4 || objQ6 == c6536oI3) {
                    c = 2;
                    objQ6 = new C6917pi0(c3971ei0, interfaceC6123mk5, 2);
                    c7639sQ.l0(objQ6);
                } else {
                    c = 2;
                }
                c7639sQ.r(false);
                V93.c(c3971ei0, i3, ed2, interfaceC0035Ai0, interfaceC0035Ai1, interfaceC0035Ai2, (InterfaceC0035Ai0) objQ6, c7639sQ, 0);
                V93.e(interfaceC6123mk1, "friend:" + str, c7639sQ);
                c6536oI2 = c6536oI3;
            }
            c7639sQ.r(false);
            if (!((C5998mH1) interfaceC2232Vl3.getValue()).d.isEmpty()) {
                AbstractC8492vb3.j(AbstractC5952m63.i(R.string.toolsui_play_blocked, c7639sQ), null, null, null, c7639sQ, 0, 14);
                Iterator it4 = ((C5998mH1) interfaceC2232Vl3.getValue()).d.iterator();
                while (it4.hasNext()) {
                    Bb3.d(d.d(c2527Yh1, 1.0f), 0.0f, 0L, null, null, null, null, ZF2.m(-1123513907, c7639sQ, new C8880x3((XI1) it4.next(), c5730lH1, c3639dU2, interfaceC6123mk1, 12)), c7639sQ, 12582918, 126);
                }
            }
        }
        return UG2.a;
    }
}
