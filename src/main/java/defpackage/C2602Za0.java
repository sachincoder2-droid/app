package defpackage;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: Za0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2602Za0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ C0835Ia0 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ C8322uy1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2602Za0(C0835Ia0 c0835Ia0, InterfaceC6123mk1 interfaceC6123mk1, C8322uy1 c8322uy1) {
        super(1);
        this.Q = c0835Ia0;
        this.R = interfaceC6123mk1;
        this.S = c8322uy1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C0835Ia0 c0835Ia0 = this.Q;
                C8322uy1 c8322uy1 = this.S;
                if (zBooleanValue) {
                    AbstractC6494o8.p(c0835Ia0.a, "liveness", true);
                    F73.c(c8322uy1.h() + 1, c8322uy1);
                } else {
                    this.R.setValue(new X90(c0835Ia0, c8322uy1, 7));
                }
                break;
            default:
                this.Q.a.edit().putStringSet("app_lock_pkgs", new HashSet((Set) obj)).apply();
                this.R.setValue(Boolean.FALSE);
                C8322uy1 c8322uy2 = this.S;
                F73.c(c8322uy2.h() + 1, c8322uy2);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2602Za0(C0835Ia0 c0835Ia0, C8322uy1 c8322uy1, InterfaceC6123mk1 interfaceC6123mk1) {
        super(1);
        this.Q = c0835Ia0;
        this.S = c8322uy1;
        this.R = interfaceC6123mk1;
    }
}
