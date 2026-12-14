package defpackage;

import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import com.google.crypto.tink.subtle.Base64;
import java.util.Map;

/* JADX INFO: renamed from: Sa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1873Sa extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1873Sa(int i, long j) {
        super(1);
        this.P = i;
        this.Q = j;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                C2369Wu c2369Wu = (C2369Wu) obj;
                float fD = C2088Ub2.d(c2369Wu.O.d()) / 2.0f;
                C6613ob c6613obE = AbstractC7951ta3.e(c2369Wu, fD);
                int i = Build.VERSION.SDK_INT;
                long j = this.Q;
                return c2369Wu.b(new C8086u5(fD, c6613obE, new C0482Eq(j, 5, i >= 29 ? C0586Fq.a.a(j, 5) : new PorterDuffColorFilter(Qh3.n(j), T93.d(5))), 1));
            case 1:
                ((C5137j42) obj).f(AbstractC5132j32.c, new C4866i32(EnumC5338jp0.O, this.Q, 2, true));
                return UG2.a;
            case 2:
                return Boolean.valueOf(((C5013ic0) obj).a == this.Q);
            case 3:
                return Boolean.valueOf(this.Q - ((C6414nq0) obj).c > 30000);
            case 4:
                return Boolean.valueOf(this.Q - ((C6146mq0) obj).b > 60000);
            case 5:
                return Boolean.valueOf(this.Q - ((ZH0) obj).d > 60000);
            case 6:
                C5911ly1 c5911ly1 = (C5911ly1) obj;
                JK0 jk0 = (JK0) c5911ly1.O;
                MK0 mk0 = (MK0) c5911ly1.P;
                String str = jk0.c;
                String str2 = jk0.k.P;
                String strF = AbstractC0707Gu0.f(mk0.b);
                StringBuilder sbN = AbstractC0094Ax.n("- ", str, " [", str2, ", ");
                sbN.append(strF);
                sbN.append("] ");
                sbN.append(jk0.g);
                String string = AbstractC5868ln2.u0(sbN.toString()).toString();
                long j2 = jk0.p;
                return AbstractC3708dj.j(string, (1 > j2 || j2 > this.Q) ? "" : " - follow-up DUE");
            case 7:
                return Boolean.valueOf(((C2837aU0) obj).a == this.Q);
            case 8:
                return C7409rZ1.a((C7409rZ1) obj, 0L, 0L, 0L, 0, null, 0L, this.Q, 0L, false, false, 0, 0, 130047);
            case 9:
                return Boolean.valueOf(this.Q - ((Number) ((C5911ly1) obj).P).longValue() > 180000);
            case 10:
                return Boolean.valueOf(((C3952ee1) obj).a == this.Q);
            case 11:
                return Boolean.valueOf(((C3952ee1) obj).a == this.Q);
            case 12:
                InterfaceC2990b30 interfaceC2990b30 = (InterfaceC2990b30) obj;
                InterfaceC2990b30.e0(interfaceC2990b30, C8427vM.b(0.8f, this.Q), 0L, AbstractC4986iW.a(interfaceC2990b30.C(3), C2088Ub2.b(interfaceC2990b30.d())), 0.0f, null, 122);
                return UG2.a;
            case TYPE_UINT32_VALUE:
                return KA1.a((KA1) obj, 0L, null, null, 0, this.Q, null, null, null, null, null, null, 0L, false, false, false, false, 8388351);
            case TYPE_ENUM_VALUE:
                return KA1.a((KA1) obj, 0L, null, null, 0, this.Q, null, null, null, null, null, null, 0L, false, false, false, false, 8388351);
            case TYPE_SFIXED32_VALUE:
                return Boolean.valueOf(this.Q - ((Number) ((C5911ly1) ((Map.Entry) obj).getValue()).P).longValue() > 1800000);
            case 16:
                Map.Entry entry = (Map.Entry) obj;
                long j3 = ((C8725wT1) entry.getValue()).b;
                long j4 = this.Q;
                return Boolean.valueOf(j4 - j3 > 600000 || j4 < ((C8725wT1) entry.getValue()).b);
            case TYPE_SINT32_VALUE:
                return Boolean.valueOf(((J91) obj).a == this.Q);
            case TYPE_SINT64_VALUE:
                Map.Entry entry2 = (Map.Entry) obj;
                long j5 = ((H42) entry2.getValue()).a;
                long j6 = this.Q;
                return Boolean.valueOf(j6 - j5 > 120000 || j6 < ((H42) entry2.getValue()).a);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return Boolean.valueOf(this.Q - ((C5088it2) obj).c > 2500);
            case 20:
                DC2 dc2 = (DC2) obj;
                return Boolean.valueOf(dc2.b >= 2 && this.Q - dc2.c <= 5184000000L);
            case 21:
                DC2 dc3 = (DC2) obj;
                int i2 = dc3.d;
                int i3 = dc3.b;
                int i4 = AbstractC9316yf3.i(i2, 0, i3);
                double d = ((((double) (i3 - i4)) * 0.4d) + (((double) i4) * 1.0d)) - (((double) dc3.e) * 1.5d);
                double dPow = 0.0d;
                if (d > 0.0d) {
                    double d2 = (this.Q - dc3.c) / 86400000;
                    dPow = d * (d2 > 0.0d ? Math.pow(0.5d, d2 / 21.0d) : 1.0d);
                }
                return new C5911ly1(dc3, Double.valueOf(dPow));
            case 22:
                DF2 df2 = (DF2) obj;
                return Boolean.valueOf(this.Q - df2.a <= 30000 && df2.d != 0);
            default:
                return Boolean.valueOf(this.Q >= ((ZQ2) obj).h);
        }
    }
}
