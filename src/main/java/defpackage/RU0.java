package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class RU0 extends MU1 implements InterfaceC0555Fi0 {
    public C9489zJ1 Q;
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC0139Bi0 T;
    public final /* synthetic */ List U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RU0(InterfaceC0139Bi0 interfaceC0139Bi0, List list, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.T = interfaceC0139Bi0;
        this.U = list;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        ((RU0) r((InterfaceC4174fU) obj2, (C3204bq2) obj)).u(UG2.a);
        return XU.O;
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        RU0 ru0 = new RU0(this.T, this.U, interfaceC4174fU);
        ru0.S = obj;
        return ru0;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0041 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:17:0x0066  */
    /* JADX WARN: Code duplicated, block: B:19:0x0074 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0064 -> B:29:0x009b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0072 -> B:20:0x0075). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:9:0x0025
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r15) {
        /*
            r14 = this;
            XU r0 = defpackage.XU.O
            int r1 = r14.R
            r2 = 0
            r3 = 2
            java.util.List r4 = r14.U
            r5 = 32
            Bi0 r6 = r14.T
            r7 = 1
            if (r1 == 0) goto L2d
            if (r1 == r7) goto L25
            if (r1 != r3) goto L1d
            zJ1 r1 = r14.Q
            java.lang.Object r8 = r14.S
            bq2 r8 = (defpackage.C3204bq2) r8
            defpackage.Gg3.i(r15)
            goto L75
        L1d:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r15.<init>(r0)
            throw r15
        L25:
            java.lang.Object r1 = r14.S
            bq2 r1 = (defpackage.C3204bq2) r1
            defpackage.Gg3.i(r15)
            goto L42
        L2d:
            defpackage.Gg3.i(r15)
            java.lang.Object r15 = r14.S
            bq2 r15 = (defpackage.C3204bq2) r15
            r1 = r15
        L35:
            r14.S = r1
            r14.Q = r2
            r14.R = r7
            java.lang.Object r15 = defpackage.AbstractC4286ft2.c(r1, r2, r14, r3)
            if (r15 != r0) goto L42
            return r0
        L42:
            zJ1 r15 = (defpackage.C9489zJ1) r15
            long r8 = r15.c
            float r8 = defpackage.C1935Sp1.e(r8)
            dq2 r9 = r1.S
            long r9 = r9.k0
            long r9 = r9 >> r5
            int r9 = (int) r9
            int r10 = r4.size()
            int r8 = defpackage.AbstractC7864tF0.c(r8, r9, r10)
            java.lang.Integer r9 = new java.lang.Integer
            r9.<init>(r8)
            r6.k(r9)
            r8 = r1
            r1 = r15
        L62:
            boolean r15 = r15.d
            if (r15 == 0) goto L9b
            r14.S = r8
            r14.Q = r1
            r14.R = r3
            tJ1 r15 = defpackage.EnumC7881tJ1.P
            java.lang.Object r15 = r8.b(r15, r14)
            if (r15 != r0) goto L75
            return r0
        L75:
            sJ1 r15 = (defpackage.C7613sJ1) r15
            java.util.List r15 = r15.a
            java.util.Iterator r15 = r15.iterator()
        L7d:
            boolean r9 = r15.hasNext()
            if (r9 == 0) goto L95
            java.lang.Object r9 = r15.next()
            r10 = r9
            zJ1 r10 = (defpackage.C9489zJ1) r10
            long r10 = r10.a
            long r12 = r1.a
            boolean r10 = defpackage.C9221yJ1.a(r10, r12)
            if (r10 == 0) goto L7d
            goto L96
        L95:
            r9 = r2
        L96:
            r15 = r9
            zJ1 r15 = (defpackage.C9489zJ1) r15
            if (r15 != 0) goto L9d
        L9b:
            r1 = r8
            goto Lc1
        L9d:
            boolean r9 = r15.d
            if (r9 == 0) goto L62
            r15.a()
            long r9 = r15.c
            float r9 = defpackage.C1935Sp1.e(r9)
            dq2 r10 = r8.S
            long r10 = r10.k0
            long r10 = r10 >> r5
            int r10 = (int) r10
            int r11 = r4.size()
            int r9 = defpackage.AbstractC7864tF0.c(r9, r10, r11)
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r9)
            r6.k(r10)
            goto L62
        Lc1:
            r6.k(r2)
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.RU0.u(java.lang.Object):java.lang.Object");
    }
}
