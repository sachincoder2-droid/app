package defpackage;

import com.getmaya.android.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: Hj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0767Hj0 extends HH0 implements InterfaceC0659Gi0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ int Q;
    public final /* synthetic */ InterfaceC0035Ai0 R;
    public final /* synthetic */ InterfaceC0035Ai0 S;
    public final /* synthetic */ InterfaceC0035Ai0 T;
    public final /* synthetic */ List U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC0139Bi0 W;
    public final /* synthetic */ InterfaceC0035Ai0 X;
    public final /* synthetic */ InterfaceC0035Ai0 Y;
    public final /* synthetic */ InterfaceC0035Ai0 Z;
    public final /* synthetic */ InterfaceC0035Ai0 a0;
    public final /* synthetic */ InterfaceC0139Bi0 b0;
    public final /* synthetic */ InterfaceC2232Vl2 c0;
    public final /* synthetic */ InterfaceC2232Vl2 d0;
    public final /* synthetic */ C5730lH1 e0;
    public final /* synthetic */ InterfaceC6123mk1 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0767Hj0(boolean z, int i, TZ0 tz0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, List list, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC0139Bi0 interfaceC0139Bi0, TZ0 tz1, InterfaceC0035Ai0 interfaceC0035Ai2, InterfaceC0035Ai0 interfaceC0035Ai3, InterfaceC0035Ai0 interfaceC0035Ai4, InterfaceC0139Bi0 interfaceC0139Bi1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, C5730lH1 c5730lH1, InterfaceC6123mk1 interfaceC6123mk4) {
        super(3);
        this.P = z;
        this.Q = i;
        this.R = tz0;
        this.S = interfaceC0035Ai0;
        this.T = interfaceC0035Ai1;
        this.U = list;
        this.V = interfaceC6123mk1;
        this.W = interfaceC0139Bi0;
        this.X = tz1;
        this.Y = interfaceC0035Ai2;
        this.Z = interfaceC0035Ai3;
        this.a0 = interfaceC0035Ai4;
        this.b0 = interfaceC0139Bi1;
        this.c0 = interfaceC6123mk2;
        this.d0 = interfaceC6123mk3;
        this.e0 = c5730lH1;
        this.f0 = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0659Gi0
    public final Object i(Object obj, Object obj2, Object obj3) {
        String strI;
        String strH;
        int i;
        Map map;
        C7639sQ c7639sQ = (C7639sQ) obj2;
        if ((((Number) obj3).intValue() & 81) == 16 && c7639sQ.F()) {
            c7639sQ.V();
        } else {
            InterfaceC2232Vl2 interfaceC2232Vl2 = this.c0;
            XI1 xi1 = ((C5998mH1) interfaceC2232Vl2.getValue()).a;
            if (xi1 == null || (strI = xi1.b) == null || AbstractC8011tn2.o(strI)) {
                strI = null;
            }
            c7639sQ.b0(1766050872);
            if (strI == null) {
                strI = AbstractC5952m63.i(R.string.toolsui_play_no_name, c7639sQ);
            }
            c7639sQ.r(false);
            String str = xi1 != null ? xi1.a : null;
            String strI2 = AbstractC5952m63.i(R.string.toolsui_gz_back, c7639sQ);
            InterfaceC0035Ai0 interfaceC0035Ai0 = this.R;
            AbstractC8492vb3.k(strI, str, this.P, this.Q, (TZ0) interfaceC0035Ai0, null, null, this.S, strI2, c7639sQ, 0);
            AbstractC6622oc3.a((HF1) this.d0.getValue(), new C7185qi0(this.e0, 1), null, c7639sQ, 0);
            Nh3.b(this.T, c7639sQ, 0);
            C6806pI1 c6806pI1 = (C6806pI1) this.f0.getValue();
            InterfaceC6123mk1 interfaceC6123mk1 = this.V;
            String strG = AbstractC6622oc3.g((String) interfaceC6123mk1.getValue(), c7639sQ);
            Integer num = (c6806pI1 == null || (map = c6806pI1.c) == null) ? null : (Integer) map.get((String) interfaceC6123mk1.getValue());
            c7639sQ.b0(1766072985);
            List<String> list = this.U;
            ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
            for (String str2 : list) {
                arrayList.add(new C8013to0(str2, AbstractC6622oc3.g(str2, c7639sQ)));
            }
            c7639sQ.r(false);
            String str3 = (String) interfaceC6123mk1.getValue();
            c7639sQ.b0(1766076028);
            boolean zG = c7639sQ.g(interfaceC6123mk1);
            Object objQ = c7639sQ.Q();
            C6536oI c6536oI = C6300nQ.a;
            if (zG || objQ == c6536oI) {
                objQ = new C1770Ra0(interfaceC6123mk1, 6);
                c7639sQ.l0(objQ);
            }
            InterfaceC0139Bi0 interfaceC0139Bi0 = (InterfaceC0139Bi0) objQ;
            c7639sQ.r(false);
            String strJ = AbstractC5952m63.j(R.string.toolsui_gz_play, new Object[]{strG.toUpperCase(Locale.ROOT)}, c7639sQ);
            c7639sQ.b0(1766080129);
            InterfaceC0139Bi0 interfaceC0139Bi1 = this.W;
            boolean zG2 = c7639sQ.g(interfaceC0139Bi1) | c7639sQ.g(interfaceC6123mk1);
            Object objQ2 = c7639sQ.Q();
            if (zG2 || objQ2 == c6536oI) {
                objQ2 = new C1250Ma0(interfaceC0139Bi1, interfaceC6123mk1, 1);
                c7639sQ.l0(objQ2);
            }
            InterfaceC0035Ai0 interfaceC0035Ai1 = (InterfaceC0035Ai0) objQ2;
            c7639sQ.r(false);
            Integer num2 = c6806pI1 != null ? c6806pI1.a : null;
            c7639sQ.b0(1766081902);
            String strJ2 = num2 == null ? null : AbstractC5952m63.j(R.string.toolsui_gz_online, new Object[]{String.valueOf(num2.intValue())}, c7639sQ);
            c7639sQ.r(false);
            c7639sQ.b0(1766085236);
            if (num == null) {
                strH = null;
            } else {
                int iIntValue = num.intValue();
                strH = AbstractC5952m63.h(R.plurals.toolsui_gz_searching_line, iIntValue, new Object[]{String.valueOf(iIntValue), AbstractC6622oc3.h((String) interfaceC6123mk1.getValue(), c7639sQ)}, c7639sQ);
            }
            c7639sQ.r(false);
            AbstractC8492vb3.i(arrayList, str3, interfaceC0139Bi0, strJ, interfaceC0035Ai1, null, strJ2, strH, false, c7639sQ, 8);
            AbstractC8492vb3.j(AbstractC5952m63.i(R.string.toolsui_gz_games, c7639sQ), null, null, null, c7639sQ, 0, 14);
            c7639sQ.b0(1766092654);
            ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list, 10));
            for (String str4 : list) {
                arrayList2.add(new C3732dp0(str4, AbstractC6622oc3.h(str4, c7639sQ), str4.equals("chess") ? PU1.c(c7639sQ, 169719482, R.string.toolsui_gz_tile_chess, c7639sQ, false) : str4.equals("carrom") ? PU1.c(c7639sQ, 169722392, R.string.toolsui_gz_tile_1v1, c7639sQ, false) : PU1.c(c7639sQ, 169724860, R.string.toolsui_gz_tile_players, c7639sQ, false)));
            }
            c7639sQ.r(false);
            c7639sQ.b0(1766106331);
            InterfaceC0035Ai0 interfaceC0035Ai2 = this.X;
            boolean zG3 = c7639sQ.g(interfaceC0035Ai2);
            InterfaceC0035Ai0 interfaceC0035Ai3 = this.Y;
            boolean zG4 = zG3 | c7639sQ.g(interfaceC0035Ai3);
            InterfaceC0035Ai0 interfaceC0035Ai4 = this.Z;
            boolean zG5 = zG4 | c7639sQ.g(interfaceC0035Ai4);
            InterfaceC0035Ai0 interfaceC0035Ai5 = this.a0;
            boolean zG6 = zG5 | c7639sQ.g(interfaceC0035Ai5);
            Object objQ3 = c7639sQ.Q();
            if (zG6 || objQ3 == c6536oI) {
                objQ3 = new C0663Gj0((TZ0) interfaceC0035Ai2, interfaceC0035Ai3, interfaceC0035Ai4, interfaceC0035Ai5);
                c7639sQ.l0(objQ3);
            }
            c7639sQ.r(false);
            AbstractC8492vb3.d(arrayList2, (InterfaceC0139Bi0) ((AbstractC1386Ni0) objQ3), this.W, null, c7639sQ, 8);
            List<C3971ei0> listK0 = AbstractC6552oM.k0(((C5998mH1) interfaceC2232Vl2.getValue()).b, B52.b(C3169bi0.W, C3169bi0.X));
            if (listK0.isEmpty()) {
                i = 0;
            } else {
                Iterator it = listK0.iterator();
                i = 0;
                while (it.hasNext()) {
                    EnumC8689wK1 enumC8689wK1 = ((C3971ei0) it.next()).c;
                    if (enumC8689wK1 == EnumC8689wK1.ONLINE || enumC8689wK1 == EnumC8689wK1.PLAYING) {
                        i++;
                        if (i < 0) {
                            AbstractC6820pM.p();
                            throw null;
                        }
                    }
                }
            }
            AbstractC8492vb3.j(AbstractC5952m63.j(R.string.toolsui_gz_friends_online, new Object[]{String.valueOf(i)}, c7639sQ), null, AbstractC5952m63.i(R.string.toolsui_gz_all_friends, c7639sQ), this.R, c7639sQ, 0, 2);
            c7639sQ.b0(1766123516);
            ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(listK0, 10));
            for (C3971ei0 c3971ei0 : listK0) {
                String str5 = c3971ei0.a;
                String str6 = c3971ei0.b;
                if (AbstractC8011tn2.o(str6)) {
                    str6 = c3971ei0.a;
                }
                arrayList3.add(new C7745so0(str5, str6, c3971ei0.c, AbstractC6622oc3.n(c3971ei0, c7639sQ)));
            }
            c7639sQ.r(false);
            AbstractC8492vb3.c(arrayList3, this.b0, (TZ0) interfaceC0035Ai0, null, c7639sQ, 8);
        }
        return UG2.a;
    }
}
