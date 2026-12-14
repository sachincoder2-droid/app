package defpackage;

/* JADX INFO: renamed from: hk1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4785hk1 extends MU1 implements InterfaceC0555Fi0 {
    public C1083Kk0 Q;
    public C5319jk1 R;
    public long[] S;
    public int T;
    public int U;
    public int V;
    public int W;
    public long X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ C5319jk1 a0;
    public final /* synthetic */ C1083Kk0 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4785hk1(C5319jk1 c5319jk1, C1083Kk0 c1083Kk0, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.a0 = c5319jk1;
        this.b0 = c1083Kk0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C4785hk1) r((InterfaceC4174fU) obj2, (Y42) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C4785hk1 c4785hk1 = new C4785hk1(this.a0, this.b0, interfaceC4174fU);
        c4785hk1.Z = obj;
        return c4785hk1;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0096  */
    /* JADX WARN: Code duplicated, block: B:23:0x009e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0050 -> B:22:0x009c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0052 -> B:14:0x0065). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006e -> B:19:0x0091). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r22) {
        /*
            r21 = this;
            r0 = r21
            XU r1 = defpackage.XU.O
            int r2 = r0.Y
            r3 = 1
            r4 = 0
            r5 = 8
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            int r2 = r0.W
            int r6 = r0.V
            long r7 = r0.X
            int r9 = r0.U
            int r10 = r0.T
            long[] r11 = r0.S
            jk1 r12 = r0.R
            Kk0 r13 = r0.Q
            java.lang.Object r14 = r0.Z
            Y42 r14 = (defpackage.Y42) r14
            defpackage.Gg3.i(r22)
            goto L91
        L27:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2f:
            defpackage.Gg3.i(r22)
            java.lang.Object r2 = r0.Z
            Y42 r2 = (defpackage.Y42) r2
            jk1 r6 = r0.a0
            long[] r7 = r6.a
            int r8 = r7.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto La1
            Kk0 r9 = r0.b0
            r10 = r4
        L42:
            r11 = r7[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L9c
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = r2
            r2 = r4
            r19 = r11
            r12 = r6
            r11 = r7
            r6 = r13
            r13 = r9
            r9 = r10
            r10 = r8
            r7 = r19
        L65:
            if (r2 >= r6) goto L94
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r7
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L91
            int r4 = r9 << 3
            int r4 = r4 + r2
            r13.P = r4
            java.lang.Object[] r5 = r12.b
            r4 = r5[r4]
            r0.Z = r14
            r0.Q = r13
            r0.R = r12
            r0.S = r11
            r0.T = r10
            r0.U = r9
            r0.X = r7
            r0.V = r6
            r0.W = r2
            r0.Y = r3
            r14.b(r0, r4)
            return r1
        L91:
            long r7 = r7 >> r5
            int r2 = r2 + r3
            goto L65
        L94:
            if (r6 != r5) goto La1
            r8 = r10
            r7 = r11
            r6 = r12
            r2 = r14
            r10 = r9
            r9 = r13
        L9c:
            if (r10 == r8) goto La1
            int r10 = r10 + 1
            goto L42
        La1:
            UG2 r1 = defpackage.UG2.a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C4785hk1.u(java.lang.Object):java.lang.Object");
    }
}
