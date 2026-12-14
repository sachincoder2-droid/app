package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: renamed from: Zu1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2683Zu1 extends HH0 implements InterfaceC0139Bi0 {
    public static final C2683Zu1 Q = new C2683Zu1(1, 0);
    public static final C2683Zu1 R = new C2683Zu1(1, 1);
    public static final C2683Zu1 S = new C2683Zu1(1, 2);
    public static final C2683Zu1 T = new C2683Zu1(1, 3);
    public static final C2683Zu1 U = new C2683Zu1(1, 4);
    public static final C2683Zu1 V = new C2683Zu1(1, 5);
    public static final C2683Zu1 W = new C2683Zu1(1, 6);
    public static final C2683Zu1 X = new C2683Zu1(1, 7);
    public static final C2683Zu1 Y = new C2683Zu1(1, 8);
    public static final C2683Zu1 Z = new C2683Zu1(1, 9);
    public static final C2683Zu1 a0 = new C2683Zu1(1, 10);
    public static final C2683Zu1 b0 = new C2683Zu1(1, 11);
    public static final C2683Zu1 c0 = new C2683Zu1(1, 12);
    public static final C2683Zu1 d0 = new C2683Zu1(1, 13);
    public static final C2683Zu1 e0 = new C2683Zu1(1, 14);
    public static final C2683Zu1 f0 = new C2683Zu1(1, 15);
    public static final C2683Zu1 g0 = new C2683Zu1(1, 16);
    public static final C2683Zu1 h0 = new C2683Zu1(1, 17);
    public static final C2683Zu1 i0 = new C2683Zu1(1, 18);
    public static final C2683Zu1 j0 = new C2683Zu1(1, 19);
    public static final C2683Zu1 k0 = new C2683Zu1(1, 20);
    public static final C2683Zu1 l0 = new C2683Zu1(1, 21);
    public static final C2683Zu1 m0 = new C2683Zu1(1, 22);
    public static final C2683Zu1 n0 = new C2683Zu1(1, 23);
    public static final C2683Zu1 o0 = new C2683Zu1(1, 24);
    public static final C2683Zu1 p0 = new C2683Zu1(1, 25);
    public static final C2683Zu1 q0 = new C2683Zu1(1, 26);
    public static final C2683Zu1 r0 = new C2683Zu1(1, 27);
    public static final C2683Zu1 s0 = new C2683Zu1(1, 28);
    public static final C2683Zu1 t0 = new C2683Zu1(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2683Zu1(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws InterruptedException {
        switch (this.P) {
            case 0:
                return String.valueOf(((C3952ee1) obj).a);
            case 1:
                String str = (String) obj;
                return Boolean.valueOf((AbstractC8011tn2.o(str) ^ true) && AbstractC3558d93.c(str));
            case 2:
                return String.format(Locale.ROOT, "%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
            case 3:
                return UG2.a;
            case 4:
                AbstractC3806e6.c((String) obj);
                return UG2.a;
            case 5:
                HI0 hi0 = (HI0) obj;
                if (hi0.E()) {
                    hi0.T(false);
                }
                return UG2.a;
            case 6:
                HI0 hi1 = (HI0) obj;
                if (hi1.E()) {
                    hi1.T(false);
                }
                return UG2.a;
            case 7:
                HI0 hi2 = (HI0) obj;
                if (hi2.E()) {
                    hi2.R(false);
                }
                return UG2.a;
            case 8:
                HI0 hi3 = (HI0) obj;
                if (hi3.E()) {
                    hi3.R(false);
                }
                return UG2.a;
            case 9:
                HI0 hi4 = (HI0) obj;
                if (hi4.E()) {
                    HI0.S(hi4, false, 7);
                }
                return UG2.a;
            case 10:
                HI0 hi5 = (HI0) obj;
                if (hi5.E()) {
                    HI0.U(hi5, false, 7);
                }
                return UG2.a;
            case 11:
                HI0 hi6 = (HI0) obj;
                if (hi6.E()) {
                    hi6.B();
                }
                return UG2.a;
            case 12:
                C6567oP2 c6567oP2 = (C6567oP2) obj;
                String str2 = c6567oP2.a == 1 ? "pk" : "hs";
                long j = (long) c6567oP2.b;
                Locale locale = Locale.US;
                String str3 = String.format(locale, "%+.1f", Arrays.copyOf(new Object[]{Double.valueOf(c6567oP2.c)}, 1));
                String str4 = String.format(locale, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf(c6567oP2.d)}, 1));
                StringBuilder sb = new StringBuilder();
                sb.append(str2);
                sb.append("@");
                sb.append(j);
                sb.append(":");
                return AbstractC1329Mu.i(str3, "/", str4, sb);
            case TYPE_UINT32_VALUE:
                return String.valueOf(((Number) obj).intValue() + 1);
            case TYPE_ENUM_VALUE:
                return KA1.a((KA1) obj, 0L, null, null, 0, 0L, null, null, null, null, null, null, 0L, true, false, false, false, 7864319);
            case TYPE_SFIXED32_VALUE:
                return KA1.a((KA1) obj, 0L, null, null, 0, 0L, null, null, null, null, null, null, 0L, true, false, false, false, 7864319);
            case 16:
                return KA1.a((KA1) obj, 0L, null, null, 6, 0L, null, null, null, null, null, null, 0L, false, false, false, false, 8387967);
            case TYPE_SINT32_VALUE:
                return KA1.a((KA1) obj, 0L, null, null, 7, 0L, null, "", null, null, null, null, 0L, false, false, false, false, 8386943);
            case TYPE_SINT64_VALUE:
                return KA1.a((KA1) obj, 0L, null, null, 0, 0L, null, null, null, null, null, null, 0L, false, true, false, false, 7340031);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return KA1.a((KA1) obj, 0L, null, null, 0, 0L, null, null, null, null, null, null, 0L, false, false, false, true, 4194303);
            case 20:
                return KA1.a((KA1) obj, 0L, null, null, 0, 0L, null, null, null, null, null, null, 0L, false, true, false, false, 7340031);
            case 21:
                return KA1.a((KA1) obj, 0L, null, null, 0, 0L, null, null, null, null, null, null, 0L, false, false, true, false, 6291455);
            case 22:
                return Boolean.valueOf(Va3.a((String) obj) != null);
            case 23:
                return KA1.a((KA1) obj, 0L, null, null, 4, 0L, null, null, null, null, null, null, 0L, false, false, false, false, 8388479);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return KA1.a((KA1) obj, 0L, null, null, 3, 0L, null, null, null, null, null, null, 0L, false, false, false, false, 8388479);
            case 25:
                return KA1.a((KA1) obj, 0L, null, null, 7, 0L, null, null, null, null, null, null, 0L, false, false, false, false, 7863679);
            case 26:
                return KA1.a((KA1) obj, 0L, null, null, 9, 0L, EnumC0323Dc0.k0, null, null, null, null, null, 0L, true, false, true, false, 5766527);
            case 27:
                return KA1.a((KA1) obj, 0L, null, null, 1, 0L, null, "", null, null, null, null, 0L, false, false, false, false, 5765503);
            case 28:
                Thread.sleep(((Number) obj).longValue());
                return UG2.a;
            default:
                return Boolean.valueOf(C9550zY2.g((String) obj) != null);
        }
    }
}
