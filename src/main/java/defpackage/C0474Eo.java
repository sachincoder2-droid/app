package defpackage;

import android.content.Context;
import com.getmaya.android.R;

/* JADX INFO: renamed from: Eo, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0474Eo extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 0;
    public final /* synthetic */ WU Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ Context T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0474Eo(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context, InterfaceC6123mk1 interfaceC6123mk3) {
        super(0);
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.T = context;
        this.U = interfaceC6123mk3;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                InterfaceC6123mk1 interfaceC6123mk1 = this.R;
                if (((Integer) interfaceC6123mk1.getValue()) == null) {
                    interfaceC6123mk1.setValue(Integer.valueOf(R.string.settings_safety_backup_exporting));
                    AbstractC5030if3.f(this.Q, null, 0, new C0370Do(null, this.R, this.S, this.U, this.T), 3);
                }
                break;
            default:
                InterfaceC6123mk1 interfaceC6123mk2 = this.R;
                if (!((Boolean) interfaceC6123mk2.getValue()).booleanValue()) {
                    interfaceC6123mk2.setValue(Boolean.TRUE);
                    this.S.setValue(null);
                    AbstractC5030if3.f(this.Q, null, 0, new C3779e02(null, this.S, this.U, this.R, this.T), 3);
                }
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0474Eo(C3639dU c3639dU, InterfaceC6123mk1 interfaceC6123mk1, Context context, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3) {
        super(0);
        this.Q = c3639dU;
        this.R = interfaceC6123mk1;
        this.T = context;
        this.S = interfaceC6123mk2;
        this.U = interfaceC6123mk3;
    }
}
