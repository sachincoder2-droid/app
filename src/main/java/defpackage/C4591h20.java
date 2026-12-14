package defpackage;

/* JADX INFO: renamed from: h20, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4591h20 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C4696hQ1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C4591h20(C4696hQ1 c4696hQ1, int i) {
        super(1);
        this.P = i;
        this.Q = c4696hQ1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                C4859i20 c4859i20 = (C4859i20) obj;
                if (!c4859i20.a0) {
                    return EnumC2779aF2.P;
                }
                if (!(c4859i20.c0 == null)) {
                    Cf3.d("DragAndDropTarget self reference must be null at the start of a drag and drop session");
                    throw null;
                }
                c4859i20.c0 = null;
                C4696hQ1 c4696hQ1 = this.Q;
                c4696hQ1.O = c4696hQ1.O;
                return EnumC2779aF2.O;
            case 1:
                if (!((C8417vJ1) obj).d0) {
                    return EnumC2779aF2.O;
                }
                this.Q.O = false;
                return EnumC2779aF2.Q;
            default:
                if (((N22) obj).f.a.a.O.length() > 0) {
                    this.Q.O = false;
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4591h20(LW1 lw1, C4859i20 c4859i20, C4696hQ1 c4696hQ1) {
        super(1);
        this.P = 0;
        this.Q = c4696hQ1;
    }
}
