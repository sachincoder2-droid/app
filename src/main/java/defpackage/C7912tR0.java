package defpackage;

/* JADX INFO: renamed from: tR0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7912tR0 extends MU1 implements InterfaceC0555Fi0 {
    public C9489zJ1 Q;
    public int R;
    public /* synthetic */ Object S;
    public final /* synthetic */ InterfaceC0937Iz2 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7912tR0(InterfaceC0937Iz2 interfaceC0937Iz2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.T = interfaceC0937Iz2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7912tR0) r((InterfaceC4174fU) obj2, (C3204bq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7912tR0 c7912tR0 = new C7912tR0(this.T, interfaceC4174fU);
        c7912tR0.S = obj;
        return c7912tR0;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0053 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x005f  */
    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0074 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0051 -> B:17:0x0054). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:29:0x0074
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r13) {
        /*
            r12 = this;
            XU r0 = defpackage.XU.O
            int r1 = r12.R
            r2 = 1
            r3 = 2
            Iz2 r4 = r12.T
            if (r1 == 0) goto L28
            if (r1 == r2) goto L20
            if (r1 != r3) goto L18
            zJ1 r1 = r12.Q
            java.lang.Object r2 = r12.S
            bq2 r2 = (defpackage.C3204bq2) r2
            defpackage.Gg3.i(r13)
            goto L54
        L18:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L20:
            java.lang.Object r1 = r12.S
            bq2 r1 = (defpackage.C3204bq2) r1
            defpackage.Gg3.i(r13)
            goto L3c
        L28:
            defpackage.Gg3.i(r13)
            java.lang.Object r13 = r12.S
            r1 = r13
            bq2 r1 = (defpackage.C3204bq2) r1
            r12.S = r1
            r12.R = r2
            r13 = 0
            java.lang.Object r13 = defpackage.AbstractC4286ft2.c(r1, r13, r12, r3)
            if (r13 != r0) goto L3c
            return r0
        L3c:
            zJ1 r13 = (defpackage.C9489zJ1) r13
            long r5 = r13.c
            r4.d()
            r2 = r1
            r1 = r13
        L45:
            r12.S = r2
            r12.Q = r1
            r12.R = r3
            tJ1 r13 = defpackage.EnumC7881tJ1.P
            java.lang.Object r13 = r2.b(r13, r12)
            if (r13 != r0) goto L54
            return r0
        L54:
            sJ1 r13 = (defpackage.C7613sJ1) r13
            java.util.List r13 = r13.a
            int r5 = r13.size()
            r6 = 0
        L5d:
            if (r6 >= r5) goto L77
            java.lang.Object r7 = r13.get(r6)
            zJ1 r7 = (defpackage.C9489zJ1) r7
            long r8 = r7.a
            long r10 = r1.a
            boolean r8 = defpackage.C9221yJ1.a(r8, r10)
            if (r8 == 0) goto L74
            boolean r7 = r7.d
            if (r7 == 0) goto L74
            goto L45
        L74:
            int r6 = r6 + 1
            goto L5d
        L77:
            r4.b()
            UG2 r13 = defpackage.UG2.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7912tR0.u(java.lang.Object):java.lang.Object");
    }
}
