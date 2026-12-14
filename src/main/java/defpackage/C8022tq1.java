package defpackage;

/* JADX INFO: renamed from: tq1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C8022tq1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C0068Aq1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C8022tq1(C0068Aq1 c0068Aq1, int i) {
        super(1);
        this.P = i;
        this.Q = c0068Aq1;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0056  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v5 java.lang.Object, still in use, count: 2, list:
          (r1v5 java.lang.Object) from 0x0050: PHI (r1 I:??) = (r1v2 java.lang.Object), (r1v5 java.lang.Object) binds: [B:22:0x004f, B:32:0x0050] A[DONT_GENERATE, DONT_INLINE]
          (r1v5 java.lang.Object) from 0x0048: CHECK_CAST (sq1) (r1v5 java.lang.Object)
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
    @Override // defpackage.InterfaceC0139Bi0
    public final java.lang.Object k(java.lang.Object r4) {
        /*
            r3 = this;
            int r0 = r3.P
            switch(r0) {
                case 0: goto L2f;
                default: goto L5;
            }
        L5:
            ho r4 = (defpackage.C4799ho) r4
            Aq1 r4 = r3.Q
            sq1 r0 = r4.c
            if (r0 != 0) goto L2c
            wi r4 = r4.b
            int r0 = r4.size()
            java.util.ListIterator r4 = r4.listIterator(r0)
        L17:
            boolean r0 = r4.hasPrevious()
            if (r0 == 0) goto L29
            java.lang.Object r0 = r4.previous()
            r1 = r0
            sq1 r1 = (defpackage.AbstractC7754sq1) r1
            boolean r1 = r1.a
            if (r1 == 0) goto L17
            goto L2a
        L29:
            r0 = 0
        L2a:
            sq1 r0 = (defpackage.AbstractC7754sq1) r0
        L2c:
            UG2 r4 = defpackage.UG2.a
            return r4
        L2f:
            ho r4 = (defpackage.C4799ho) r4
            Aq1 r4 = r3.Q
            wi r0 = r4.b
            int r1 = r0.size()
            java.util.ListIterator r0 = r0.listIterator(r1)
        L3d:
            boolean r1 = r0.hasPrevious()
            if (r1 == 0) goto L4f
            java.lang.Object r1 = r0.previous()
            r2 = r1
            sq1 r2 = (defpackage.AbstractC7754sq1) r2
            boolean r2 = r2.a
            if (r2 == 0) goto L3d
            goto L50
        L4f:
            r1 = 0
        L50:
            sq1 r1 = (defpackage.AbstractC7754sq1) r1
            sq1 r0 = r4.c
            if (r0 == 0) goto L59
            r4.c()
        L59:
            r4.c = r1
            UG2 r4 = defpackage.UG2.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C8022tq1.k(java.lang.Object):java.lang.Object");
    }
}
