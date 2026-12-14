package defpackage;

/* JADX INFO: renamed from: lJ0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C5737lJ0 extends AbstractC7625sM1 implements ZE0 {
    public final /* synthetic */ int V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5737lJ0(int i, int i2, Class cls, Object obj, String str, String str2) {
        super(obj, cls, str, str2, i);
        this.V = i2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        return get();
    }

    @Override // defpackage.AbstractC2481Xw
    public final RE0 c() {
        DQ1.a.getClass();
        return this;
    }

    @Override // defpackage.ZE0
    public final Object get() {
        switch (this.V) {
            case 0:
                return ((InterfaceC2232Vl2) this.P).getValue();
            case 1:
                return ((InterfaceC2232Vl2) this.P).getValue();
            case 2:
                return this.P.getClass().getSimpleName();
            default:
                return ((InterfaceC2232Vl2) this.P).getValue();
        }
    }
}
