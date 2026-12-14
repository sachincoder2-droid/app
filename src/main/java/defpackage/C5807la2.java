package defpackage;

import com.getmaya.android.automation.MayaAccessibilityService;

/* JADX INFO: renamed from: la2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5807la2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ boolean R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5807la2(ET2 et2, MayaAccessibilityService mayaAccessibilityService, String str, boolean z, boolean z2) {
        super(0);
        this.S = et2;
        this.T = mayaAccessibilityService;
        this.U = str;
        this.Q = z;
        this.R = z2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                return new C6343na2(this.Q, (GY) this.S, (EnumC6611oa2) this.T, (InterfaceC0139Bi0) this.U, this.R);
            default:
                US2 us2E = ((ET2) this.S).E((MayaAccessibilityService) this.T, (String) this.U, this.Q, this.R);
                if (us2E != US2.O) {
                    return us2E;
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5807la2(boolean z, GY gy, EnumC6611oa2 enumC6611oa2, InterfaceC0139Bi0 interfaceC0139Bi0, boolean z2) {
        super(0);
        this.Q = z;
        this.S = gy;
        this.T = enumC6611oa2;
        this.U = interfaceC0139Bi0;
        this.R = z2;
    }
}
