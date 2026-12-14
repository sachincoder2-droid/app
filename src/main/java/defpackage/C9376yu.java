package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: yu, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9376yu extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C9644zu S;
    public final /* synthetic */ C5625ku T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9376yu(C9644zu c9644zu, C5625ku c5625ku, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c9644zu;
        this.T = c5625ku;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9376yu) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C9376yu(this.S, this.T, interfaceC4174fU);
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
        boolean z;
        Boolean boolValueOf;
        Gg3.i(obj);
        C9644zu c9644zu = this.S;
        Object obj2 = c9644zu.b;
        C5625ku c5625ku = this.T;
        synchronized (obj2) {
            try {
                c9644zu.d();
                List<C5625ku> list = (List) c9644zu.e.getValue();
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (((C5625ku) it.next()).a == c5625ku.a) {
                                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                                for (C5625ku c5625ku2 : list) {
                                    if (c5625ku2.a == c5625ku.a) {
                                        c5625ku2 = c5625ku;
                                    }
                                    arrayList.add(c5625ku2);
                                }
                                c9644zu.e(arrayList, ((Number) c9644zu.g.getValue()).longValue());
                                z = true;
                                break;
                            }
                        }
                    }
                    boolValueOf = Boolean.valueOf(z);
                }
                z = false;
                boolValueOf = Boolean.valueOf(z);
            } catch (Throwable th) {
                throw th;
            }
        }
        return boolValueOf;
    }
}
