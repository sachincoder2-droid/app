package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: tH0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7872tH0 extends HH0 implements InterfaceC0139Bi0 {
    public static final C7872tH0 Q = new C7872tH0(1, 0);
    public static final C7872tH0 R = new C7872tH0(1, 1);
    public static final C7872tH0 S = new C7872tH0(1, 2);
    public static final C7872tH0 T = new C7872tH0(1, 3);
    public static final C7872tH0 U = new C7872tH0(1, 4);
    public static final C7872tH0 V = new C7872tH0(1, 5);
    public static final C7872tH0 W = new C7872tH0(1, 6);
    public static final C7872tH0 X = new C7872tH0(1, 7);
    public static final C7872tH0 Y = new C7872tH0(1, 8);
    public static final C7872tH0 Z = new C7872tH0(1, 9);
    public static final C7872tH0 a0 = new C7872tH0(1, 10);
    public static final C7872tH0 b0 = new C7872tH0(1, 11);
    public static final C7872tH0 c0 = new C7872tH0(1, 12);
    public static final C7872tH0 d0 = new C7872tH0(1, 13);
    public static final C7872tH0 e0 = new C7872tH0(1, 14);
    public static final C7872tH0 f0 = new C7872tH0(1, 15);
    public static final C7872tH0 g0 = new C7872tH0(1, 16);
    public static final C7872tH0 h0 = new C7872tH0(1, 17);
    public static final C7872tH0 i0 = new C7872tH0(1, 18);
    public static final C7872tH0 j0 = new C7872tH0(1, 19);
    public static final C7872tH0 k0 = new C7872tH0(1, 20);
    public static final C7872tH0 l0 = new C7872tH0(1, 21);
    public static final C7872tH0 m0 = new C7872tH0(1, 22);
    public static final C7872tH0 n0 = new C7872tH0(1, 23);
    public static final C7872tH0 o0 = new C7872tH0(1, 24);
    public static final C7872tH0 p0 = new C7872tH0(1, 25);
    public static final C7872tH0 q0 = new C7872tH0(1, 26);
    public static final C7872tH0 r0 = new C7872tH0(1, 27);
    public static final C7872tH0 s0 = new C7872tH0(1, 28);
    public static final C7872tH0 t0 = new C7872tH0(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7872tH0(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        UG2 ug2 = UG2.a;
        switch (this.P) {
            case 0:
                return ((EnumC8408vH0) obj).P;
            case 1:
                C6801pH0 c6801pH0 = (C6801pH0) obj;
                String str = c6801pH0.c.P;
                double d = c6801pH0.d;
                Double dValueOf = Double.valueOf(d);
                String str2 = (!AbstractC2894ag3.a(dValueOf, Math.floor(d)) || d >= 1.0E12d) ? String.format(Locale.ENGLISH, "%,.1f", Arrays.copyOf(new Object[]{dValueOf}, 1)) : String.format(Locale.ENGLISH, "%,d", Arrays.copyOf(new Object[]{Long.valueOf((long) d)}, 1));
                List list = C6533oH0.a;
                StringBuilder sbC = AbstractC2868ab2.c(str, " ", str2, " (", C6533oH0.a(c6801pH0.f, c6801pH0.g));
                sbC.append(")");
                return sbC.toString();
            case 2:
                return Boolean.valueOf(!((C2493Xz) obj).b());
            case 3:
                return Long.valueOf(((C2493Xz) obj).e.c());
            case 4:
                return ((P12) obj).a();
            case 5:
                C3859eI0 c3859eI0 = (C3859eI0) obj;
                return c3859eI0.a + ": " + c3859eI0.d;
            case 6:
                return ug2;
            case 7:
                List list2 = (List) obj;
                return new DJ0(((Number) list2.get(0)).intValue(), ((Number) list2.get(1)).intValue());
            case 8:
                ((Number) obj).intValue();
                return Q50.O;
            case 9:
                return ug2;
            case 10:
                ((Number) obj).intValue();
                return null;
            case 11:
                List list3 = (List) obj;
                return new C9224yK0(((Number) list3.get(0)).intValue(), ((Number) list3.get(1)).intValue());
            case 12:
                return ((JK0) obj).c;
            case TYPE_UINT32_VALUE:
                return ((KK0) obj).b;
            case TYPE_ENUM_VALUE:
                return ((KK0) obj).b;
            case TYPE_SFIXED32_VALUE:
                JK0 jk0 = (JK0) obj;
                String str3 = jk0.d;
                if (AbstractC8011tn2.o(str3)) {
                    str3 = jk0.g;
                }
                return jk0.c + " (" + ((Object) str3) + ")";
            case 16:
                C1168Lf1 c1168Lf1 = (C1168Lf1) obj;
                String str4 = c1168Lf1.f ? "" : " [tumhara]";
                StringBuilder sb = new StringBuilder();
                sb.append(c1168Lf1.b);
                sb.append(" (");
                return AbstractC1329Mu.i(c1168Lf1.c, ")", str4, sb);
            case TYPE_SINT32_VALUE:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case TYPE_SINT64_VALUE:
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return ug2;
            case 20:
                int i = ((C8325uz0) obj).a;
                return ug2;
            case 21:
                C8201uW1 c8201uW1 = (C8201uW1) obj;
                String str5 = c8201uW1.b;
                return AbstractC8011tn2.o(str5) ? c8201uW1.a : str5;
            case 22:
                return Boolean.TRUE;
            case 23:
                return Integer.valueOf(((C3971ei0) obj).c.ordinal());
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return ((C3971ei0) obj).b.toLowerCase(Locale.ROOT);
            case 25:
                return Boolean.valueOf(AbstractC8011tn2.u(AbstractC5868ln2.w0((String) obj).toString(), "Location:", false));
            case 26:
                C4916iE1 c4916iE1 = (C4916iE1) obj;
                if (c4916iE1.D()) {
                    c4916iE1.P.x0(c4916iE1);
                }
                return ug2;
            case 27:
                ((Number) obj).intValue();
                return ug2;
            case 28:
                AbstractC5030if3.f(US0.b, null, 0, new HS0(((Number) obj).intValue(), null), 3);
                return ug2;
            default:
                return Boolean.valueOf(AbstractC6920pi3.a((String) obj) != null);
        }
    }
}
