package defpackage;

/* JADX INFO: renamed from: We2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2308We2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public int T;
    public final /* synthetic */ C2505Yc U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2308We2(C2505Yc c2505Yc, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = c2505Yc;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2308We2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2308We2(this.U, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0028  */
    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    /* JADX WARN: Code duplicated, block: B:19:0x004c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x004f  */
    /* JADX WARN: Code duplicated, block: B:23:0x006a A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x004a -> B:20:0x004d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x006a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r14) {
        /*
            r13 = this;
            XU r0 = defpackage.XU.O
            int r1 = r13.T
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L19
            if (r1 != r2) goto L11
            defpackage.Gg3.i(r14)
            goto L6b
        L11:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L19:
            int r1 = r13.S
            defpackage.Gg3.i(r14)
            goto L4d
        L1f:
            defpackage.Gg3.i(r14)
            r1 = r3
        L23:
            r14 = 7
            r5 = 6
            r6 = 0
            if (r1 >= r14) goto L4f
            int r14 = r1 % 2
            if (r14 != 0) goto L2f
            r14 = 1065353216(0x3f800000, float:1.0)
            goto L31
        L2f:
            r14 = -1082130432(0xffffffffbf800000, float:-1.0)
        L31:
            java.lang.Float r8 = new java.lang.Float
            r8.<init>(r14)
            r14 = 45
            RF2 r9 = defpackage.Ea3.h(r14, r3, r6, r5)
            r13.S = r1
            r13.T = r4
            r10 = 0
            r12 = 12
            Yc r7 = r13.U
            r11 = r13
            java.lang.Object r14 = defpackage.C2505Yc.c(r7, r8, r9, r10, r11, r12)
            if (r14 != r0) goto L4d
            return r0
        L4d:
            int r1 = r1 + r4
            goto L23
        L4f:
            java.lang.Float r14 = new java.lang.Float
            r1 = 0
            r14.<init>(r1)
            r1 = 60
            RF2 r7 = defpackage.Ea3.h(r1, r3, r6, r5)
            r13.T = r2
            r8 = 0
            r10 = 12
            Yc r5 = r13.U
            r6 = r14
            r9 = r13
            java.lang.Object r14 = defpackage.C2505Yc.c(r5, r6, r7, r8, r9, r10)
            if (r14 != r0) goto L6b
            return r0
        L6b:
            UG2 r14 = defpackage.UG2.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2308We2.u(java.lang.Object):java.lang.Object");
    }
}
