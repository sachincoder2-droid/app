package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class F52 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public boolean S;
    public int T;
    public int U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ boolean X;
    public final /* synthetic */ I52 Y;
    public final /* synthetic */ C0490Es Z;
    public final /* synthetic */ float a0;
    public final /* synthetic */ int[] b0;
    public final /* synthetic */ C2505Yc c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F52(boolean z, I52 i52, C0490Es c0490Es, float f, int[] iArr, C2505Yc c2505Yc, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = z;
        this.Y = i52;
        this.Z = c0490Es;
        this.a0 = f;
        this.b0 = iArr;
        this.c0 = c2505Yc;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((F52) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        F52 f52 = new F52(this.X, this.Y, this.Z, this.a0, this.b0, this.c0, interfaceC4174fU);
        f52.W = obj;
        return f52;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:43:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x00f9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00f9 -> B:48:0x00fe). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.F52.u(java.lang.Object):java.lang.Object");
    }
}
