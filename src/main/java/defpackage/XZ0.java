package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class XZ0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ C3454cm1 S;
    public final /* synthetic */ C5398k30 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ XZ0(WU wu, String str, C3454cm1 c3454cm1, C5398k30 c5398k30, int i) {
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
                U7.n(this.Q, this.R, this.S, this.T, "license");
                break;
            case 1:
                U7.n(this.Q, this.R, this.S, this.T, "license");
                break;
            case 2:
                U7.e(this.Q, this.R, this.S, this.T, "settings_whatsapp_groups");
                break;
            case 3:
                U7.e(this.Q, this.R, this.S, this.T, "settings_lock_credentials");
                break;
            case 4:
                U7.e(this.Q, this.R, this.S, this.T, "settings_faces_capture");
                break;
            case 5:
                U7.e(this.Q, this.R, this.S, this.T, "settings_face_lock");
                break;
            case 6:
                U7.e(this.Q, this.R, this.S, this.T, "settings_face_attempts");
                break;
            case 7:
                U7.n(this.Q, this.R, this.S, this.T, "license");
                break;
            case 8:
                U7.e(this.Q, this.R, this.S, this.T, "awareness_log");
                break;
            case 9:
                C3454cm1 c3454cm1 = this.S;
                U7.c(this.Q, this.T, c3454cm1, this.R);
                break;
            case 10:
                C3454cm1 c3454cm2 = this.S;
                U7.c(this.Q, this.T, c3454cm2, this.R);
                break;
            case 11:
                U7.e(this.Q, this.R, this.S, this.T, "qr_scan");
                break;
            case 12:
                U7.n(this.Q, this.R, this.S, this.T, "license");
                break;
            case TYPE_UINT32_VALUE:
                U7.n(this.Q, this.R, this.S, this.T, "license");
                break;
            case TYPE_ENUM_VALUE:
                U7.n(this.Q, this.R, this.S, this.T, "license");
                break;
            default:
                U7.n(this.Q, this.R, this.S, this.T, "home");
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ XZ0(C3454cm1 c3454cm1, WU wu, String str, C5398k30 c5398k30, int i) {
        super(0);
        this.P = i;
        this.S = c3454cm1;
        this.Q = wu;
        this.R = str;
        this.T = c5398k30;
    }
}
