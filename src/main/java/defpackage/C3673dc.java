package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: dc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3673dc extends HH0 implements InterfaceC0139Bi0 {
    public static final C3673dc Q = new C3673dc(1, 0);
    public static final C3673dc R = new C3673dc(1, 1);
    public static final C3673dc S = new C3673dc(1, 2);
    public static final C3673dc T = new C3673dc(1, 3);
    public static final C3673dc U = new C3673dc(1, 4);
    public static final C3673dc V = new C3673dc(1, 5);
    public static final C3673dc W = new C3673dc(1, 6);
    public static final C3673dc X = new C3673dc(1, 7);
    public static final C3673dc Y = new C3673dc(1, 8);
    public static final C3673dc Z = new C3673dc(1, 9);
    public static final C3673dc a0 = new C3673dc(1, 10);
    public static final C3673dc b0 = new C3673dc(1, 11);
    public static final C3673dc c0 = new C3673dc(1, 12);
    public static final C3673dc d0 = new C3673dc(1, 13);
    public static final C3673dc e0 = new C3673dc(1, 14);
    public static final C3673dc f0 = new C3673dc(1, 15);
    public static final C3673dc g0 = new C3673dc(1, 16);
    public static final C3673dc h0 = new C3673dc(1, 17);
    public static final C3673dc i0 = new C3673dc(1, 18);
    public static final C3673dc j0 = new C3673dc(1, 19);
    public static final C3673dc k0 = new C3673dc(1, 20);
    public static final C3673dc l0 = new C3673dc(1, 21);
    public static final C3673dc m0 = new C3673dc(1, 22);
    public static final C3673dc n0 = new C3673dc(1, 23);
    public static final C3673dc o0 = new C3673dc(1, 24);
    public static final C3673dc p0 = new C3673dc(1, 25);
    public static final C3673dc q0 = new C3673dc(1, 26);
    public static final C3673dc r0 = new C3673dc(1, 27);
    public static final C3673dc s0 = new C3673dc(1, 28);
    public static final C3673dc t0 = new C3673dc(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3673dc(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        UG2 ug2 = UG2.a;
        switch (this.P) {
            case 0:
                return ug2;
            case 1:
                AbstractC1465Oc abstractC1465Oc = (AbstractC1465Oc) obj;
                abstractC1465Oc.getHandler().post(new RunnableC6072ma(2, abstractC1465Oc.e0));
                return ug2;
            case 2:
                return ug2;
            case 3:
                return ug2;
            case 4:
                return ug2;
            case 5:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 6:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return bool2;
            case 7:
                return Boolean.valueOf(((AbstractC2525Yh) obj) instanceof C2421Xh);
            case 8:
                new JSONObject((String) obj);
                return Boolean.TRUE;
            case 9:
                return ((C0854If) obj).b;
            case 10:
                C0854If c0854If = (C0854If) obj;
                StringBuilder sb = new StringBuilder("- ");
                sb.append(c0854If.b);
                sb.append(" (");
                return NK.h(sb, c0854If.a, ")");
            case 11:
                C2621Zf c2621Zf = (C2621Zf) obj;
                return "'" + c2621Zf.a + "' = " + c2621Zf.c;
            case 12:
                return ((C0854If) obj).b;
            case TYPE_UINT32_VALUE:
                return ((C0854If) obj).b;
            case TYPE_ENUM_VALUE:
                return ((C0854If) obj).b;
            case TYPE_SFIXED32_VALUE:
                return Boolean.TRUE;
            case 16:
                return AbstractC5868ln2.s0((String) obj).toString();
            case TYPE_SINT32_VALUE:
                return AbstractC5868ln2.s0((String) obj).toString();
            case TYPE_SINT64_VALUE:
                String str = ((C3952ee1) obj).f;
                return Boolean.valueOf(AbstractC2894ag3.b(str, "identity") || AbstractC2894ag3.b(str, "project") || AbstractC2894ag3.b(str, "schedule"));
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                AbstractC3806e6.c((String) obj);
                return ug2;
            case 20:
                return Boolean.TRUE;
            case 21:
                return Integer.valueOf(((C3724dn) obj).l);
            case 22:
                return ((C3724dn) obj).c;
            case 23:
                return Integer.valueOf(((C3724dn) obj).l);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return ((C3724dn) obj).c;
            case 25:
                return Integer.valueOf(((C3724dn) obj).l);
            case 26:
                return ((C3724dn) obj).c;
            case 27:
                C2129Um c2129Um = C2129Um.a;
                return Boolean.valueOf(C2129Um.f((String) obj) != null);
            case 28:
                return ug2;
            default:
                return String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
        }
    }
}
