package defpackage;

/* JADX INFO: renamed from: ci2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3438ci2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C2528Yh2 Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3438ci2(int i, InterfaceC6123mk1 interfaceC6123mk1, C2528Yh2 c2528Yh2) {
        super(1);
        this.P = i;
        this.Q = c2528Yh2;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                String str = (String) obj;
                this.R.setValue(str);
                this.Q.a.edit().putString("handle", AbstractC5868ln2.s0(str).toString()).apply();
                break;
            case 1:
                String str2 = (String) obj;
                this.R.setValue(str2);
                this.Q.a.edit().putString("caption_tone", AbstractC5868ln2.s0(str2).toString()).apply();
                break;
            default:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                this.R.setValue(bool);
                AbstractC6494o8.p(this.Q.a, "daily_auto", zBooleanValue);
                break;
        }
        return UG2.a;
    }
}
