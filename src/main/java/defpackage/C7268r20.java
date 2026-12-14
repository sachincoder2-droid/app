package defpackage;

/* JADX INFO: renamed from: r20, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7268r20 extends MU1 implements InterfaceC0555Fi0 {
    public C7613sJ1 Q;
    public int R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ C5766lQ1 U;
    public final /* synthetic */ C5766lQ1 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7268r20(C5766lQ1 c5766lQ1, C5766lQ1 c5766lQ2, InterfaceC4174fU interfaceC4174fU) {
        super(interfaceC4174fU);
        this.U = c5766lQ1;
        this.V = c5766lQ2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7268r20) r((InterfaceC4174fU) obj2, (C3204bq2) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C7268r20 c7268r20 = new C7268r20(this.U, this.V, interfaceC4174fU);
        c7268r20.T = obj;
        return c7268r20;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0059  */
    /* JADX WARN: Code duplicated, block: B:20:0x0066 A[LOOP:2: B:16:0x0057->B:20:0x0066, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x006a A[EDGE_INSN: B:71:0x006a->B:22:0x006a BREAK  A[LOOP:2: B:16:0x0057->B:20:0x0066], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00a4 -> B:35:0x00a7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C7268r20.u(java.lang.Object):java.lang.Object");
    }
}
