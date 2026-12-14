package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class BQ extends HH0 implements InterfaceC0035Ai0 {
    public static final BQ Q = new BQ(0, 0);
    public static final BQ R = new BQ(0, 1);
    public static final BQ S = new BQ(0, 2);
    public static final BQ T = new BQ(0, 3);
    public static final BQ U = new BQ(0, 4);
    public static final BQ V = new BQ(0, 5);
    public static final BQ W = new BQ(0, 6);
    public static final BQ X = new BQ(0, 7);
    public static final BQ Y = new BQ(0, 8);
    public static final BQ Z = new BQ(0, 9);
    public static final BQ a0 = new BQ(0, 10);
    public static final BQ b0 = new BQ(0, 11);
    public static final BQ c0 = new BQ(0, 12);
    public static final BQ d0 = new BQ(0, 13);
    public static final BQ e0 = new BQ(0, 14);
    public static final BQ f0 = new BQ(0, 15);
    public static final BQ g0 = new BQ(0, 16);
    public static final BQ h0 = new BQ(0, 17);
    public static final BQ i0 = new BQ(0, 18);
    public static final BQ j0 = new BQ(0, 19);
    public static final BQ k0 = new BQ(0, 20);
    public static final BQ l0 = new BQ(0, 21);
    public static final BQ m0 = new BQ(0, 22);
    public static final BQ n0 = new BQ(0, 23);
    public static final BQ o0 = new BQ(0, 24);
    public static final BQ p0 = new BQ(0, 25);
    public static final BQ q0 = new BQ(0, 26);
    public static final BQ r0 = new BQ(0, 27);
    public static final BQ s0 = new BQ(0, 28);
    public static final BQ t0 = new BQ(0, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BQ(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                CQ.b("LocalDensity");
                throw null;
            case 1:
                CQ.b("LocalFocusManager");
                throw null;
            case 2:
                CQ.b("LocalFontFamilyResolver");
                throw null;
            case 3:
                CQ.b("LocalFontLoader");
                throw null;
            case 4:
                CQ.b("LocalGraphicsContext");
                throw null;
            case 5:
                CQ.b("LocalHapticFeedback");
                throw null;
            case 6:
                CQ.b("LocalInputManager");
                throw null;
            case 7:
                CQ.b("LocalLayoutDirection");
                throw null;
            case 8:
                return null;
            case 9:
                return Boolean.FALSE;
            case 10:
            case 11:
                return null;
            case 12:
                CQ.b("LocalTextToolbar");
                throw null;
            case TYPE_UINT32_VALUE:
                CQ.b("LocalUriHandler");
                throw null;
            case TYPE_ENUM_VALUE:
                CQ.b("LocalViewConfiguration");
                throw null;
            case TYPE_SFIXED32_VALUE:
                CQ.b("LocalWindowInfo");
                throw null;
            case 16:
                AbstractC5255jW2.d("Unexpected call to default provider");
                throw null;
            case TYPE_SINT32_VALUE:
                return new C8427vM(C8427vM.b);
            case TYPE_SINT64_VALUE:
                return Boolean.FALSE;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return Boolean.FALSE;
            case 20:
                return new LinkedHashMap();
            case 21:
                return Long.valueOf(System.currentTimeMillis());
            case 22:
                return Boolean.TRUE;
            case 23:
                C3208br2 c3208br2 = AbstractC5135j40.a;
                byte[] bArr = new byte[8640];
                double d = 0.0d;
                for (int i = 0; i < 4320; i++) {
                    double d2 = ((double) i) / ((double) 4320);
                    d += (((d2 * 80.0d) + 480.0d) * 6.283185307179586d) / ((double) 24000);
                    int i2 = AbstractC9316yf3.i((int) ((((Math.sin(2.0d * d) * 0.22d) + Math.sin(d)) / 1.22d) * (0.5d - (Math.cos(d2 * 6.283185307179586d) * 0.5d)) * 0.1d * ((double) 32767)), -32768, 32767);
                    int i3 = i * 2;
                    bArr[i3] = (byte) (i2 & 255);
                    bArr[i3 + 1] = (byte) ((i2 >> 8) & 255);
                }
                return bArr;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return Boolean.TRUE;
            case 25:
                C5582kj0 c5582kj0 = C5582kj0.a;
                C5582kj0.b();
                return UG2.a;
            case 26:
                return Boolean.FALSE;
            case 27:
                return UG2.a;
            case 28:
                synchronized (C0939Ja0.a) {
                    C0939Ja0.e(Long.MAX_VALUE, "settings");
                }
                return UG2.a;
            default:
                AbstractC6078mb0.a();
                return UG2.a;
        }
    }
}
