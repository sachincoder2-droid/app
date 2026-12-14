package defpackage;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: c20, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3252c20 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3252c20(long j, Object obj, int i) {
        super(1);
        this.P = i;
        this.Q = j;
        this.R = obj;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x033a  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z;
        switch (this.P) {
            case 0:
                Map.Entry entry = (Map.Entry) obj;
                if (!(((P10) entry.getValue()).b instanceof R10)) {
                    z = false;
                } else if (this.Q - ((P10) entry.getValue()).c > ((C3520d20) this.R).b) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 1:
                return Boolean.valueOf(this.Q - ((H40) obj).c > ((C5671l40) this.R).a);
            case 2:
                Map.Entry entry2 = (Map.Entry) obj;
                long j = ((C2871ac0) entry2.getValue()).d;
                long j2 = this.Q;
                return Boolean.valueOf(j2 - j > ((C3406cc0) this.R).a || j2 < ((C2871ac0) entry2.getValue()).d);
            case 3:
                String str = (String) obj;
                return str + " " + ((((JSONObject) this.R).optLong(str) * ((long) 100)) / this.Q) + "%";
            case 4:
                C5911ly1 c5911ly1 = (C5911ly1) obj;
                JK0 jk0 = (JK0) c5911ly1.O;
                MK0 mk0 = (MK0) c5911ly1.P;
                String str2 = jk0.c;
                String strF = AbstractC0707Gu0.f(mk0.b);
                int i = jk0.q + 1;
                ((C6549oL0) this.R).getClass();
                int i2 = (int) ((this.Q - jk0.m) / 86400000);
                if (i2 < 0) {
                    i2 = 0;
                }
                StringBuilder sbN = AbstractC0094Ax.n("- ", str2, " [", strF, "] ");
                NK.i(i, jk0.g, " - follow-up ", ", ", sbN);
                return AbstractC3708dj.l(sbN, i2, " din pehle aaya tha");
            case 5:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                List list = (List) this.R;
                ArrayList arrayList = (ArrayList) list;
                double dA0 = AbstractC6552oM.a0(arrayList);
                double dV = AbstractC6552oM.V(arrayList);
                double d = dV - dA0;
                Double dValueOf = Double.valueOf(d);
                if (d <= 0.0d) {
                    dValueOf = null;
                }
                double dDoubleValue = dValueOf != null ? dValueOf.doubleValue() : 1.0d;
                float fB = C2088Ub2.b(interfaceC2990b30.d()) * 0.12f;
                float f = 2;
                float fB2 = C2088Ub2.b(interfaceC2990b30.d()) - (fB * f);
                float fD = C2088Ub2.d(interfaceC2990b30.d()) / (list.size() - 1);
                C1461Ob c1461ObA = AbstractC7148qa3.a();
                double d2 = fB2;
                c1461ObA.i(0.0f, ((float) (((dV - ((Number) AbstractC6552oM.I(list)).doubleValue()) / dDoubleValue) * d2)) + fB);
                int i3 = 0;
                for (Object obj2 : list) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        AbstractC6820pM.q();
                        throw null;
                    }
                    double dDoubleValue2 = ((Number) obj2).doubleValue();
                    if (i3 > 0) {
                        c1461ObA.h(i3 * fD, ((float) (((dV - dDoubleValue2) / dDoubleValue) * d2)) + fB);
                    }
                    i3 = i4;
                }
                C1461Ob c1461ObA2 = AbstractC7148qa3.a();
                InterfaceC0620Fy1.d(c1461ObA2, c1461ObA);
                c1461ObA2.h(C2088Ub2.d(interfaceC2990b30.d()), C2088Ub2.b(interfaceC2990b30.d()));
                c1461ObA2.h(0.0f, C2088Ub2.b(interfaceC2990b30.d()));
                c1461ObA2.e();
                long j3 = this.Q;
                InterfaceC2990b30.k(interfaceC2990b30, c1461ObA2, C0675Gm0.d0(AbstractC6820pM.i(new C8427vM(C8427vM.b(0.18f, j3)), new C8427vM(C8427vM.b(0.02f, j3))), 0.0f, 0.0f, 14), 0.0f, null, 60);
                InterfaceC2990b30.Q(interfaceC2990b30, c1461ObA, this.Q, new C8279un2(interfaceC2990b30.C(f), 0.0f, 1, 0, null, 26), 52);
                interfaceC2990b30.G(this.Q, interfaceC2990b30.C((float) 2.5d), (120 & 4) != 0 ? interfaceC2990b30.b0() : R73.a(C2088Ub2.d(interfaceC2990b30.d()), fB + ((float) (((dV - ((Number) AbstractC6552oM.R(list)).doubleValue()) / dDoubleValue) * d2))), 1.0f, (120 & 16) != 0 ? C6892pd0.a : null, null, 3);
                return UG2.a;
            case 6:
                C4385gF2 c4385gF2 = (C4385gF2) obj;
                long j4 = c4385gF2.h;
                int i5 = (int) ((this.Q - j4) / 86400000);
                String str3 = ((SimpleDateFormat) this.R).format(new Date(j4));
                String strG = i5 >= 7 ? AbstractC1329Mu.g(", ", i5, " din purana") : "";
                StringBuilder sb = new StringBuilder("- ");
                AbstractC0707Gu0.p(sb, c4385gF2.c, " [", str3, strG);
                sb.append("] - hook: ");
                sb.append(c4385gF2.e);
                return sb.toString();
            case 7:
                InterfaceC2990b30.e0((InterfaceC2990b30) obj, this.Q, 0L, 0L, ((Number) ((InterfaceC0035Ai0) this.R).a()).floatValue(), null, 118);
                return UG2.a;
            case 8:
                Map.Entry entry3 = (Map.Entry) obj;
                long j5 = ((C1500Ok2) entry3.getValue()).b;
                long j6 = this.Q;
                return Boolean.valueOf(j6 - j5 > ((C1704Qj2) this.R).O || j6 < ((C1500Ok2) entry3.getValue()).b);
            case 9:
                C5201jJ0 c5201jJ0 = (C5201jJ0) obj;
                C5201jJ0.i(c5201jJ0, IF2.r0, LP.a);
                List list2 = OK2.a;
                c5201jJ0.j(list2.size(), null, new NK2(0, list2), new JN(new C9496zL0(list2, (C6742p4) ((InterfaceC0139Bi0) this.R), this.Q, 1), true, 699646206));
                return UG2.a;
            default:
                Map.Entry entry4 = (Map.Entry) obj;
                long j7 = ((LO2) entry4.getValue()).b;
                long j8 = this.Q;
                return Boolean.valueOf(j8 - j7 > ((ZS1) this.R).a || j8 < ((LO2) entry4.getValue()).b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3252c20(Object obj, long j, int i) {
        super(1);
        this.P = i;
        this.R = obj;
        this.Q = j;
    }
}
