package defpackage;

import java.util.Set;

/* JADX INFO: renamed from: Yk0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2538Yk0 {
    public volatile int b;
    public volatile AW2 d;
    public final InterfaceC0035Ai0 a = C2618Ze0.b0;
    public volatile InterfaceC0035Ai0 c = C2618Ze0.c0;
    public C3182bl0 e = new C3182bl0(0, 0, 511);

    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    /* JADX WARN: Code duplicated, block: B:75:0x0186  */
    /* JADX WARN: Code duplicated, block: B:76:0x018f  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v7 java.lang.Object, still in use, count: 2, list:
          (r10v7 java.lang.Object) from 0x0182: PHI (r10 I:??) = (r10v4 java.lang.Object), (r10v7 java.lang.Object) binds: [B:72:0x0181, B:125:0x0182] A[DONT_GENERATE, DONT_INLINE]
          (r10v7 java.lang.Object) from 0x0178: CHECK_CAST (java.lang.String) (r10v7 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    public static defpackage.C3449cl0 a(defpackage.C2538Yk0 r20, java.lang.String r21, java.lang.String r22, boolean r23, int r24, defpackage.InterfaceC0139Bi0 r25) {
        /*
            Method dump skipped, instruction units count: 646
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2538Yk0.a(Yk0, java.lang.String, java.lang.String, boolean, int, Bi0):cl0");
    }

    public final boolean b() {
        Object nu1;
        Set set = AbstractC3717dl0.a;
        if (this.b != 0) {
            try {
                nu1 = (Boolean) this.c.a();
                nu1.getClass();
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj;
            }
            if (((Boolean) nu1).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
