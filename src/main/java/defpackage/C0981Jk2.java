package defpackage;

/* JADX INFO: renamed from: Jk2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0981Jk2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C5498kQ1 S;
    public int T;
    public final /* synthetic */ boolean U;
    public final /* synthetic */ C1396Nk2 V;
    public final /* synthetic */ boolean W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0981Jk2(boolean z, C1396Nk2 c1396Nk2, boolean z2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = z;
        this.V = c1396Nk2;
        this.W = z2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0981Jk2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0981Jk2(this.U, this.V, this.W, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0046 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:20:0x0051 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x004f -> B:15:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r10) {
        /*
            r9 = this;
            XU r0 = defpackage.XU.O
            int r1 = r9.T
            PU r2 = r9.P
            r3 = 3
            r4 = 2
            r5 = 1
            Nk2 r6 = r9.V
            if (r1 == 0) goto L29
            if (r1 == r5) goto L25
            if (r1 == r4) goto L21
            if (r1 != r3) goto L19
            kQ1 r1 = r9.S
            defpackage.Gg3.i(r10)
            goto L63
        L19:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L21:
            defpackage.Gg3.i(r10)
            goto L34
        L25:
            defpackage.Gg3.i(r10)
            goto L47
        L29:
            defpackage.Gg3.i(r10)
            boolean r10 = r9.U
            if (r10 == 0) goto L52
            r10 = 1101529088(0x41a80000, float:21.0)
            r6.d = r10
        L34:
            pt1 r10 = new pt1
            r1 = 1
            r10.<init>(r6, r1)
            r9.T = r5
            mi1 r1 = defpackage.X53.a(r2)
            java.lang.Object r10 = r1.k0(r10, r9)
            if (r10 != r0) goto L47
            return r0
        L47:
            r9.T = r4
            r7 = 250(0xfa, double:1.235E-321)
            java.lang.Object r10 = defpackage.R03.b(r7, r9)
            if (r10 != r0) goto L34
            return r0
        L52:
            boolean r10 = r9.W
            if (r10 != 0) goto L59
            UG2 r10 = defpackage.UG2.a
            return r10
        L59:
            kQ1 r10 = new kQ1
            r10.<init>()
            r4 = -1
            r10.O = r4
            r1 = r10
        L63:
            lt1 r10 = new lt1
            r4 = 23
            r10.<init>(r4, r1, r6)
            r9.S = r1
            r9.T = r3
            mi1 r4 = defpackage.X53.a(r2)
            java.lang.Object r10 = r4.k0(r10, r9)
            if (r10 != r0) goto L63
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0981Jk2.u(java.lang.Object):java.lang.Object");
    }
}
