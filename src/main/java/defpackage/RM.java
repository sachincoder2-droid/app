package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class RM extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public InterfaceC8659wD S;
    public byte[] T;
    public int U;
    public int V;
    public int W;
    public /* synthetic */ Object X;
    public final /* synthetic */ InterfaceC9308ye0[] Y;
    public final /* synthetic */ InterfaceC0035Ai0 Z;
    public final /* synthetic */ InterfaceC0659Gi0 a0;
    public final /* synthetic */ InterfaceC9576ze0 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RM(InterfaceC4174fU interfaceC4174fU, InterfaceC9576ze0 interfaceC9576ze0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0659Gi0 interfaceC0659Gi0, InterfaceC9308ye0[] interfaceC9308ye0Arr) {
        super(2, interfaceC4174fU);
        this.Y = interfaceC9308ye0Arr;
        this.Z = interfaceC0035Ai0;
        this.a0 = interfaceC0659Gi0;
        this.b0 = interfaceC9576ze0;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((RM) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        InterfaceC0659Gi0 interfaceC0659Gi0 = this.a0;
        RM rm = new RM(interfaceC4174fU, this.b0, this.Z, interfaceC0659Gi0, this.Y);
        rm.X = obj;
        return rm;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:32:0x00dc A[DONT_INVERT, EDGE_INSN: B:32:0x00dc->B:19:0x009f BREAK  A[LOOP:0: B:25:0x00bd->B:44:?]] */
    /* JADX WARN: Code duplicated, block: B:33:0x00de  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ff A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x0100  */
    /* JADX WARN: Code duplicated, block: B:40:0x0118 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[LOOP:0: B:25:0x00bd->B:44:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1, types: [Tt] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v2, types: [AO1, wD] */
    /* JADX WARN: Type inference failed for: r11v3, types: [AO1, wD] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v6, types: [wD] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00fd -> B:19:0x009f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0116 -> B:41:0x0119). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:33:0x00de
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r21) {
        /*
            Method dump skipped, instruction units count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.RM.u(java.lang.Object):java.lang.Object");
    }
}
