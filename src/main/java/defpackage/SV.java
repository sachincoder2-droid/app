package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class SV extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ SD0 T;
    public final /* synthetic */ UV U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SV(SD0 sd0, UV uv, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = sd0;
        this.U = uv;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((SV) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new SV(this.T, this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:26:0x0057 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0055 -> B:21:0x003a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x0049
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r10) {
        /*
            r9 = this;
            XU r0 = defpackage.XU.O
            int r1 = r9.S
            r2 = 0
            r3 = 500(0x1f4, double:2.47E-321)
            r5 = 3
            r6 = 2
            r7 = 1
            UV r8 = r9.U
            if (r1 == 0) goto L2a
            if (r1 == r7) goto L26
            if (r1 == r6) goto L22
            if (r1 != r5) goto L1a
            defpackage.Gg3.i(r10)     // Catch: java.lang.Throwable -> L18
            goto L3a
        L18:
            r10 = move-exception
            goto L58
        L1a:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L22:
            defpackage.Gg3.i(r10)     // Catch: java.lang.Throwable -> L18
            goto L4a
        L26:
            defpackage.Gg3.i(r10)
            goto L3a
        L2a:
            defpackage.Gg3.i(r10)
            SD0 r10 = r9.T
            if (r10 == 0) goto L3a
            r9.S = r7
            java.lang.Object r10 = defpackage.AbstractC7981tg3.f(r10, r9)
            if (r10 != r0) goto L3a
            return r0
        L3a:
            ty1 r10 = r8.b     // Catch: java.lang.Throwable -> L18
            r1 = 1065353216(0x3f800000, float:1.0)
            r10.i(r1)     // Catch: java.lang.Throwable -> L18
            r9.S = r6     // Catch: java.lang.Throwable -> L18
            java.lang.Object r10 = defpackage.R03.b(r3, r9)     // Catch: java.lang.Throwable -> L18
            if (r10 != r0) goto L4a
            return r0
        L4a:
            ty1 r10 = r8.b     // Catch: java.lang.Throwable -> L18
            r10.i(r2)     // Catch: java.lang.Throwable -> L18
            r9.S = r5     // Catch: java.lang.Throwable -> L18
            java.lang.Object r10 = defpackage.R03.b(r3, r9)     // Catch: java.lang.Throwable -> L18
            if (r10 != r0) goto L3a
            return r0
        L58:
            ty1 r0 = r8.b
            r0.i(r2)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.SV.u(java.lang.Object):java.lang.Object");
    }
}
