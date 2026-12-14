package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EV0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public final /* synthetic */ C3644dV0 T;
    public final /* synthetic */ InterfaceC6123mk1 U;
    public final /* synthetic */ InterfaceC2232Vl2 V;
    public final /* synthetic */ InterfaceC2232Vl2 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EV0(C3644dV0 c3644dV0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC6123mk1 interfaceC6123mk6, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.T = c3644dV0;
        this.U = interfaceC6123mk1;
        this.V = interfaceC6123mk2;
        this.W = interfaceC6123mk3;
        this.X = interfaceC6123mk4;
        this.Y = interfaceC6123mk5;
        this.Z = interfaceC6123mk6;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((EV0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new EV0(this.T, this.U, (InterfaceC6123mk1) this.V, (InterfaceC6123mk1) this.W, this.X, this.Y, this.Z, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x004f  */
    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:21:0x005d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0077 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0075 -> B:15:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x005d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r15) {
        /*
            r14 = this;
            XU r0 = defpackage.XU.O
            int r1 = r14.S
            Vl2 r2 = r14.W
            Vl2 r3 = r14.V
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L24
            if (r1 == r6) goto L20
            if (r1 == r5) goto L1c
            if (r1 != r4) goto L14
            goto L20
        L14:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L1c:
            defpackage.Gg3.i(r15)
            goto L5e
        L20:
            defpackage.Gg3.i(r15)
            goto L41
        L24:
            defpackage.Gg3.i(r15)
            r14.S = r6
            r8 = r3
            mk1 r8 = (defpackage.InterfaceC6123mk1) r8
            r9 = r2
            mk1 r9 = (defpackage.InterfaceC6123mk1) r9
            dV0 r6 = r14.T
            mk1 r7 = r14.U
            mk1 r10 = r14.X
            mk1 r11 = r14.Y
            mk1 r12 = r14.Z
            r13 = r14
            java.lang.Object r15 = defpackage.AbstractC9264yU0.j(r6, r7, r8, r9, r10, r11, r12, r13)
            if (r15 != r0) goto L41
            return r0
        L41:
            java.time.ZoneId r15 = defpackage.C3911eV0.a
            long r6 = java.lang.System.currentTimeMillis()
            java.lang.String r15 = "^NSEI"
            boolean r15 = defpackage.C3911eV0.c(r6, r15)
            if (r15 == 0) goto L52
            r6 = 30000(0x7530, double:1.4822E-319)
            goto L55
        L52:
            r6 = 300000(0x493e0, double:1.482197E-318)
        L55:
            r14.S = r5
            java.lang.Object r15 = defpackage.R03.b(r6, r14)
            if (r15 != r0) goto L5e
            return r0
        L5e:
            r14.S = r4
            r8 = r3
            mk1 r8 = (defpackage.InterfaceC6123mk1) r8
            r9 = r2
            mk1 r9 = (defpackage.InterfaceC6123mk1) r9
            dV0 r6 = r14.T
            mk1 r7 = r14.U
            mk1 r10 = r14.X
            mk1 r11 = r14.Y
            mk1 r12 = r14.Z
            r13 = r14
            java.lang.Object r15 = defpackage.AbstractC9264yU0.j(r6, r7, r8, r9, r10, r11, r12, r13)
            if (r15 != r0) goto L41
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.EV0.u(java.lang.Object):java.lang.Object");
    }
}
