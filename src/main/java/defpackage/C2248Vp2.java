package defpackage;

import androidx.security.crypto.MasterKey;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import org.json.JSONObject;

/* JADX INFO: renamed from: Vp2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2248Vp2 extends HH0 implements InterfaceC0139Bi0 {
    public static final C2248Vp2 Q = new C2248Vp2(1, 0);
    public static final C2248Vp2 R = new C2248Vp2(1, 1);
    public static final C2248Vp2 S = new C2248Vp2(1, 2);
    public static final C2248Vp2 T = new C2248Vp2(1, 3);
    public static final C2248Vp2 U = new C2248Vp2(1, 4);
    public static final C2248Vp2 V = new C2248Vp2(1, 5);
    public static final C2248Vp2 W = new C2248Vp2(1, 6);
    public static final C2248Vp2 X = new C2248Vp2(1, 7);
    public static final C2248Vp2 Y = new C2248Vp2(1, 8);
    public static final C2248Vp2 Z = new C2248Vp2(1, 9);
    public static final C2248Vp2 a0 = new C2248Vp2(1, 10);
    public static final C2248Vp2 b0 = new C2248Vp2(1, 11);
    public static final C2248Vp2 c0 = new C2248Vp2(1, 12);
    public static final C2248Vp2 d0 = new C2248Vp2(1, 13);
    public static final C2248Vp2 e0 = new C2248Vp2(1, 14);
    public static final C2248Vp2 f0 = new C2248Vp2(1, 15);
    public static final C2248Vp2 g0 = new C2248Vp2(1, 16);
    public static final C2248Vp2 h0 = new C2248Vp2(1, 17);
    public static final C2248Vp2 i0 = new C2248Vp2(1, 18);
    public static final C2248Vp2 j0 = new C2248Vp2(1, 19);
    public static final C2248Vp2 k0 = new C2248Vp2(1, 20);
    public static final C2248Vp2 l0 = new C2248Vp2(1, 21);
    public static final C2248Vp2 m0 = new C2248Vp2(1, 22);
    public static final C2248Vp2 n0 = new C2248Vp2(1, 23);
    public static final C2248Vp2 o0 = new C2248Vp2(1, 24);
    public static final C2248Vp2 p0 = new C2248Vp2(1, 25);
    public static final C2248Vp2 q0 = new C2248Vp2(1, 26);
    public static final C2248Vp2 r0 = new C2248Vp2(1, 27);
    public static final C2248Vp2 s0 = new C2248Vp2(1, 28);
    public static final C2248Vp2 t0 = new C2248Vp2(1, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2248Vp2(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        UG2 ug2 = UG2.a;
        boolean z = false;
        switch (this.P) {
            case 0:
                return ug2;
            case 1:
                return Boolean.valueOf(((C5077iq2) obj).b == null);
            case 2:
                return Integer.valueOf(((C5077iq2) obj).d);
            case 3:
                new JSONObject((String) obj);
                return Boolean.TRUE;
            case 4:
                return Integer.toHexString((((Number) obj).byteValue() & 255) | MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE).substring(1);
            case 5:
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue == 1 || iIntValue % 4 == 0) {
                    AbstractC9172y73.d("send join attempt=" + iIntValue);
                }
                return ug2;
            case 6:
                return Integer.toHexString((((Number) obj).byteValue() & 255) | MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE).substring(1);
            case 7:
                return Integer.valueOf(((C2493Xz) obj).e.e());
            case 8:
                return Integer.valueOf(((C2493Xz) obj).e.d());
            case 9:
                return Integer.valueOf(((C2493Xz) obj).e.b);
            case 10:
                return Integer.valueOf(((C2493Xz) obj).e.a);
            case 11:
                MZ1 mz1 = (MZ1) obj;
                if (mz1.b != 7 && !mz1.a.e.i()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 12:
                return Integer.valueOf(AbstractC0094Ax.C(((MZ1) obj).b));
            case TYPE_UINT32_VALUE:
                return Boolean.valueOf(!((MZ1) obj).a.h);
            case TYPE_ENUM_VALUE:
                return Boolean.valueOf(!((MZ1) obj).a.b());
            case TYPE_SFIXED32_VALUE:
                return Long.valueOf(((MZ1) obj).a.e.c());
            case 16:
                return Integer.valueOf(((MZ1) obj).a.e.b);
            case TYPE_SINT32_VALUE:
                return Integer.valueOf(((MZ1) obj).a.e.a);
            case TYPE_SINT64_VALUE:
                return Long.valueOf(((Number) obj).longValue());
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return Long.valueOf(((Number) obj).longValue());
            case 20:
                return AbstractC6494o8.j("l", ((Number) obj).intValue());
            case 21:
                return Boolean.valueOf(Qh3.h((String) obj) != null);
            case 22:
                return Long.valueOf(((Number) obj).longValue());
            case 23:
                ((Number) obj).longValue();
                return ug2;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return ug2;
            case 25:
                return ((C5912ly2) obj).a;
            case 26:
                C2600Yz2 c2600Yz2 = (C2600Yz2) obj;
                long j = c2600Yz2.f;
                int i = SA2.c;
                return new C9011xY(((int) (j & 4294967295L)) - AbstractC4882i63.c((int) (4294967295L & j), c2600Yz2.g.O), 0);
            case 27:
                C2600Yz2 c2600Yz3 = (C2600Yz2) obj;
                String str = c2600Yz3.g.O;
                long j2 = c2600Yz3.f;
                int i2 = SA2.c;
                int iA = AbstractC4882i63.a((int) (j2 & 4294967295L), str);
                if (iA != -1) {
                    return new C9011xY(0, iA - ((int) (4294967295L & c2600Yz3.f)));
                }
                return null;
            case 28:
                C2600Yz2 c2600Yz4 = (C2600Yz2) obj;
                Integer numE = c2600Yz4.e();
                if (numE == null) {
                    return null;
                }
                int iIntValue2 = numE.intValue();
                long j3 = c2600Yz4.f;
                int i3 = SA2.c;
                return new C9011xY(((int) (4294967295L & j3)) - iIntValue2, 0);
            default:
                C2600Yz2 c2600Yz5 = (C2600Yz2) obj;
                Integer numD = c2600Yz5.d();
                if (numD == null) {
                    return null;
                }
                int iIntValue3 = numD.intValue();
                long j4 = c2600Yz5.f;
                int i4 = SA2.c;
                return new C9011xY(0, iIntValue3 - ((int) (4294967295L & j4)));
        }
    }
}
