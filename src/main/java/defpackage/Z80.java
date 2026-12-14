package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Locale;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public final class Z80 extends HH0 implements InterfaceC0139Bi0 {
    public static final Z80 Q = new Z80(1, 0);
    public static final Z80 R = new Z80(1, 1);
    public static final Z80 S = new Z80(1, 2);
    public static final Z80 T = new Z80(1, 3);
    public static final Z80 U = new Z80(1, 4);
    public static final Z80 V = new Z80(1, 5);
    public static final Z80 W = new Z80(1, 6);
    public static final Z80 X = new Z80(1, 7);
    public static final Z80 Y = new Z80(1, 8);
    public static final Z80 Z = new Z80(1, 9);
    public static final Z80 a0 = new Z80(1, 10);
    public static final Z80 b0 = new Z80(1, 11);
    public static final Z80 c0 = new Z80(1, 12);
    public static final Z80 d0 = new Z80(1, 13);
    public static final Z80 e0 = new Z80(1, 14);
    public static final Z80 f0 = new Z80(1, 15);
    public static final Z80 g0 = new Z80(1, 16);
    public static final Z80 h0 = new Z80(1, 17);
    public static final Z80 i0 = new Z80(1, 18);
    public static final Z80 j0 = new Z80(1, 19);
    public static final Z80 k0 = new Z80(1, 20);
    public static final Z80 l0 = new Z80(1, 21);
    public static final Z80 m0 = new Z80(1, 22);
    public static final Z80 n0 = new Z80(1, 23);
    public static final Z80 o0 = new Z80(1, 24);
    public static final Z80 p0 = new Z80(1, 25);
    public static final Z80 q0 = new Z80(1, 26);
    public static final Z80 r0 = new Z80(1, 27);
    public static final Z80 s0 = new Z80(1, 28);
    public static final Z80 t0 = new Z80(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z80(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                return Boolean.TRUE;
            case 1:
                return Boolean.TRUE;
            case 2:
                return ((C3970ei) obj).b.toLowerCase(Locale.ROOT);
            case 3:
                C3134bb0 c3134bb0 = ((P90) obj).b.b;
                return AbstractC1329Mu.j(new StringBuilder(), c3134bb0.b, " (", K73.h(c3134bb0.c), ")");
            case 4:
                return ((P90) obj).b.b.b;
            case 5:
                C3134bb0 c3134bb1 = ((P90) obj).b.b;
                return AbstractC1329Mu.j(new StringBuilder(), c3134bb1.b, " (", K73.h(c3134bb1.c), ")");
            case 6:
                return ((P90) obj).b.b.b;
            case 7:
                return Boolean.valueOf(C7191qj1.i((String) obj) != null);
            case 8:
                return Boolean.valueOf(!AbstractC2894ag3.b(((C1404Nm2) obj).c, "boss"));
            case 9:
                return ((C1404Nm2) obj).b.toLowerCase(Locale.ROOT);
            case 10:
                return Integer.valueOf(((C5013ic0) obj).d);
            case 11:
                return ((C5013ic0) obj).b.toLowerCase(Locale.ROOT);
            case 12:
                return ((C5013ic0) obj).b;
            case TYPE_UINT32_VALUE:
                return Boolean.valueOf(((C5013ic0) obj).h);
            case TYPE_ENUM_VALUE:
                return Boolean.valueOf(((C5013ic0) obj).f);
            case TYPE_SFIXED32_VALUE:
                new JSONArray((String) obj);
                return Boolean.TRUE;
            case 16:
                return ((C5013ic0) obj).b;
            case TYPE_SINT32_VALUE:
                return Integer.valueOf(((C5013ic0) obj).d);
            case TYPE_SINT64_VALUE:
                return ((C5013ic0) obj).b.toLowerCase(Locale.ROOT);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return "• " + ((C9036xd1) obj).a;
            case 20:
                return obj;
            case 21:
                return UG2.a;
            case 22:
                return UG2.a;
            case 23:
                ((InterfaceC9313yf0) obj).b(false);
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                int i = ((C6366nf0) obj).a;
                return C0335Df0.b;
            case 25:
                int i2 = ((C6366nf0) obj).a;
                return C0335Df0.b;
            case 26:
                return Boolean.valueOf(N83.h((C0751Hf0) obj));
            case 27:
                return Boolean.valueOf(N83.h((C0751Hf0) obj));
            case 28:
                return Boolean.valueOf(AbstractC3399ca3.c((String) obj) != null);
            default:
                return UG2.a;
        }
    }
}
