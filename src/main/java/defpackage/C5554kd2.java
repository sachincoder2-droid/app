package defpackage;

/* JADX INFO: renamed from: kd2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5554kd2 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C0853Ie2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5554kd2(C0853Ie2 c0853Ie2, int i) {
        super(2);
        this.P = i;
        this.Q = c0853Ie2;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00a6  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v4 java.lang.Object, still in use, count: 2, list:
          (r2v4 java.lang.Object) from 0x00a1: PHI (r2 I:??) = (r2v1 java.lang.Object), (r2v4 java.lang.Object) binds: [B:23:0x00a0, B:31:0x00a1] A[DONT_GENERATE, DONT_INLINE]
          (r2v4 java.lang.Object) from 0x0093: CHECK_CAST (jd2) (r2v4 java.lang.Object)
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
    @Override // defpackage.InterfaceC0555Fi0
    public final java.lang.Object j(java.lang.Object r6, java.lang.Object r7) {
        /*
            r5 = this;
            int r0 = r5.P
            switch(r0) {
                case 0: goto L78;
                case 1: goto L33;
                default: goto L5;
            }
        L5:
            java.lang.String r6 = (java.lang.String) r6
            java.util.Map r7 = (java.util.Map) r7
            Ie2 r0 = r5.Q
            r0.getClass()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r1 = r6.toLowerCase(r1)
            java.util.concurrent.ConcurrentHashMap r2 = r0.p
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            r2.put(r1, r3)
            java.util.concurrent.ConcurrentHashMap$KeySetView r2 = r0.q
            r2.remove(r1)
            java.util.concurrent.ConcurrentHashMap r2 = r0.r
            long r3 = android.os.SystemClock.elapsedRealtime()
            java.lang.Long r3 = java.lang.Long.valueOf(r3)
            r2.put(r1, r3)
            r0.k(r6, r7)
            UG2 r6 = defpackage.UG2.a
            return r6
        L33:
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            Ie2 r0 = r5.Q
            r0.getClass()
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r1 = r6.toLowerCase(r1)
            java.util.concurrent.ConcurrentHashMap r2 = r0.p
            java.util.concurrent.ConcurrentHashMap$KeySetView r3 = r0.q
            if (r7 != 0) goto L4f
            r2.remove(r1)
            r3.add(r1)
            goto L55
        L4f:
            r2.put(r1, r7)
            r3.remove(r1)
        L55:
            r0.G()
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r7 = defpackage.AbstractC2894ag3.b(r7, r1)
            if (r7 == 0) goto L75
            MH1 r7 = r0.b
            jd2 r6 = r7.e(r6)
            if (r6 == 0) goto L75
            le2 r7 = new le2
            r1 = 0
            r7.<init>(r0, r6, r1)
            r6 = 3
            r2 = 0
            dU r0 = r0.d
            defpackage.AbstractC5030if3.f(r0, r1, r2, r7, r6)
        L75:
            UG2 r6 = defpackage.UG2.a
            return r6
        L78:
            java.lang.String r6 = (java.lang.String) r6
            A01 r7 = (defpackage.A01) r7
            Ie2 r0 = r5.Q
            MH1 r1 = r0.b
            java.util.List r1 = r1.b()
            java.util.Iterator r1 = r1.iterator()
        L88:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto La0
            java.lang.Object r2 = r1.next()
            r3 = r2
            jd2 r3 = (defpackage.C5286jd2) r3
            java.lang.String r3 = defpackage.C0853Ie2.o(r3)
            boolean r3 = defpackage.AbstractC8011tn2.n(r3, r6)
            if (r3 == 0) goto L88
            goto La1
        La0:
            r2 = 0
        La1:
            jd2 r2 = (defpackage.C5286jd2) r2
            if (r2 != 0) goto La6
            goto Lb1
        La6:
            r6 = 8
            java.util.LinkedHashMap r6 = r7.a(r6)
            java.lang.String r7 = r2.a
            r0.k(r7, r6)
        Lb1:
            UG2 r6 = defpackage.UG2.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5554kd2.j(java.lang.Object, java.lang.Object):java.lang.Object");
    }
}
