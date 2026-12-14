package defpackage;

/* JADX INFO: renamed from: nq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6413nq extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC3201bq S;
    public int T;
    public final /* synthetic */ C8824wq U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6413nq(C8824wq c8824wq, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c8824wq;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C6413nq) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6413nq(this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:12:0x002c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002a -> B:13:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:12:0x002c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r6) {
        /*
            r5 = this;
            XU r0 = defpackage.XU.O
            int r1 = r5.T
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L18
            if (r1 != r3) goto L10
            bq r1 = r5.S
            defpackage.Gg3.i(r6)
            goto L2d
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L18:
            defpackage.Gg3.i(r6)
            r1 = r2
        L1c:
            if (r1 != 0) goto L41
            wq r6 = r5.U
            Tt r6 = r6.c
            r5.S = r1
            r5.T = r3
            java.lang.Object r6 = r6.n(r5)
            if (r6 != r0) goto L2d
            return r0
        L2d:
            bq r6 = (defpackage.InterfaceC3201bq) r6
            boolean r4 = r6 instanceof defpackage.C2349Wp
            if (r4 == 0) goto L3b
            r4 = r6
            Wp r4 = (defpackage.C2349Wp) r4
            boolean r4 = r4.a
            if (r4 != 0) goto L3b
            return r2
        L3b:
            boolean r4 = r6 instanceof defpackage.C2661Zp
            if (r4 == 0) goto L1c
            r1 = r6
            goto L1c
        L41:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6413nq.u(java.lang.Object):java.lang.Object");
    }
}
