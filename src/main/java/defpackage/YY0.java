package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class YY0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ WM0 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YY0(WM0 wm0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = wm0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((YY0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        YY0 yy0 = new YY0(this.U, interfaceC4174fU);
        yy0.T = obj;
        return yy0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0038 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x0048 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0046 -> B:8:0x0013). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:15:0x0038
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r7) {
        /*
            r6 = this;
            XU r0 = defpackage.XU.O
            int r1 = r6.S
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L25
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            java.lang.Object r1 = r6.T
            WU r1 = (defpackage.WU) r1
            defpackage.Gg3.i(r7)     // Catch: java.lang.Throwable -> L13
        L13:
            r7 = r1
            goto L2c
        L15:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1d:
            java.lang.Object r1 = r6.T
            WU r1 = (defpackage.WU) r1
            defpackage.Gg3.i(r7)
            goto L3a
        L25:
            defpackage.Gg3.i(r7)
            java.lang.Object r7 = r6.T
            WU r7 = (defpackage.WU) r7
        L2c:
            r6.T = r7
            r6.S = r3
            r4 = 6000(0x1770, double:2.9644E-320)
            java.lang.Object r1 = defpackage.R03.b(r4, r6)
            if (r1 != r0) goto L39
            return r0
        L39:
            r1 = r7
        L3a:
            WM0 r7 = r6.U
            r6.T = r1     // Catch: java.lang.Throwable -> L13
            r6.S = r2     // Catch: java.lang.Throwable -> L13
            r4 = 0
            r5 = 3
            java.lang.Object r7 = defpackage.WM0.B(r7, r4, r6, r5)     // Catch: java.lang.Throwable -> L13
            if (r7 != r0) goto L13
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.YY0.u(java.lang.Object):java.lang.Object");
    }
}
