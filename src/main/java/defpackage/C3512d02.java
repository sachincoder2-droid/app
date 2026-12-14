package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.R;
import java.io.File;

/* JADX INFO: renamed from: d02, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3512d02 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;
    public final /* synthetic */ InterfaceC6123mk1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ InterfaceC6123mk1 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3512d02(Context context, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, int i) {
        super(0);
        this.P = i;
        this.Q = context;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
        this.T = interfaceC6123mk3;
        this.U = interfaceC6123mk4;
        this.V = interfaceC6123mk5;
        this.W = interfaceC6123mk6;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        SharedPreferences.Editor editorEdit2;
        SharedPreferences.Editor editorRemove;
        UG2 ug2 = UG2.a;
        InterfaceC6123mk1 interfaceC6123mk1 = this.V;
        InterfaceC6123mk1 interfaceC6123mk2 = this.W;
        InterfaceC6123mk1 interfaceC6123mk3 = this.U;
        InterfaceC6123mk1 interfaceC6123mk4 = this.T;
        InterfaceC6123mk1 interfaceC6123mk5 = this.S;
        InterfaceC6123mk1 interfaceC6123mk6 = this.R;
        Context context = this.Q;
        C4309fz1 c4309fz1 = C4309fz1.a;
        switch (this.P) {
            case 0:
                String str = (String) interfaceC6123mk6.getValue();
                String strA = BD1.a(str);
                if (strA == null) {
                    SharedPreferences sharedPreferencesR = c4309fz1.r(context);
                    if (sharedPreferencesR == null) {
                        strA = "This phone can't store the credential securely (its keystore isn't working), so the feature is off. Keeping a pattern or PIN unencrypted is not a trade worth making.";
                    } else {
                        sharedPreferencesR.edit().putString("pin", AbstractC5868ln2.s0(str).toString()).apply();
                        c4309fz1.s(context);
                        C4309fz1.t(context, true);
                        File file = AbstractC3806e6.a;
                        AbstractC0094Ax.u("PIN saved (", AbstractC5868ln2.s0(str).toString().length(), " digits)");
                        strA = null;
                    }
                }
                if (strA == null) {
                    interfaceC6123mk3.setValue(c4309fz1.q(context));
                    interfaceC6123mk6.setValue("");
                    interfaceC6123mk1.setValue(Boolean.FALSE);
                    interfaceC6123mk2.setValue(null);
                    AbstractC7718sh3.b(interfaceC6123mk5, interfaceC6123mk4, AbstractC8765wc3.h(context, R.string.settings_safety_screenlock_note_pin_saved, new Object[0]), EnumC4567gx.O);
                } else {
                    AbstractC7718sh3.b(interfaceC6123mk5, interfaceC6123mk4, strA, EnumC4567gx.P);
                }
                break;
            default:
                SharedPreferences sharedPreferencesR2 = c4309fz1.r(context);
                if (sharedPreferencesR2 != null && (editorEdit2 = sharedPreferencesR2.edit()) != null && (editorRemove = editorEdit2.remove("pin")) != null) {
                    editorRemove.apply();
                }
                if (!c4309fz1.f(context)) {
                    SharedPreferences sharedPreferencesR3 = c4309fz1.r(context);
                    if (sharedPreferencesR3 != null && (editorEdit = sharedPreferencesR3.edit()) != null && (editorPutBoolean = editorEdit.putBoolean("enabled", false)) != null) {
                        editorPutBoolean.apply();
                    }
                    C4309fz1.t(context, false);
                }
                AbstractC3806e6.c("PIN forgotten");
                interfaceC6123mk6.setValue("");
                interfaceC6123mk5.setValue("");
                interfaceC6123mk4.setValue(Boolean.valueOf(c4309fz1.k(context)));
                interfaceC6123mk3.setValue(null);
                AbstractC7718sh3.b(interfaceC6123mk1, interfaceC6123mk2, AbstractC8765wc3.h(context, R.string.settings_safety_screenlock_note_pin_cleared, new Object[0]), EnumC4567gx.O);
                break;
        }
        return ug2;
    }
}
