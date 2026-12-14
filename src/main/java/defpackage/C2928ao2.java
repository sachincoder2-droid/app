package defpackage;

import com.getmaya.android.R;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: ao2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2928ao2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C0265Cn2 T;
    public final /* synthetic */ S72 U;
    public final /* synthetic */ CG2 V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2928ao2(C0265Cn2 c0265Cn2, S72 s72, CG2 cg2, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c0265Cn2;
        this.U = s72;
        this.V = cg2;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2928ao2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2928ao2(this.T, this.U, this.V, this.W, this.X, interfaceC4174fU);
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
        XU xu = XU.O;
        int i = this.S;
        C0265Cn2 c0265Cn2 = this.T;
        if (i == 0) {
            Gg3.i(obj);
            C2240Vn2 c2240Vn2 = new C2240Vn2(this.U.f(), Collections.singletonList(c0265Cn2));
            this.S = 1;
            obj = AbstractC5030if3.h(AbstractC5651l00.b, new C1720Qn2(c0265Cn2, c2240Vn2, null), this);
            if (obj == xu) {
                return xu;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Gg3.i(obj);
        }
        C0993Jn2 c0993Jn2 = (C0993Jn2) obj;
        InterfaceC6123mk1 interfaceC6123mk1 = this.W;
        Map map = (Map) interfaceC6123mk1.getValue();
        String str = c0265Cn2.a;
        Boolean boolValueOf = Boolean.valueOf(c0993Jn2.a);
        boolean z = c0993Jn2.a;
        CG2 cg2 = this.V;
        String str2 = c0993Jn2.c;
        C5911ly1 c5911ly1 = new C5911ly1(boolValueOf, z ? cg2.a(new Object[]{c0993Jn2.b, str2}, R.string.settings_voice_subagents_works) : cg2.a(new Object[]{str2}, R.string.settings_voice_subagents_failed));
        if (map.isEmpty()) {
            mapSingletonMap = Collections.singletonMap(str, c5911ly1);
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put(str, c5911ly1);
            mapSingletonMap = linkedHashMap;
        }
        interfaceC6123mk1.setValue(mapSingletonMap);
        this.X.setValue(null);
        return UG2.a;
    }
}
