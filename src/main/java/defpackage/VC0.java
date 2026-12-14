package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class VC0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C5498kQ1 S;
    public C4964iQ1 T;
    public C4964iQ1 U;
    public int V;
    public final /* synthetic */ C7180qh0 W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ C7963td0 Y;
    public final /* synthetic */ C6517oD0 Z;
    public final /* synthetic */ C7856tD0 a0;
    public final /* synthetic */ C1396Nk2 b0;
    public final /* synthetic */ C8590vy1 c0;
    public final /* synthetic */ InterfaceC6123mk1 d0;
    public final /* synthetic */ InterfaceC6123mk1 e0;
    public final /* synthetic */ InterfaceC6123mk1 f0;
    public final /* synthetic */ C8322uy1 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VC0(C7180qh0 c7180qh0, boolean z, C7963td0 c7963td0, C6517oD0 c6517oD0, C7856tD0 c7856tD0, C1396Nk2 c1396Nk2, C8590vy1 c8590vy1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, C8322uy1 c8322uy1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = c7180qh0;
        this.X = z;
        this.Y = c7963td0;
        this.Z = c6517oD0;
        this.a0 = c7856tD0;
        this.b0 = c1396Nk2;
        this.c0 = c8590vy1;
        this.d0 = interfaceC6123mk1;
        this.e0 = interfaceC6123mk2;
        this.f0 = interfaceC6123mk3;
        this.g0 = c8322uy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((VC0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new VC0(this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, this.f0, this.g0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x008f A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x008d -> B:12:0x0090). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x008f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r25) {
        /*
            r24 = this;
            r0 = r24
            XU r1 = defpackage.XU.O
            int r2 = r0.V
            r3 = 1
            if (r2 == 0) goto L20
            if (r2 != r3) goto L18
            iQ1 r2 = r0.U
            iQ1 r4 = r0.T
            kQ1 r5 = r0.S
            defpackage.Gg3.i(r25)
            r6 = r1
            r1 = r3
            goto L90
        L18:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L20:
            defpackage.Gg3.i(r25)
            kQ1 r2 = new kQ1
            r2.<init>()
            r4 = -1
            r2.O = r4
            iQ1 r4 = new iQ1
            r4.<init>()
            iQ1 r5 = new iQ1
            r5.<init>()
            r6 = 1069547520(0x3fc00000, float:1.5)
            r5.O = r6
            r23 = r5
            r5 = r2
            r2 = r23
        L3f:
            UC0 r6 = new UC0
            mk1 r15 = r0.d0
            mk1 r14 = r0.e0
            qh0 r9 = r0.W
            boolean r10 = r0.X
            td0 r11 = r0.Y
            oD0 r13 = r0.Z
            tD0 r12 = r0.a0
            Nk2 r8 = r0.b0
            vy1 r7 = r0.c0
            mk1 r3 = r0.f0
            r22 = r1
            uy1 r1 = r0.g0
            r17 = r7
            r7 = r6
            r16 = r8
            r8 = r5
            r18 = r12
            r12 = r4
            r19 = r13
            r13 = r2
            r20 = r14
            r14 = r19
            r19 = r15
            r15 = r18
            r18 = r19
            r19 = r20
            r20 = r3
            r21 = r1
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r0.S = r5
            r0.T = r4
            r0.U = r2
            r1 = 1
            r0.V = r1
            PU r3 = r0.P
            mi1 r3 = defpackage.X53.a(r3)
            java.lang.Object r3 = r3.k0(r6, r0)
            r6 = r22
            if (r3 != r6) goto L90
            return r6
        L90:
            r3 = r1
            r1 = r6
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.VC0.u(java.lang.Object):java.lang.Object");
    }
}
