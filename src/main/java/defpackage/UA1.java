package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class UA1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ HA1 T;
    public final /* synthetic */ InterfaceC6123mk1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UA1(HA1 ha1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = ha1;
        this.U = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((UA1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new UA1(this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003b A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0039 -> B:19:0x003c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r6) {
        /*
            r5 = this;
            XU r0 = defpackage.XU.O
            int r1 = r5.S
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            defpackage.Gg3.i(r6)
            goto L3c
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L18:
            defpackage.Gg3.i(r6)
            goto L31
        L1c:
            defpackage.Gg3.i(r6)
            r5.S = r3
            tK0 r6 = defpackage.C7884tK0.d0
            HA1 r1 = r5.T
            java.lang.Object r6 = r1.b(r6, r5)
            if (r6 != r0) goto L2c
            goto L2e
        L2c:
            UG2 r6 = defpackage.UG2.a
        L2e:
            if (r6 != r0) goto L31
            return r0
        L31:
            r5.S = r2
            r3 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r6 = defpackage.R03.b(r3, r5)
            if (r6 != r0) goto L3c
            return r0
        L3c:
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.Long r6 = java.lang.Long.valueOf(r3)
            mk1 r1 = r5.U
            r1.setValue(r6)
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.UA1.u(java.lang.Object):java.lang.Object");
    }
}
