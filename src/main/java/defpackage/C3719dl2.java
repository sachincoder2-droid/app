package defpackage;

/* JADX INFO: renamed from: dl2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3719dl2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C1533Ot S;
    public String T;
    public int U;
    public final /* synthetic */ C4522gl2 V;
    public final /* synthetic */ InterfaceC0555Fi0 W;
    public final /* synthetic */ InterfaceC4414gN X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3719dl2(C4522gl2 c4522gl2, InterfaceC0555Fi0 interfaceC0555Fi0, C4682hN c4682hN, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c4522gl2;
        this.W = interfaceC0555Fi0;
        this.X = c4682hN;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3719dl2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3719dl2(this.V, this.W, (C4682hN) this.X, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:19:0x005d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:23:0x006a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005b -> B:20:0x005e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r8) {
        /*
            r7 = this;
            XU r0 = defpackage.XU.O
            int r1 = r7.U
            r2 = 0
            r3 = 1
            r4 = 2
            if (r1 == 0) goto L24
            if (r1 == r3) goto L1d
            if (r1 != r4) goto L15
            java.lang.String r1 = r7.T
            Ot r5 = r7.S
            defpackage.Gg3.i(r8)
            goto L5e
        L15:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L1d:
            Ot r1 = r7.S
            defpackage.Gg3.i(r8)
        L22:
            r5 = r1
            goto L40
        L24:
            defpackage.Gg3.i(r8)
            gl2 r8 = r7.V
            Tt r8 = r8.k
            r8.getClass()
            Ot r1 = new Ot
            r1.<init>(r8)
        L33:
            r7.S = r1
            r7.T = r2
            r7.U = r3
            java.lang.Object r8 = r1.b(r7)
            if (r8 != r0) goto L22
            return r0
        L40:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L77
            java.lang.Object r8 = r5.c()
            r1 = r8
            java.lang.String r1 = (java.lang.String) r1
            r7.S = r5
            r7.T = r1
            r7.U = r4
            Fi0 r8 = r7.W
            java.lang.Object r8 = r8.j(r1, r7)
            if (r8 != r0) goto L5e
            return r0
        L5e:
            al2 r8 = (defpackage.EnumC2916al2) r8
            int r8 = r8.ordinal()
            gN r6 = r7.X
            if (r8 == 0) goto L72
            if (r8 == r4) goto L6c
            r1 = r5
            goto L33
        L6c:
            hN r6 = (defpackage.C4682hN) r6
            r6.j0(r2)
            goto L77
        L72:
            hN r6 = (defpackage.C4682hN) r6
            r6.j0(r1)
        L77:
            UG2 r8 = defpackage.UG2.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C3719dl2.u(java.lang.Object):java.lang.Object");
    }
}
