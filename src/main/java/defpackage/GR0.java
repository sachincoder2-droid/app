package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class GR0 extends AbstractC4112fE1 {
    public final /* synthetic */ int b;
    public final Object c;

    public /* synthetic */ GR0(Object obj, int i) {
        this.b = i;
        this.c = obj;
    }

    @Override // defpackage.AbstractC4112fE1
    public final EnumC8144uI0 b() {
        switch (this.b) {
            case 0:
                return ((FR0) this.c).getLayoutDirection();
            default:
                return ((C6608oa) ((InterfaceC1443Nw1) this.c)).getLayoutDirection();
        }
    }

    @Override // defpackage.AbstractC4112fE1
    public final int c() {
        switch (this.b) {
            case 0:
                return ((FR0) this.c).m0();
            default:
                return ((C6608oa) ((InterfaceC1443Nw1) this.c)).getRoot().l0.r.O;
        }
    }
}
