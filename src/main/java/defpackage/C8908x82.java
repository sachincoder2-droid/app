package defpackage;

import android.content.SharedPreferences;

/* JADX INFO: renamed from: x82, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8908x82 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ S72 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8908x82(int i, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, S72 s72) {
        super(0);
        this.P = i;
        this.Q = s72;
        this.R = interfaceC6123mk1;
        this.S = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                String str = (String) this.R.getValue();
                S72 s72 = this.Q;
                s72.l().edit().putString("maps_api_key", AbstractC5868ln2.s0(str).toString()).apply();
                s72.B();
                this.S.setValue(Boolean.TRUE);
                break;
            default:
                String str2 = (String) this.R.getValue();
                S72 s73 = this.Q;
                SharedPreferences.Editor editorEdit = s73.l().edit();
                S72.g.getClass();
                editorEdit.putString("youtube_api_key", C3809e62.h(str2)).apply();
                s73.B();
                this.S.setValue(Boolean.TRUE);
                break;
        }
        return UG2.a;
    }
}
