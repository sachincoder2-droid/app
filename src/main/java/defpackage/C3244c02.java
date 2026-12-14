package defpackage;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: c02, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3244c02 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Context Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3244c02(int i, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, Context context) {
        super(0);
        this.P = i;
        this.Q = context;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutInt;
        switch (this.P) {
            case 0:
                C4309fz1.a.s(this.Q);
                this.R.setValue(Boolean.FALSE);
                this.S.setValue(null);
                break;
            default:
                C4309fz1 c4309fz1 = C4309fz1.a;
                int iIntValue = ((Number) this.R.getValue()).intValue();
                SharedPreferences sharedPreferencesR = c4309fz1.r(this.Q);
                if (sharedPreferencesR != null && (editorEdit = sharedPreferencesR.edit()) != null && (editorPutInt = editorEdit.putInt("segment_ms", AbstractC9316yf3.i(iIntValue, 80, 400))) != null) {
                    editorPutInt.apply();
                }
                this.S.setValue(null);
                break;
        }
        return UG2.a;
    }
}
