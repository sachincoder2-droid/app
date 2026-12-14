package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class LX0 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public long S;
    public int T;
    public int U;
    public final /* synthetic */ FW1 V;
    public final /* synthetic */ InterfaceC0035Ai0 W;
    public final /* synthetic */ InterfaceC6123mk1 X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LX0(FW1 fw1, KZ0 kz0, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = fw1;
        this.W = kz0;
        this.X = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((LX0) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new LX0(this.V, (KZ0) this.W, this.X, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    /* JADX WARN: Code duplicated, block: B:17:0x004d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x004e -> B:19:0x004f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r9) {
        /*
            r8 = this;
            XU r0 = defpackage.XU.O
            int r1 = r8.U
            r2 = 1
            r3 = 2
            if (r1 == 0) goto L21
            if (r1 == r2) goto L18
            if (r1 != r3) goto L10
            defpackage.Gg3.i(r9)
            goto L65
        L10:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L18:
            int r1 = r8.T
            long r3 = r8.S
            defpackage.Gg3.i(r9)
            r4 = r3
            goto L4f
        L21:
            defpackage.Gg3.i(r9)
            FW1 r9 = r8.V
            if (r9 == 0) goto L5a
            r4 = 750(0x2ee, double:3.705E-321)
        L2a:
            r9 = 6
            r1 = 0
            if (r3 <= 0) goto L52
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r3)
            EQ r7 = defpackage.AbstractC4191fY0.a
            mk1 r7 = r8.X
            r7.setValue(r6)
            qj0 r6 = defpackage.C7190qj0.a
            v92 r7 = defpackage.EnumC8377v92.n0
            defpackage.C7190qj0.b(r6, r7, r1, r9)
            r8.S = r4
            r8.T = r3
            r8.U = r2
            java.lang.Object r9 = defpackage.R03.b(r4, r8)
            if (r9 != r0) goto L4e
            return r0
        L4e:
            r1 = r3
        L4f:
            int r3 = r1 + (-1)
            goto L2a
        L52:
            qj0 r0 = defpackage.C7190qj0.a
            v92 r2 = defpackage.EnumC8377v92.o0
            defpackage.C7190qj0.b(r0, r2, r1, r9)
            goto L65
        L5a:
            r8.U = r3
            r1 = 6000(0x1770, double:2.9644E-320)
            java.lang.Object r9 = defpackage.R03.b(r1, r8)
            if (r9 != r0) goto L65
            return r0
        L65:
            Ai0 r9 = r8.W
            r9.a()
            UG2 r9 = defpackage.UG2.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.LX0.u(java.lang.Object):java.lang.Object");
    }
}
