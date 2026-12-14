package defpackage;

import com.getmaya.android.core.MayaForegroundService;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: renamed from: kZ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5533kZ0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ C3454cm1 S;
    public final /* synthetic */ C5398k30 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5533kZ0(WU wu, C5398k30 c5398k30, C3454cm1 c3454cm1, String str) {
        super(0);
        this.P = 21;
        this.R = str;
        this.S = c3454cm1;
        this.Q = wu;
        this.T = c5398k30;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        InterfaceC0035Ai0 interfaceC0035Ai0;
        switch (this.P) {
            case 0:
                GD0 gd0 = MayaForegroundService.T5;
                GD0.j();
                U7.n(this.Q, this.R, this.S, this.T, "settings_personal");
                break;
            case 1:
                GD0 gd1 = MayaForegroundService.T5;
                C2544Yl2 c2544Yl2 = MayaForegroundService.z7;
                EnumC8815wn2 enumC8815wn2 = EnumC8815wn2.O;
                c2544Yl2.getClass();
                c2544Yl2.j(null, enumC8815wn2);
                U7.n(this.Q, this.R, this.S, this.T, "settings_maya");
                break;
            case 2:
                U7.n(this.Q, this.R, this.S, this.T, "settings_search");
                break;
            case 3:
                U7.n(this.Q, this.R, this.S, this.T, "settings_accessibility");
                break;
            case 4:
                U7.n(this.Q, this.R, this.S, this.T, "settings");
                break;
            case 5:
                U7.n(this.Q, this.R, this.S, this.T, "maya_rules");
                break;
            case 6:
                U7.n(this.Q, this.R, this.S, this.T, "pc_hub");
                break;
            case 7:
                U7.n(this.Q, this.R, this.S, this.T, "privacy");
                break;
            case 8:
                U7.n(this.Q, this.R, this.S, this.T, "about");
                break;
            case 9:
                U7.n(this.Q, this.R, this.S, this.T, "license");
                break;
            case 10:
                U7.n(this.Q, this.R, this.S, this.T, "notices");
                break;
            case 11:
                U7.n(this.Q, this.R, this.S, this.T, "home");
                break;
            case 12:
                U7.n(this.Q, this.R, this.S, this.T, "maya_home");
                break;
            case TYPE_UINT32_VALUE:
                U7.n(this.Q, this.R, this.S, this.T, "markets");
                break;
            case TYPE_ENUM_VALUE:
                U7.n(this.Q, this.R, this.S, this.T, "marketing");
                break;
            case TYPE_SFIXED32_VALUE:
                U7.n(this.Q, this.R, this.S, this.T, "documents");
                break;
            case 16:
                U7.n(this.Q, this.R, this.S, this.T, "my_pictures");
                break;
            case TYPE_SINT32_VALUE:
                U7.n(this.Q, this.R, this.S, this.T, "code_projects");
                break;
            case TYPE_SINT64_VALUE:
                U7.n(this.Q, this.R, this.S, this.T, "terminal");
                break;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                U7.n(this.Q, this.R, this.S, this.T, "games");
                break;
            case 20:
                U7.n(this.Q, this.R, this.S, this.T, "notices");
                break;
            case 21:
                if (AbstractC2894ag3.b(this.R, "whiteboard")) {
                    U7.c(this.Q, this.T, this.S, this.R);
                } else if (!AbstractC2894ag3.b(this.R, "chess") || (interfaceC0035Ai0 = AbstractC3167bh3.a) == null || !((Boolean) interfaceC0035Ai0.a()).booleanValue()) {
                    this.S.k();
                }
                break;
            case 22:
                U7.n(this.Q, this.R, this.S, this.T, "notices");
                break;
            case 23:
                U7.n(this.Q, this.R, this.S, this.T, "license");
                break;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                U7.e(this.Q, this.R, this.S, this.T, "play_room");
                break;
            case 25:
                U7.n(this.Q, this.R, this.S, this.T, "terminal");
                break;
            case 26:
                U7.n(this.Q, this.R, this.S, this.T, "settings_accessibility");
                break;
            case 27:
                U7.e(this.Q, this.R, this.S, this.T, "settings_app_lock");
                break;
            case 28:
                U7.e(this.Q, this.R, this.S, this.T, "settings_optional");
                break;
            default:
                U7.e(this.Q, this.R, this.S, this.T, "settings_battery");
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5533kZ0(WU wu, String str, C3454cm1 c3454cm1, C5398k30 c5398k30, int i) {
        super(0);
        this.P = i;
        this.Q = wu;
        this.R = str;
        this.S = c3454cm1;
        this.T = c5398k30;
    }
}
