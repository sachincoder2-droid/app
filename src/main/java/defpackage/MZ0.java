package defpackage;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: loaded from: classes.dex */
public final class MZ0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ C3454cm1 S;
    public final /* synthetic */ C5398k30 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MZ0(WU wu, String str, C3454cm1 c3454cm1, C5398k30 c5398k30, int i) {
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
                U7.e(this.Q, this.R, this.S, this.T, "settings_voice_engine");
                break;
            case 1:
                U7.e(this.Q, this.R, this.S, this.T, "settings_social");
                break;
            case 2:
                U7.e(this.Q, this.R, this.S, this.T, "settings_backup");
                break;
            case 3:
                U7.e(this.Q, this.R, this.S, this.T, "advanced");
                break;
            case 4:
                U7.e(this.Q, this.R, this.S, this.T, "settings_app_lock");
                break;
            case 5:
                U7.e(this.Q, this.R, this.S, this.T, "settings_search");
                break;
            case 6:
                U7.e(this.Q, this.R, this.S, this.T, "settings_personal");
                break;
            case 7:
                U7.e(this.Q, this.R, this.S, this.T, "settings_maya");
                break;
            case 8:
                U7.e(this.Q, this.R, this.S, this.T, "settings_secret");
                break;
            case 9:
                U7.e(this.Q, this.R, this.S, this.T, "settings_subagents");
                break;
            case 10:
                U7.e(this.Q, this.R, this.S, this.T, "settings_skills");
                break;
            case 11:
                U7.e(this.Q, this.R, this.S, this.T, "settings_email");
                break;
            case 12:
                U7.e(this.Q, this.R, this.S, this.T, "settings_autoreply");
                break;
            case TYPE_UINT32_VALUE:
                U7.e(this.Q, this.R, this.S, this.T, "settings_connectors");
                break;
            case TYPE_ENUM_VALUE:
                U7.e(this.Q, this.R, this.S, this.T, "key_setup");
                break;
            case TYPE_SFIXED32_VALUE:
                U7.n(this.Q, this.R, this.S, this.T, "home");
                break;
            case 16:
                U7.e(this.Q, this.R, this.S, this.T, "settings_secret");
                break;
            case TYPE_SINT32_VALUE:
                U7.e(this.Q, this.R, this.S, this.T, "settings_voice_engine");
                break;
            case TYPE_SINT64_VALUE:
                U7.e(this.Q, this.R, this.S, this.T, "settings_autoreply");
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                U7.e(this.Q, this.R, this.S, this.T, "settings_sos");
                break;
            case 20:
                U7.e(this.Q, this.R, this.S, this.T, "settings_touch_guard");
                break;
            case 21:
                U7.e(this.Q, this.R, this.S, this.T, "settings_awareness");
                break;
            case 22:
                U7.e(this.Q, this.R, this.S, this.T, "settings_theme");
                break;
            case 23:
                U7.e(this.Q, this.R, this.S, this.T, "permissions");
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                U7.e(this.Q, this.R, this.S, this.T, "awareness_log");
                break;
            case 25:
                U7.e(this.Q, this.R, this.S, this.T, "event_triggers");
                break;
            case 26:
                U7.e(this.Q, this.R, this.S, this.T, "settings_screen_lock");
                break;
            case 27:
                U7.e(this.Q, this.R, this.S, this.T, "settings_appearance");
                break;
            case 28:
                U7.e(this.Q, this.R, this.S, this.T, "settings_behaviour");
                break;
            default:
                U7.e(this.Q, this.R, this.S, this.T, "settings_typing");
                break;
        }
        return UG2.a;
    }
}
