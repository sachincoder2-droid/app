package defpackage;

/* JADX INFO: renamed from: yA0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9184yA0 implements InterfaceC2232Vl2 {
    public Object O;
    public Object P;
    public final UF2 Q;
    public final C9126xy1 R;
    public C1856Rv2 S;
    public boolean T;
    public boolean U;
    public long V;
    public final /* synthetic */ BA0 W;

    public C9184yA0(BA0 ba0, Number number, Number number2, UF2 uf2, InterfaceC9302yd interfaceC9302yd) {
        this.W = ba0;
        this.O = number;
        this.P = number2;
        this.Q = uf2;
        this.R = T03.h(number, H53.Y);
        this.S = new C1856Rv2(interfaceC9302yd, uf2, this.O, this.P, null);
    }

    @Override // defpackage.InterfaceC2232Vl2
    public final Object getValue() {
        return this.R.getValue();
    }
}
