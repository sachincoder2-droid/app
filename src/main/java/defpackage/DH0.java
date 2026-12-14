package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class DH0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ EH0 S;
    public final /* synthetic */ long T;
    public final /* synthetic */ Double U;
    public final /* synthetic */ EnumC8408vH0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DH0(EH0 eh0, long j, Double d, EnumC8408vH0 enumC8408vH0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = eh0;
        this.T = j;
        this.U = d;
        this.V = enumC8408vH0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        DH0 dh0 = (DH0) r((InterfaceC4174fU) obj2, (WU) obj);
        UG2 ug2 = UG2.a;
        dh0.u(ug2);
        return ug2;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new DH0(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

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
        Map mapSingletonMap;
        Gg3.i(obj);
        EH0 eh0 = this.S;
        Object obj2 = eh0.b;
        long j = this.T;
        Double d = this.U;
        EnumC8408vH0 enumC8408vH0 = this.V;
        synchronized (obj2) {
            try {
                eh0.b();
                Map map = (Map) ((Map) eh0.g.getValue()).get(new Long(j));
                if (map == null) {
                    map = R50.O;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                if (d == null || d.doubleValue() <= 0.0d) {
                    linkedHashMap.remove(enumC8408vH0);
                } else {
                    linkedHashMap.put(enumC8408vH0, d);
                }
                List list = (List) eh0.e.getValue();
                Map map2 = (Map) eh0.g.getValue();
                Long l = new Long(j);
                if (map2.isEmpty()) {
                    mapSingletonMap = Collections.singletonMap(l, linkedHashMap);
                } else {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(map2);
                    linkedHashMap2.put(l, linkedHashMap);
                    mapSingletonMap = linkedHashMap2;
                }
                eh0.c(list, mapSingletonMap);
            } catch (Throwable th) {
                throw th;
            }
        }
        return UG2.a;
    }
}
