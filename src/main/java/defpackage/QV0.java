package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class QV0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC6123mk1 S;
    public int T;
    public final /* synthetic */ C3644dV0 U;
    public final /* synthetic */ String V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ C0029Ag2 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QV0(C3644dV0 c3644dV0, String str, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, C0029Ag2 c0029Ag2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c3644dV0;
        this.V = str;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
        this.Y = interfaceC6123mk3;
        this.Z = interfaceC6123mk4;
        this.a0 = c0029Ag2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((QV0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new QV0(this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006a  */
    /* JADX WARN: Code duplicated, block: B:27:0x006e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC6123mk1 interfaceC6123mk1;
        Object obj2;
        C0029Ag2 c0029Ag2;
        C0029Ag2 c0029Ag3;
        Double d;
        XU xu = XU.O;
        int i = this.T;
        InterfaceC6123mk1 interfaceC6123mk2 = this.Z;
        String str = this.V;
        C3644dV0 c3644dV0 = this.U;
        InterfaceC6123mk1 interfaceC6123mk3 = this.W;
        C3495cw2 c3495cw2H = null;
        if (i != 0) {
            if (i == 1) {
                interfaceC6123mk1 = this.S;
                Gg3.i(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Gg3.i(obj);
            }
            c0029Ag2 = (C0029Ag2) obj;
            if (c0029Ag2 != null) {
                c0029Ag3 = this.a0;
                if (c0029Ag3 != null) {
                    d = c0029Ag3.f;
                } else {
                    d = null;
                }
                c3495cw2H = AbstractC6369nf3.h((C3348cO0) c0029Ag2.j, d, c0029Ag3 != null ? c0029Ag3.g : null);
            }
            interfaceC6123mk2.setValue(c3495cw2H);
            interfaceC6123mk3.setValue(Boolean.FALSE);
            return UG2.a;
        }
        Gg3.i(obj);
        interfaceC6123mk3.setValue(Boolean.TRUE);
        String str2 = (String) this.X.getValue();
        interfaceC6123mk1 = this.Y;
        this.S = interfaceC6123mk1;
        this.T = 1;
        obj = c3644dV0.e(str, str2, this);
        if (obj == xu) {
            return xu;
        }
        C0029Ag2 c0029Ag4 = (C0029Ag2) obj;
        if (c0029Ag4 == null || (obj2 = c0029Ag4.j) == null) {
            obj2 = Q50.O;
        }
        interfaceC6123mk1.setValue(obj2);
        if (((C3495cw2) interfaceC6123mk2.getValue()) == null) {
            this.S = null;
            this.T = 2;
            obj = c3644dV0.d(str, "1y", this);
            if (obj == xu) {
                return xu;
            }
            c0029Ag2 = (C0029Ag2) obj;
            if (c0029Ag2 != null) {
                c0029Ag3 = this.a0;
                if (c0029Ag3 != null) {
                    d = c0029Ag3.f;
                } else {
                    d = null;
                }
                c3495cw2H = AbstractC6369nf3.h((C3348cO0) c0029Ag2.j, d, c0029Ag3 != null ? c0029Ag3.g : null);
            }
            interfaceC6123mk2.setValue(c3495cw2H);
        }
        interfaceC6123mk3.setValue(Boolean.FALSE);
        return UG2.a;
    }
}
