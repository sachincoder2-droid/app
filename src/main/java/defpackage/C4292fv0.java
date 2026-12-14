package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.automation.MayaNotificationListener;

/* JADX INFO: renamed from: fv0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4292fv0 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P = 1;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ int R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4292fv0(C7773sv0 c7773sv0, int i, Context context, KF0 kf0, InterfaceC6123mk1 interfaceC6123mk1) {
        super(0);
        this.T = c7773sv0;
        this.R = i;
        this.Q = context;
        this.U = kf0;
        this.S = interfaceC6123mk1;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x003e  */
    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Object nu1;
        EnumC0288Ct1 enumC0288Ct1;
        boolean z = true;
        switch (this.P) {
            case 0:
                EnumC8041tv0 enumC8041tv0 = EnumC8041tv0.O;
                C7773sv0 c7773sv0 = (C7773sv0) this.T;
                EnumC8041tv0 enumC8041tv1 = c7773sv0.a;
                z = enumC8041tv1 == enumC8041tv0;
                InterfaceC6123mk1 interfaceC6123mk1 = this.S;
                if (z && this.R == 2) {
                    interfaceC6123mk1.setValue(Boolean.TRUE);
                } else if (enumC8041tv1 == enumC8041tv0) {
                    SharedPreferences.Editor editorEdit = this.Q.getApplicationContext().getSharedPreferences("maya_agentic", 0).edit();
                    editorEdit.putString("voice", "hunter_local");
                    editorEdit.apply();
                    K7.d.a();
                    ((InterfaceC0035Ai0) this.U).a();
                } else if (c7773sv0.c == 9) {
                    interfaceC6123mk1.setValue(Boolean.TRUE);
                }
                break;
            default:
                InterfaceC6123mk1 interfaceC6123mk2 = this.S;
                String str = (String) interfaceC6123mk2.getValue();
                if (str != null) {
                    try {
                        nu1 = EnumC0288Ct1.valueOf(str);
                    } catch (Throwable th) {
                        nu1 = new NU1(th);
                    }
                    if (nu1 instanceof NU1) {
                        nu1 = null;
                    }
                    enumC0288Ct1 = (EnumC0288Ct1) nu1;
                } else {
                    enumC0288Ct1 = null;
                }
                interfaceC6123mk2.setValue(null);
                int i = enumC0288Ct1 == null ? -1 : AbstractC3289c92.a[enumC0288Ct1.ordinal()];
                Context context = this.Q;
                if (i == 1) {
                    C3775e c3775e = C3775e.a;
                    if (C3775e.l(context) != EnumC6721p.R) {
                        z = false;
                    }
                } else if (i != 2) {
                    z = false;
                } else {
                    InterfaceC0139Bi0 interfaceC0139Bi0 = MayaNotificationListener.O;
                    if (C7324rE0.A(context)) {
                        z = false;
                    }
                }
                if (this.R >= 33 && enumC0288Ct1 != null && z) {
                    ((InterfaceC6123mk1) this.U).setValue(Boolean.TRUE);
                    C2544Yl2 c2544Yl2 = C9106xt1.a;
                    C9106xt1.a(context, EnumC9642zt1.U, 3, null, 8);
                }
                C2544Yl2 c2544Yl3 = C9106xt1.a;
                C9106xt1.a(context, EnumC9642zt1.V, 0, (InterfaceC0139Bi0) this.T, 4);
                break;
        }
        return UG2.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4292fv0(Context context, int i, C6742p4 c6742p4, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2) {
        super(0);
        this.Q = context;
        this.R = i;
        this.T = c6742p4;
        this.S = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
    }
}
