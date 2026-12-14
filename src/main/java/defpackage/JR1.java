package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class JR1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ NR1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JR1(NR1 nr1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = nr1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((JR1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        JR1 jr1 = new JR1(this.U, interfaceC4174fU);
        jr1.T = obj;
        return jr1;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:26:0x0039
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r6) {
        /*
            r5 = this;
            XU r0 = defpackage.XU.O
            int r1 = r5.S
            UG2 r2 = defpackage.UG2.a
            NR1 r3 = r5.U
            r4 = 1
            if (r1 == 0) goto L1d
            if (r1 != r4) goto L15
            java.lang.Object r0 = r5.T
            WU r0 = (defpackage.WU) r0
            defpackage.Gg3.i(r6)     // Catch: java.lang.Throwable -> L39
            goto L39
        L15:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1d:
            defpackage.Gg3.i(r6)
            java.lang.Object r6 = r5.T
            WU r6 = (defpackage.WU) r6
            HA1 r1 = r3.s()     // Catch: java.lang.Throwable -> L39
            r5.T = r6     // Catch: java.lang.Throwable -> L39
            r5.S = r4     // Catch: java.lang.Throwable -> L39
            tK0 r6 = defpackage.C7884tK0.d0     // Catch: java.lang.Throwable -> L39
            java.lang.Object r6 = r1.b(r6, r5)     // Catch: java.lang.Throwable -> L39
            if (r6 != r0) goto L35
            goto L36
        L35:
            r6 = r2
        L36:
            if (r6 != r0) goto L39
            return r0
        L39:
            br2 r6 = r3.n     // Catch: java.lang.Throwable -> L44
            java.lang.Object r6 = r6.getValue()     // Catch: java.lang.Throwable -> L44
            kA1 r6 = (defpackage.C5434kA1) r6     // Catch: java.lang.Throwable -> L44
            r6.E()     // Catch: java.lang.Throwable -> L44
        L44:
            android.content.Context r6 = r3.a     // Catch: java.lang.Throwable -> L71
            android.content.Context r6 = r6.getApplicationContext()     // Catch: java.lang.Throwable -> L71
            uq0 r0 = defpackage.C5124j2.f     // Catch: java.lang.Throwable -> L71
            j2 r0 = r0.l(r6)     // Catch: java.lang.Throwable -> L71
            boolean r0 = r0.i()     // Catch: java.lang.Throwable -> L71
            if (r0 == 0) goto L58
            r0 = r4
            goto L59
        L58:
            r0 = 2
        L59:
            android.content.ComponentName r1 = new android.content.ComponentName     // Catch: java.lang.Throwable -> L71
            java.lang.Class<com.getmaya.android.relay.SendToPcActivity> r3 = com.getmaya.android.relay.SendToPcActivity.class
            r1.<init>(r6, r3)     // Catch: java.lang.Throwable -> L71
            android.content.pm.PackageManager r3 = r6.getPackageManager()     // Catch: java.lang.Throwable -> L71
            int r3 = r3.getComponentEnabledSetting(r1)     // Catch: java.lang.Throwable -> L71
            if (r3 == r0) goto L71
            android.content.pm.PackageManager r6 = r6.getPackageManager()     // Catch: java.lang.Throwable -> L71
            r6.setComponentEnabledSetting(r1, r0, r4)     // Catch: java.lang.Throwable -> L71
        L71:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.JR1.u(java.lang.Object):java.lang.Object");
    }
}
