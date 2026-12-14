package defpackage;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public final class DD2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ FD2 Q;
    public final /* synthetic */ C8322uy1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DD2(FD2 fd2, C8322uy1 c8322uy1, int i) {
        super(0);
        this.P = i;
        this.Q = fd2;
        this.R = c8322uy1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        FD2 fd2 = this.Q;
        C8322uy1 c8322uy1 = this.R;
        switch (this.P) {
            case 0:
                int iH = c8322uy1.h();
                SharedPreferences.Editor editorEdit = fd2.b.edit();
                C8930xD2 c8930xD2 = C8930xD2.a;
                editorEdit.putInt("photos", AbstractC9316yf3.i(iH, 0, 6)).apply();
                break;
            default:
                int iH2 = c8322uy1.h();
                SharedPreferences.Editor editorEdit2 = fd2.b.edit();
                C8930xD2 c8930xD3 = C8930xD2.a;
                editorEdit2.putInt("siren_sec", AbstractC9316yf3.i(iH2, 0, 120)).apply();
                break;
        }
        return ug2;
    }
}
