package defpackage;

/* JADX INFO: renamed from: bq0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3202bq0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ int T;
    public final /* synthetic */ C8590vy1 U;
    public final /* synthetic */ TU1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3202bq0(int i, C8590vy1 c8590vy1, TU1 tu1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = i;
        this.U = c8590vy1;
        this.V = tu1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3202bq0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3202bq0(this.T, this.U, this.V, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0028 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0038  */
    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:12:0x0029). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:14:0x0038
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r8) {
        /*
            r7 = this;
            XU r0 = defpackage.XU.O
            int r1 = r7.S
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            defpackage.Gg3.i(r8)
            goto L29
        Ld:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L15:
            defpackage.Gg3.i(r8)
        L18:
            Zm0 r8 = new Zm0
            TU1 r1 = r7.V
            r3 = 2
            r8.<init>(r1, r3)
            r7.S = r2
            java.lang.Object r8 = defpackage.X53.f(r8, r7)
            if (r8 != r0) goto L29
            return r0
        L29:
            java.lang.Number r8 = (java.lang.Number) r8
            long r3 = r8.longValue()
            int r8 = r7.T
            long r5 = (long) r8
            int r8 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            vy1 r1 = r7.U
            if (r8 < 0) goto L40
            r2 = -1
            r1.i(r2)
            UG2 r8 = defpackage.UG2.a
            return r8
        L40:
            r5 = 0
            long r3 = defpackage.AbstractC9316yf3.c(r3, r5)
            r1.i(r3)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C3202bq0.u(java.lang.Object):java.lang.Object");
    }
}
