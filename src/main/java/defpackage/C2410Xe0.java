package defpackage;

/* JADX INFO: renamed from: Xe0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2410Xe0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ InterfaceC5005ia2 T;
    public final /* synthetic */ InterfaceC9308ye0 U;
    public final /* synthetic */ InterfaceC5587kk1 V;
    public final /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2410Xe0(InterfaceC5005ia2 interfaceC5005ia2, InterfaceC9308ye0 interfaceC9308ye0, InterfaceC5587kk1 interfaceC5587kk1, Object obj, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = interfaceC5005ia2;
        this.U = interfaceC9308ye0;
        this.V = interfaceC5587kk1;
        this.W = obj;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2410Xe0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2410Xe0(this.T, this.U, this.V, this.W, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005b A[RETURN] */
    /* JADX WARN: Multi-variable type inference failed */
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
        Object obj2 = XU.O;
        int i = this.S;
        InterfaceC9308ye0 interfaceC9308ye0 = this.U;
        InterfaceC5587kk1 interfaceC5587kk1 = this.V;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    Gg3.i(obj);
                    this.S = 3;
                    if (interfaceC9308ye0.b(interfaceC5587kk1, this) == obj2) {
                        return obj2;
                    }
                } else if (i != 3 && i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            Gg3.i(obj);
        } else {
            Gg3.i(obj);
            UF0 uf0 = C4737ha2.a;
            InterfaceC5005ia2 interfaceC5005ia2 = this.T;
            if (interfaceC5005ia2 == uf0) {
                this.S = 1;
                if (interfaceC9308ye0.b(interfaceC5587kk1, this) == obj2) {
                    return obj2;
                }
            } else if (interfaceC5005ia2 == C4737ha2.b) {
                C6676oo2 c6676oo2G = ((AbstractC8865x0) interfaceC5587kk1).g();
                C2202Ve0 c2202Ve0 = new C2202Ve0(2, null);
                this.S = 2;
                if (AbstractC7301r83.e(c6676oo2G, c2202Ve0, this) == obj2) {
                    return obj2;
                }
                this.S = 3;
                if (interfaceC9308ye0.b(interfaceC5587kk1, this) == obj2) {
                    return obj2;
                }
            } else {
                InterfaceC9308ye0 interfaceC9308ye0C = AbstractC7301r83.c(interfaceC5005ia2.b(((AbstractC8865x0) interfaceC5587kk1).g()));
                C2306We0 c2306We0 = new C2306We0(interfaceC9308ye0, interfaceC5587kk1, this.W, null);
                this.S = 4;
                if (AbstractC7301r83.b(interfaceC9308ye0C, c2306We0, this) == obj2) {
                    return obj2;
                }
            }
        }
        return UG2.a;
    }
}
