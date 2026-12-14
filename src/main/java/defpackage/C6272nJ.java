package defpackage;

/* JADX INFO: renamed from: nJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6272nJ extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public InterfaceC6123mk1 T;
    public int U;
    public final /* synthetic */ C5468kJ V;
    public final /* synthetic */ InterfaceC6123mk1 W;
    public final /* synthetic */ InterfaceC6123mk1 X;
    public final /* synthetic */ InterfaceC6123mk1 Y;
    public final /* synthetic */ InterfaceC6123mk1 Z;
    public final /* synthetic */ InterfaceC6123mk1 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6272nJ(C5468kJ c5468kJ, InterfaceC6123mk1 interfaceC6123mk1, InterfaceC6123mk1 interfaceC6123mk2, InterfaceC6123mk1 interfaceC6123mk3, InterfaceC6123mk1 interfaceC6123mk4, InterfaceC6123mk1 interfaceC6123mk5, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.V = c5468kJ;
        this.W = interfaceC6123mk1;
        this.X = interfaceC6123mk2;
        this.Y = interfaceC6123mk3;
        this.Z = interfaceC6123mk4;
        this.a0 = interfaceC6123mk5;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((C6272nJ) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C6272nJ(this.V, this.W, this.X, this.Y, this.Z, this.a0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0048 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x004f  */
    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0071  */
    /* JADX WARN: Code duplicated, block: B:25:0x0083  */
    /* JADX WARN: Code duplicated, block: B:28:0x009a  */
    /* JADX WARN: Code duplicated, block: B:31:0x00ad A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00ab -> B:7:0x0012). Please report as a decompilation issue!!! */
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
            int r1 = r9.U
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L24
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L14
            int r1 = r9.S
            defpackage.Gg3.i(r10)
        L12:
            r10 = r1
            goto L29
        L14:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1c:
            int r1 = r9.S
            mk1 r5 = r9.T
            defpackage.Gg3.i(r10)
            goto L49
        L24:
            defpackage.Gg3.i(r10)
            r10 = -2147483648(0xffffffff80000000, float:-0.0)
        L29:
            qj1 r1 = defpackage.C5468kJ.d
            int r1 = defpackage.C5468kJ.f
            if (r1 == r10) goto L4f
            mk1 r5 = r9.X
            uX r10 = defpackage.AbstractC5651l00.b
            mJ r6 = new mJ
            kJ r7 = r9.V
            mk1 r8 = r9.W
            r6.<init>(r7, r8, r2)
            r9.T = r5
            r9.S = r1
            r9.U = r4
            java.lang.Object r10 = defpackage.AbstractC5030if3.h(r10, r6, r9)
            if (r10 != r0) goto L49
            return r0
        L49:
            java.util.List r10 = (java.util.List) r10
            r5.setValue(r10)
            goto L50
        L4f:
            r1 = r10
        L50:
            qj1 r10 = defpackage.C5468kJ.d
            java.lang.String r10 = defpackage.C5468kJ.e
            mk1 r5 = r9.Y
            mk1 r6 = r9.W
            java.lang.Object r6 = r6.getValue()
            bK r6 = (defpackage.C3064bK) r6
            java.lang.String r6 = r6.a
            boolean r6 = defpackage.AbstractC2894ag3.b(r10, r6)
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r5.setValue(r6)
            mk1 r5 = r9.Z
            if (r10 == 0) goto L71
            r10 = r4
            goto L72
        L71:
            r10 = 0
        L72:
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            r5.setValue(r10)
            mk1 r10 = r9.a0
            QK r5 = defpackage.QK.a
            boolean r6 = defpackage.QK.d()
            if (r6 == 0) goto L9a
            java.lang.String r6 = defpackage.QK.c
            mk1 r7 = r9.W
            java.lang.Object r7 = r7.getValue()
            bK r7 = (defpackage.C3064bK) r7
            java.lang.String r7 = r7.a
            boolean r6 = defpackage.AbstractC2894ag3.b(r6, r7)
            if (r6 == 0) goto L9a
            java.lang.String r5 = r5.i()
            goto L9c
        L9a:
            java.lang.String r5 = ""
        L9c:
            r10.setValue(r5)
            r9.T = r2
            r9.S = r1
            r9.U = r3
            r5 = 400(0x190, double:1.976E-321)
            java.lang.Object r10 = defpackage.R03.b(r5, r9)
            if (r10 != r0) goto L12
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6272nJ.u(java.lang.Object):java.lang.Object");
    }
}
