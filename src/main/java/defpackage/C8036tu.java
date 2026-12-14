package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: tu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8036tu extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C9644zu S;
    public final /* synthetic */ long T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8036tu(C9644zu c9644zu, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c9644zu;
        this.T = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C8036tu) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C8036tu(this.S, this.T, interfaceC4174fU);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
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
        long jLongValue;
        boolean z;
        Boolean boolValueOf;
        Gg3.i(obj);
        C9644zu c9644zu = this.S;
        Object obj2 = c9644zu.b;
        long j = this.T;
        synchronized (obj2) {
            try {
                c9644zu.d();
                Iterable iterable = (Iterable) c9644zu.e.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : iterable) {
                    if (((C5625ku) obj3).a != j) {
                        arrayList.add(obj3);
                    }
                }
                if (arrayList.size() == ((List) c9644zu.e.getValue()).size()) {
                    z = false;
                } else {
                    if (((Number) c9644zu.g.getValue()).longValue() == j) {
                        C5625ku c5625ku = (C5625ku) AbstractC6552oM.S(arrayList);
                        jLongValue = c5625ku != null ? c5625ku.a : 0L;
                    } else {
                        jLongValue = ((Number) c9644zu.g.getValue()).longValue();
                    }
                    c9644zu.e(arrayList, jLongValue);
                    z = true;
                }
                boolValueOf = Boolean.valueOf(z);
            } catch (Throwable th) {
                throw th;
            }
        }
        return boolValueOf;
    }
}
