package defpackage;

import android.graphics.BlendModeColorFilter;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: renamed from: Fq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0586Fq {
    public static final C0586Fq a = new C0586Fq();

    public final BlendModeColorFilter a(long j, int i) {
        O9.i();
        return O9.e(Qh3.n(j), T93.c(i));
    }

    public final C0482Eq b(BlendModeColorFilter blendModeColorFilter) {
        int i;
        long jB = Qh3.b(blendModeColorFilter.getColor());
        switch (P9.a[blendModeColorFilter.getMode().ordinal()]) {
            case 1:
                i = 0;
                break;
            case 2:
                i = 1;
                break;
            case 3:
                i = 2;
                break;
            case 4:
            default:
                i = 3;
                break;
            case 5:
                i = 4;
                break;
            case 6:
                i = 5;
                break;
            case 7:
                i = 6;
                break;
            case 8:
                i = 7;
                break;
            case 9:
                i = 8;
                break;
            case 10:
                i = 9;
                break;
            case 11:
                i = 10;
                break;
            case 12:
                i = 11;
                break;
            case TYPE_UINT32_VALUE:
                i = 12;
                break;
            case TYPE_ENUM_VALUE:
                i = 13;
                break;
            case TYPE_SFIXED32_VALUE:
                i = 14;
                break;
            case 16:
                i = 15;
                break;
            case TYPE_SINT32_VALUE:
                i = 16;
                break;
            case TYPE_SINT64_VALUE:
                i = 17;
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                i = 18;
                break;
            case 20:
                i = 19;
                break;
            case 21:
                i = 20;
                break;
            case 22:
                i = 21;
                break;
            case 23:
                i = 22;
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                i = 23;
                break;
            case 25:
                i = 24;
                break;
            case 26:
                i = 25;
                break;
            case 27:
                i = 26;
                break;
            case 28:
                i = 27;
                break;
            case 29:
                i = 28;
                break;
        }
        return new C0482Eq(jB, i, blendModeColorFilter);
    }
}
