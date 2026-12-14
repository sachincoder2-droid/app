package defpackage;

/* JADX INFO: renamed from: hq, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4807hq extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C2349Wp S;
    public int T;
    public final /* synthetic */ C8824wq U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4807hq(C8824wq c8824wq, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c8824wq;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4807hq) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C4807hq(this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001e  */
    /* JADX WARN: Code duplicated, block: B:12:0x002c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002a -> B:13:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:15:0x0033
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r5) {
        /*
            r4 = this;
            XU r0 = defpackage.XU.O
            int r1 = r4.T
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            Wp r1 = r4.S
            defpackage.Gg3.i(r5)
            goto L2d
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L17:
            defpackage.Gg3.i(r5)
            r5 = 0
            r1 = r5
        L1c:
            if (r1 != 0) goto L37
            wq r5 = r4.U
            Tt r5 = r5.c
            r4.S = r1
            r4.T = r2
            java.lang.Object r5 = r5.n(r4)
            if (r5 != r0) goto L2d
            return r0
        L2d:
            bq r5 = (defpackage.InterfaceC3201bq) r5
            boolean r3 = r5 instanceof defpackage.C2349Wp
            if (r3 == 0) goto L1c
            r1 = r5
            Wp r1 = (defpackage.C2349Wp) r1
            goto L1c
        L37:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C4807hq.u(java.lang.Object):java.lang.Object");
    }
}
