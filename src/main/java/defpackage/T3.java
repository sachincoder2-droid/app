package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public final class T3 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ WU R;
    public final /* synthetic */ Context S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ S72 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T3(boolean z, boolean z2, C3639dU c3639dU, Context context, NM nm, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, S72 s72, InterfaceC6123mk1 interfaceC6123mk4) {
        super(0);
        this.P = z;
        this.Q = z2;
        this.R = c3639dU;
        this.S = context;
        this.T = interfaceC6123mk1;
        this.U = interfaceC6123mk2;
        this.V = interfaceC6123mk3;
        this.W = s72;
        this.X = interfaceC6123mk4;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        if (this.P) {
            WU wu = this.R;
            boolean z = this.Q;
            S72 s72 = this.W;
            InterfaceC6123mk1 interfaceC6123mk1 = this.V;
            InterfaceC6123mk1 interfaceC6123mk2 = this.U;
            Context context = this.S;
            InterfaceC6123mk1 interfaceC6123mk3 = this.X;
            if (z) {
                interfaceC6123mk2.setValue(Boolean.FALSE);
                interfaceC6123mk1.setValue(Boolean.TRUE);
                AbstractC5030if3.f(wu, null, 0, new S3(s72, null), 3);
                if (((C0582Fp) interfaceC6123mk3.getValue()).a && !((C0582Fp) interfaceC6123mk3.getValue()).e) {
                    Ke3.d(context, "keep_character", true);
                    interfaceC6123mk3.setValue(Ke3.b(context));
                }
                if (!Settings.canDrawOverlays(context)) {
                    try {
                        context.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION", Uri.parse("package:" + context.getPackageName())).addFlags(268435456));
                    } catch (Throwable unused) {
                    }
                }
            } else {
                Boolean bool = Boolean.FALSE;
                interfaceC6123mk2.setValue(bool);
                interfaceC6123mk1.setValue(bool);
                AbstractC5030if3.f(wu, null, 0, new R3(s72, null), 3);
                if (((C0582Fp) interfaceC6123mk3.getValue()).a && !((C0582Fp) interfaceC6123mk3.getValue()).e) {
                    Ke3.d(context, "keep_character", true);
                    interfaceC6123mk3.setValue(Ke3.b(context));
                }
            }
        } else {
            this.T.setValue(Boolean.TRUE);
        }
        return UG2.a;
    }
}
