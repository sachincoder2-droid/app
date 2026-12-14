package defpackage;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class SI0 implements InterfaceC4802ho2 {
    public EnumC8144uI0 O = EnumC8144uI0.P;
    public float P;
    public float Q;
    public final /* synthetic */ XI0 R;

    public SI0(XI0 xi0) {
        this.R = xi0;
    }

    @Override // defpackage.InterfaceC3145bd1
    public final InterfaceC2877ad1 D0(int i, int i2, Map map, InterfaceC0139Bi0 interfaceC0139Bi0) {
        if ((i & (-16777216)) == 0 && ((-16777216) & i2) == 0) {
            return new RI0(i, i2, map, this, this.R, interfaceC0139Bi0);
        }
        Cf3.d("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    @Override // defpackage.GY
    public final float a() {
        return this.P;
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
    @Override // defpackage.InterfaceC4802ho2
    public final List f0(Object obj, InterfaceC0555Fi0 interfaceC0555Fi0) {
        HI0 hi0;
        XI0 xi0 = this.R;
        xi0.b();
        HI0 hi1 = xi0.O;
        int i = hi1.l0.c;
        if (!(i == 1 || i == 3 || i == 2 || i == 4)) {
            Cf3.d("subcompose can only be used inside the measure or layout blocks");
            throw null;
        }
        HashMap map = xi0.U;
        Object obj2 = map.get(obj);
        Object obj3 = obj2;
        if (obj2 == null) {
            HI0 hi2 = (HI0) xi0.X.remove(obj);
            if (hi2 != null) {
                int i2 = xi0.c0;
                if (i2 <= 0) {
                    Cf3.d("Check failed.");
                    throw null;
                }
                xi0.c0 = i2 - 1;
                hi0 = hi2;
            } else {
                HI0 hi0J = xi0.j(obj);
                if (hi0J == null) {
                    int i3 = xi0.R;
                    HI0 hi3 = new HI0(2, 0, true);
                    hi1.Z = true;
                    hi1.x(i3, hi3);
                    hi1.Z = false;
                    hi0 = hi3;
                } else {
                    hi0 = hi0J;
                }
            }
            map.put(obj, hi0);
            obj3 = hi0;
        }
        HI0 hi4 = (HI0) obj3;
        if (AbstractC6552oM.L(xi0.R, hi1.p()) != hi4) {
            int iIndexOf = hi1.p().indexOf(hi4);
            int i4 = xi0.R;
            if (iIndexOf < i4) {
                throw new IllegalArgumentException(("Key \"" + obj + "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item.").toString());
            }
            if (i4 != iIndexOf) {
                hi1.Z = true;
                hi1.I(iIndexOf, i4, 1);
                hi1.Z = false;
            }
        }
        xi0.R++;
        xi0.h(hi4, obj, interfaceC0555Fi0);
        return (i == 1 || i == 3) ? hi4.m() : hi4.l();
    }

    @Override // defpackage.JC0
    public final EnumC8144uI0 getLayoutDirection() {
        return this.O;
    }

    @Override // defpackage.GY
    public final float p() {
        return this.Q;
    }

    @Override // defpackage.JC0
    public final boolean u() {
        int i = this.R.O.l0.c;
        return i == 4 || i == 2;
    }
}
