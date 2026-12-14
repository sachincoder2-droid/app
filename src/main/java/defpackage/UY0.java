package defpackage;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class UY0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C8682wI2 U;
    public final /* synthetic */ Context V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UY0(C8682wI2 c8682wI2, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c8682wI2;
        this.V = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((UY0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        UY0 uy0 = new UY0(this.U, this.V, interfaceC4174fU);
        uy0.T = obj;
        return uy0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:25:0x004f
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r15) {
        /*
            r14 = this;
            XU r0 = defpackage.XU.O
            int r1 = r14.S
            android.content.Context r2 = r14.V
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L26
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L16
            java.lang.Object r0 = r14.T
            WU r0 = (defpackage.WU) r0
            defpackage.Gg3.i(r15)     // Catch: java.lang.Throwable -> L4f
            goto L4f
        L16:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L1e:
            java.lang.Object r1 = r14.T
            WU r1 = (defpackage.WU) r1
            defpackage.Gg3.i(r15)     // Catch: java.lang.Throwable -> L3e
            goto L3c
        L26:
            defpackage.Gg3.i(r15)
            java.lang.Object r15 = r14.T
            r1 = r15
            WU r1 = (defpackage.WU) r1
            wI2 r15 = r14.U
            r14.T = r1     // Catch: java.lang.Throwable -> L3e
            r14.S = r4     // Catch: java.lang.Throwable -> L3e
            r4 = 0
            java.lang.Object r15 = r15.d(r4, r14)     // Catch: java.lang.Throwable -> L3e
            if (r15 != r0) goto L3c
            return r0
        L3c:
            hI2 r15 = (defpackage.C4665hI2) r15     // Catch: java.lang.Throwable -> L3e
        L3e:
            qE0 r15 = defpackage.C8981xQ1.f     // Catch: java.lang.Throwable -> L4f
            xQ1 r15 = r15.n(r2)     // Catch: java.lang.Throwable -> L4f
            r14.T = r1     // Catch: java.lang.Throwable -> L4f
            r14.S = r3     // Catch: java.lang.Throwable -> L4f
            java.lang.Object r15 = r15.b(r14)     // Catch: java.lang.Throwable -> L4f
            if (r15 != r0) goto L4f
            return r0
        L4f:
            java.util.concurrent.TimeUnit r15 = java.util.concurrent.TimeUnit.HOURS     // Catch: java.lang.Throwable -> L87
            Ft1 r0 = new Ft1     // Catch: java.lang.Throwable -> L87
            java.lang.Class<com.getmaya.android.notify.NoticeWorker> r1 = com.getmaya.android.notify.NoticeWorker.class
            r3 = 3
            r0.<init>(r1, r3, r15)     // Catch: java.lang.Throwable -> L87
            java.util.LinkedHashSet r15 = new java.util.LinkedHashSet     // Catch: java.lang.Throwable -> L87
            r15.<init>()     // Catch: java.lang.Throwable -> L87
            java.util.Set r13 = defpackage.AbstractC6552oM.t0(r15)     // Catch: java.lang.Throwable -> L87
            kS r15 = new kS     // Catch: java.lang.Throwable -> L87
            r5 = 0
            r6 = 0
            r4 = 2
            r7 = 0
            r8 = 0
            r9 = -1
            r11 = -1
            r3 = r15
            r3.<init>(r4, r5, r6, r7, r8, r9, r11, r13)     // Catch: java.lang.Throwable -> L87
            java.lang.Object r1 = r0.b     // Catch: java.lang.Throwable -> L87
            xW2 r1 = (defpackage.C9006xW2) r1     // Catch: java.lang.Throwable -> L87
            r1.j = r15     // Catch: java.lang.Throwable -> L87
            uW2 r15 = r0.b()     // Catch: java.lang.Throwable -> L87
            nB1 r15 = (defpackage.C6242nB1) r15     // Catch: java.lang.Throwable -> L87
            lW2 r0 = defpackage.C5791lW2.n(r2)     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = "maya_notice_poll"
            r0.m(r1, r15)     // Catch: java.lang.Throwable -> L87
        L87:
            UG2 r15 = defpackage.UG2.a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.UY0.u(java.lang.Object):java.lang.Object");
    }
}
