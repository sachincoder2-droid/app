package defpackage;

/* JADX INFO: renamed from: ad, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2875ad extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C1533Ot S;
    public int T;
    public /* synthetic */ Object U;
    public final /* synthetic */ InterfaceC8659wD V;
    public final /* synthetic */ C2505Yc W;
    public final /* synthetic */ InterfaceC2232Vl2 X;
    public final /* synthetic */ InterfaceC2232Vl2 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2875ad(InterfaceC8659wD interfaceC8659wD, C2505Yc c2505Yc, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = interfaceC8659wD;
        this.W = c2505Yc;
        this.X = interfaceC6123mk1;
        this.Y = interfaceC6123mk2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2875ad) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2875ad c2875ad = new C2875ad(this.V, this.W, (InterfaceC6123mk1) this.X, (InterfaceC6123mk1) this.Y, interfaceC4174fU);
        c2875ad.U = obj;
        return c2875ad;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0035 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003e  */
    /* JADX WARN: Code duplicated, block: B:16:0x004c  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0033 -> B:12:0x0036). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x0035
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r13) {
        /*
            r12 = this;
            XU r0 = defpackage.XU.O
            int r1 = r12.T
            wD r2 = r12.V
            r3 = 1
            if (r1 == 0) goto L1d
            if (r1 != r3) goto L15
            Ot r1 = r12.S
            java.lang.Object r4 = r12.U
            WU r4 = (defpackage.WU) r4
            defpackage.Gg3.i(r13)
            goto L36
        L15:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1d:
            defpackage.Gg3.i(r13)
            java.lang.Object r13 = r12.U
            WU r13 = (defpackage.WU) r13
            Ot r1 = r2.iterator()
            r4 = r13
        L29:
            r12.U = r4
            r12.S = r1
            r12.T = r3
            java.lang.Object r13 = r1.b(r12)
            if (r13 != r0) goto L36
            return r0
        L36:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L69
            java.lang.Object r13 = r1.c()
            java.lang.Object r5 = r2.r()
            java.lang.Object r5 = defpackage.LD.a(r5)
            if (r5 != 0) goto L4e
            r7 = r13
            goto L4f
        L4e:
            r7 = r5
        L4f:
            Zc r13 = new Zc
            Vl2 r5 = r12.X
            r9 = r5
            mk1 r9 = (defpackage.InterfaceC6123mk1) r9
            Vl2 r5 = r12.Y
            r10 = r5
            mk1 r10 = (defpackage.InterfaceC6123mk1) r10
            Yc r8 = r12.W
            r11 = 0
            r6 = r13
            r6.<init>(r7, r8, r9, r10, r11)
            r5 = 0
            r6 = 0
            r7 = 3
            defpackage.AbstractC5030if3.f(r4, r5, r6, r13, r7)
            goto L29
        L69:
            UG2 r13 = defpackage.UG2.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2875ad.u(java.lang.Object):java.lang.Object");
    }
}
