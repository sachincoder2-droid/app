package defpackage;

/* JADX INFO: renamed from: Fj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0559Fj0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ C5730lH1 U;
    public final /* synthetic */ InterfaceC6123mk1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0559Fj0(boolean z, C5730lH1 c5730lH1, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = z;
        this.U = c5730lH1;
        this.V = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C0559Fj0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C0559Fj0(this.T, this.U, this.V, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x003b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0048 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0046 -> B:14:0x002c). Please report as a decompilation issue!!! */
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
            int r1 = r7.S
            mk1 r2 = r7.V
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1e
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            defpackage.Gg3.i(r8)
            goto L2c
        L12:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1a:
            defpackage.Gg3.i(r8)
            goto L37
        L1e:
            defpackage.Gg3.i(r8)
            boolean r8 = r7.T
            if (r8 != 0) goto L2c
            r8 = 0
            r2.setValue(r8)
            UG2 r8 = defpackage.UG2.a
            return r8
        L2c:
            r7.S = r4
            lH1 r8 = r7.U
            java.lang.Object r8 = r8.R(r7)
            if (r8 != r0) goto L37
            return r0
        L37:
            pI1 r8 = (defpackage.C6806pI1) r8
            if (r8 == 0) goto L3e
            r2.setValue(r8)
        L3e:
            r7.S = r3
            r5 = 20000(0x4e20, double:9.8813E-320)
            java.lang.Object r8 = defpackage.R03.b(r5, r7)
            if (r8 != r0) goto L2c
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C0559Fj0.u(java.lang.Object):java.lang.Object");
    }
}
