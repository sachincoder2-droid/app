package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: loaded from: classes.dex */
public final class TZ0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ C3454cm1 S;
    public final /* synthetic */ C5398k30 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TZ0(WU wu, String str, C3454cm1 c3454cm1, C5398k30 c5398k30, int i) {
        super(0);
        this.P = i;
        this.Q = wu;
        this.R = str;
        this.S = c3454cm1;
        this.T = c5398k30;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                U7.e(this.Q, this.R, this.S, this.T, "settings_guardian");
                break;
            case 1:
                U7.e(this.Q, this.R, this.S, this.T, "settings_faces");
                break;
            case 2:
                U7.n(this.Q, this.R, this.S, this.T, "license");
                break;
            case 3:
                U7.e(this.Q, this.R, this.S, this.T, "settings_accessibility");
                break;
            case 4:
                U7.e(this.Q, this.R, this.S, this.T, "chess");
                break;
            case 5:
                U7.e(this.Q, this.R, this.S, this.T, "play_friends");
                break;
            case 6:
                U7.e(this.Q, this.R, this.S, this.T, "ludo");
                break;
            case 7:
                U7.e(this.Q, this.R, this.S, this.T, "snakes");
                break;
            case 8:
                U7.e(this.Q, this.R, this.S, this.T, "carrom");
                break;
            case 9:
                U7.e(this.Q, this.R, this.S, this.T, "play_room");
                break;
            case 10:
                C3454cm1 c3454cm1 = this.S;
                if (!c3454cm1.k()) {
                    U7.n(this.Q, this.R, c3454cm1, this.T, "home");
                }
                break;
            case 11:
                C3454cm1 c3454cm2 = this.S;
                if (!c3454cm2.k()) {
                    U7.n(this.Q, this.R, c3454cm2, this.T, "games");
                }
                break;
            case 12:
                U7.n(this.Q, this.R, this.S, this.T, "license");
                break;
            case TYPE_UINT32_VALUE:
                C3454cm1 c3454cm3 = this.S;
                if (!c3454cm3.k()) {
                    U7.n(this.Q, this.R, c3454cm3, this.T, "games");
                }
                break;
            case TYPE_ENUM_VALUE:
                U7.n(this.Q, this.R, this.S, this.T, "license");
                break;
            case TYPE_SFIXED32_VALUE:
                U7.e(this.Q, this.R, this.S, this.T, "play_friends");
                break;
            case 16:
                C3454cm1 c3454cm4 = this.S;
                if (!c3454cm4.k()) {
                    U7.n(this.Q, this.R, c3454cm4, this.T, "games");
                }
                break;
            case TYPE_SINT32_VALUE:
                U7.n(this.Q, this.R, this.S, this.T, "license");
                break;
            case TYPE_SINT64_VALUE:
                U7.e(this.Q, this.R, this.S, this.T, "play_room");
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                C3454cm1 c3454cm5 = this.S;
                if (!c3454cm5.k()) {
                    U7.n(this.Q, this.R, c3454cm5, this.T, "games");
                }
                break;
            case 20:
                U7.n(this.Q, this.R, this.S, this.T, "license");
                break;
            case 21:
                C3454cm1 c3454cm6 = this.S;
                if (!c3454cm6.k()) {
                    U7.n(this.Q, this.R, c3454cm6, this.T, "games");
                }
                break;
            case 22:
                U7.n(this.Q, this.R, this.S, this.T, "license");
                break;
            case 23:
                C3454cm1 c3454cm7 = this.S;
                if (!c3454cm7.k()) {
                    U7.n(this.Q, this.R, c3454cm7, this.T, "play_friends");
                }
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                U7.e(this.Q, this.R, this.S, this.T, "play_room");
                break;
            case 25:
                U7.n(this.Q, this.R, this.S, this.T, "license");
                break;
            case 26:
                U7.e(this.Q, this.R, this.S, this.T, "settings_backup");
                break;
            case 27:
                C3454cm1 c3454cm8 = this.S;
                if (!c3454cm8.k()) {
                    U7.n(this.Q, this.R, c3454cm8, this.T, "games");
                }
                break;
            case 28:
                U7.n(this.Q, this.R, this.S, this.T, "license");
                break;
            default:
                C3454cm1 c3454cm9 = this.S;
                if (!c3454cm9.k()) {
                    U7.n(this.Q, this.R, c3454cm9, this.T, "games");
                }
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TZ0(C3454cm1 c3454cm1, WU wu, String str, C5398k30 c5398k30, int i) {
        super(0);
        this.P = i;
        this.S = c3454cm1;
        this.Q = wu;
        this.R = str;
        this.T = c5398k30;
    }
}
