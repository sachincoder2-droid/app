package defpackage;

import android.util.Size;

/* JADX INFO: renamed from: kw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5634kw0 {
    public static final C7509rw0 a;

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
    static {
        Object size = new Size(640, 480);
        W30 w30 = W30.d;
        Rg3 rg3 = Rg3.Q;
        Size size2 = AbstractC2504Yb2.c;
        C5246jU1 c5246jU1 = new C5246jU1();
        c5246jU1.a = size2;
        c5246jU1.b = 1;
        Object c4980iU1 = new C4980iU1(rg3, c5246jU1, 0);
        C7575sA c7575sA = new C7575sA(1);
        C0358Dl c0358Dl = InterfaceC0199Bx0.r;
        C2911ak1 c2911ak1 = c7575sA.b;
        c2911ak1.p(c0358Dl, size);
        c2911ak1.p(QI2.H, 1);
        c2911ak1.p(InterfaceC0199Bx0.m, 0);
        c2911ak1.p(InterfaceC0199Bx0.u, c4980iU1);
        c2911ak1.p(QI2.M, SI2.Q);
        if (!w30.equals(w30)) {
            throw new UnsupportedOperationException("ImageAnalysis currently only supports SDR");
        }
        c2911ak1.p(InterfaceC9657zx0.l, w30);
        a = new C7509rw0(C7239qv1.e(c2911ak1));
    }
}
