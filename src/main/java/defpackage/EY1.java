package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class EY1 extends MU1 implements InterfaceC0555Fi0 {
    public Object[] Q;
    public long[] R;
    public int S;
    public int T;
    public int U;
    public int V;
    public long W;
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ FY1 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EY1(FY1 fy1, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.Z = fy1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((EY1) r((InterfaceC4174fU) obj2, (Y42) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        EY1 ey1 = new EY1(this.Z, interfaceC4174fU);
        ey1.Y = obj;
        return ey1;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0051  */
    /* JADX WARN: Code duplicated, block: B:20:0x008b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x008d  */
    /* JADX WARN: Code duplicated, block: B:23:0x0093  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x004f -> B:22:0x0091). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0051 -> B:14:0x0062). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006b -> B:19:0x0088). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            XU r1 = defpackage.XU.O
            int r2 = r0.X
            r3 = 1
            r4 = 0
            r5 = 8
            if (r2 == 0) goto L2c
            if (r2 != r3) goto L24
            int r2 = r0.V
            int r6 = r0.U
            long r7 = r0.W
            int r9 = r0.T
            int r10 = r0.S
            long[] r11 = r0.R
            java.lang.Object[] r12 = r0.Q
            java.lang.Object r13 = r0.Y
            Y42 r13 = (defpackage.Y42) r13
            defpackage.Gg3.i(r21)
            goto L88
        L24:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2c:
            defpackage.Gg3.i(r21)
            java.lang.Object r2 = r0.Y
            Y42 r2 = (defpackage.Y42) r2
            FY1 r6 = r0.Z
            jk1 r6 = r6.O
            java.lang.Object[] r7 = r6.b
            long[] r6 = r6.a
            int r8 = r6.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto L96
            r9 = r4
        L41:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L91
            int r12 = r9 - r8
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r2
            r2 = r4
            r18 = r10
            r11 = r6
            r10 = r8
            r6 = r12
            r12 = r7
            r7 = r18
        L62:
            if (r2 >= r6) goto L8b
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r7
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L88
            int r4 = r9 << 3
            int r4 = r4 + r2
            r4 = r12[r4]
            r0.Y = r13
            r0.Q = r12
            r0.R = r11
            r0.S = r10
            r0.T = r9
            r0.W = r7
            r0.U = r6
            r0.V = r2
            r0.X = r3
            r13.b(r0, r4)
            return r1
        L88:
            long r7 = r7 >> r5
            int r2 = r2 + r3
            goto L62
        L8b:
            if (r6 != r5) goto L96
            r8 = r10
            r6 = r11
            r7 = r12
            r2 = r13
        L91:
            if (r9 == r8) goto L96
            int r9 = r9 + 1
            goto L41
        L96:
            UG2 r1 = defpackage.UG2.a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.EY1.u(java.lang.Object):java.lang.Object");
    }
}
