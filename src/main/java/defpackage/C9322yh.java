package defpackage;

/* JADX INFO: renamed from: yh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9322yh extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C5303jh Q;
    public final /* synthetic */ C8322uy1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9322yh(C5303jh c5303jh, C8322uy1 c8322uy1, int i) {
        super(1);
        this.P = i;
        this.Q = c5303jh;
        this.R = c8322uy1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                this.Q.a.edit().putString("relock", ((EnumC0627Ga0) obj).O).apply();
                AbstractC6494o8.o(1, this.R);
                break;
            case 1:
                this.Q.a.edit().putString("voice_mode", ((EnumC0338Dg) obj).O).apply();
                AbstractC6494o8.o(1, this.R);
                break;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                AbstractC6494o8.p(this.Q.a, "on", zBooleanValue);
                if (zBooleanValue) {
                    C1381Nh.O.f("settings");
                }
                AbstractC4207fb3.l(this.R);
                break;
            case 3:
                this.Q.a.edit().putString("relock", ((EnumC0627Ga0) obj).O).apply();
                AbstractC4207fb3.l(this.R);
                break;
            case 4:
                this.Q.a.edit().putString("voice_mode", ((EnumC0338Dg) obj).O).apply();
                AbstractC4207fb3.l(this.R);
                break;
            case 5:
                AbstractC6494o8.p(this.Q.a, "shots_blocked", ((Boolean) obj).booleanValue());
                AbstractC4207fb3.l(this.R);
                break;
            default:
                AbstractC6494o8.p(this.Q.a, "hide_content", ((Boolean) obj).booleanValue());
                AbstractC4207fb3.l(this.R);
                break;
        }
        return UG2.a;
    }
}
