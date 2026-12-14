package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class U91 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ boolean P;
    public final /* synthetic */ boolean Q;
    public final /* synthetic */ C3937eb1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U91(boolean z, boolean z2, C3937eb1 c3937eb1) {
        super(0);
        this.P = z;
        this.Q = z2;
        this.R = c3937eb1;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        return Boolean.valueOf((!this.P || this.Q || this.R.T.e == FC0.O || Zf3.a) ? false : true);
    }
}
