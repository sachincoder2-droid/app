package defpackage;

/* JADX INFO: renamed from: Yn2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2552Yn2 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ EnumC0577Fn2 Q;
    public final /* synthetic */ S72 R;
    public final /* synthetic */ InterfaceC6123mk1 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2552Yn2(EnumC0577Fn2 enumC0577Fn2, S72 s72, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(0);
        this.P = i;
        this.Q = enumC0577Fn2;
        this.R = s72;
        this.S = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                InterfaceC6123mk1 interfaceC6123mk1 = this.S;
                EnumC0577Fn2 enumC0577Fn2 = this.Q;
                interfaceC6123mk1.setValue(enumC0577Fn2);
                this.R.l().edit().putString("subagent_spread", enumC0577Fn2.O).apply();
                break;
            default:
                InterfaceC6123mk1 interfaceC6123mk2 = this.S;
                EnumC0577Fn2 enumC0577Fn3 = this.Q;
                interfaceC6123mk2.setValue(enumC0577Fn3);
                this.R.l().edit().putString("subagent_spread", enumC0577Fn3.O).apply();
                break;
        }
        return UG2.a;
    }
}
