package defpackage;

/* JADX INFO: renamed from: jd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5283jd extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ long Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5283jd(long j, Object obj, Object obj2, int i) {
        super(1);
        this.P = i;
        this.Q = j;
        this.R = obj;
        this.S = obj2;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r10v11 java.lang.Object, still in use, count: 2, list:
          (r10v11 java.lang.Object) from 0x015a: PHI (r10 I:??) = (r10v8 java.lang.Object), (r10v11 java.lang.Object) binds: [B:48:0x0159, B:103:0x015a] A[DONT_GENERATE, DONT_INLINE]
          (r10v11 java.lang.Object) from 0x014e: CHECK_CAST (vx0) (r10v11 java.lang.Object)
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
    public final java.lang.Object k(java.lang.Object r31) {
        /*
            Method dump skipped, instruction units count: 718
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5283jd.k(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5283jd(Object obj, long j, Object obj2, int i) {
        super(1);
        this.P = i;
        this.R = obj;
        this.Q = j;
        this.S = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5283jd(Object obj, Object obj2, long j, int i) {
        super(1);
        this.P = i;
        this.R = obj;
        this.S = obj2;
        this.Q = j;
    }
}
