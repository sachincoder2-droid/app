package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class AA0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C4964iQ1 S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ InterfaceC6123mk1 V;
    public final /* synthetic */ BA0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AA0(InterfaceC6123mk1 interfaceC6123mk1, BA0 ba0, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = interfaceC6123mk1;
        this.W = ba0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((AA0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        AA0 aa0 = new AA0(this.V, this.W, interfaceC4174fU);
        aa0.U = obj;
        return aa0;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x006c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0088 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x006a -> B:11:0x003a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0086 -> B:11:0x003a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r8) {
        /*
            r7 = this;
            XU r0 = defpackage.XU.O
            int r1 = r7.T
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L2a
            if (r1 == r2) goto L1f
            if (r1 != r3) goto L17
            iQ1 r1 = r7.S
            java.lang.Object r4 = r7.U
            WU r4 = (defpackage.WU) r4
            defpackage.Gg3.i(r8)
            r8 = r4
            goto L3a
        L17:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1f:
            iQ1 r1 = r7.S
            java.lang.Object r4 = r7.U
            WU r4 = (defpackage.WU) r4
            defpackage.Gg3.i(r8)
            r8 = r4
            goto L65
        L2a:
            defpackage.Gg3.i(r8)
            java.lang.Object r8 = r7.U
            WU r8 = (defpackage.WU) r8
            iQ1 r1 = new iQ1
            r1.<init>()
            r4 = 1065353216(0x3f800000, float:1.0)
            r1.O = r4
        L3a:
            l4 r4 = new l4
            mk1 r5 = r7.V
            BA0 r6 = r7.W
            r4.<init>(r5, r6, r1, r8)
            r7.U = r8
            r7.S = r1
            r7.T = r2
            PU r5 = r7.h()
            H53 r6 = defpackage.H53.T
            NU r5 = r5.N(r6)
            defpackage.AbstractC0707Gu0.n(r5)
            PU r5 = r7.h()
            mi1 r5 = defpackage.X53.a(r5)
            java.lang.Object r4 = r5.k0(r4, r7)
            if (r4 != r0) goto L65
            return r0
        L65:
            float r4 = r1.O
            r5 = 0
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L3a
            JB r4 = new JB
            r5 = 5
            r4.<init>(r8, r5)
            Fe0 r4 = defpackage.T03.q(r4)
            zA0 r5 = new zA0
            r6 = 0
            r5.<init>(r3, r6)
            r7.U = r8
            r7.S = r1
            r7.T = r3
            java.lang.Object r4 = defpackage.AbstractC7301r83.e(r4, r5, r7)
            if (r4 != r0) goto L3a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.AA0.u(java.lang.Object):java.lang.Object");
    }
}
