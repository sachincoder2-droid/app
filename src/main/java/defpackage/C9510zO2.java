package defpackage;

/* JADX INFO: renamed from: zO2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9510zO2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ AO2 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9510zO2(AO2 ao2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.U = ao2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C9510zO2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C9510zO2 c9510zO2 = new C9510zO2(this.U, interfaceC4174fU);
        c9510zO2.T = obj;
        return c9510zO2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:13:0x0033 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:16:0x003a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0054 A[Catch: Exception -> 0x0021, TRY_ENTER, TryCatch #0 {Exception -> 0x0021, blocks: (B:18:0x0048, B:21:0x0054, B:22:0x0073, B:24:0x0079, B:25:0x008c, B:27:0x0092, B:29:0x00a1, B:48:0x00c7, B:49:0x00d3, B:51:0x00d9, B:32:0x00a8, B:35:0x00ae, B:38:0x00b5, B:42:0x00bd, B:52:0x00e7, B:64:0x0114), top: B:69:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0079 A[Catch: Exception -> 0x0021, LOOP:0: B:22:0x0073->B:24:0x0079, LOOP_END, TryCatch #0 {Exception -> 0x0021, blocks: (B:18:0x0048, B:21:0x0054, B:22:0x0073, B:24:0x0079, B:25:0x008c, B:27:0x0092, B:29:0x00a1, B:48:0x00c7, B:49:0x00d3, B:51:0x00d9, B:32:0x00a8, B:35:0x00ae, B:38:0x00b5, B:42:0x00bd, B:52:0x00e7, B:64:0x0114), top: B:69:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0092 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:18:0x0048, B:21:0x0054, B:22:0x0073, B:24:0x0079, B:25:0x008c, B:27:0x0092, B:29:0x00a1, B:48:0x00c7, B:49:0x00d3, B:51:0x00d9, B:32:0x00a8, B:35:0x00ae, B:38:0x00b5, B:42:0x00bd, B:52:0x00e7, B:64:0x0114), top: B:69:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00a8 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:18:0x0048, B:21:0x0054, B:22:0x0073, B:24:0x0079, B:25:0x008c, B:27:0x0092, B:29:0x00a1, B:48:0x00c7, B:49:0x00d3, B:51:0x00d9, B:32:0x00a8, B:35:0x00ae, B:38:0x00b5, B:42:0x00bd, B:52:0x00e7, B:64:0x0114), top: B:69:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ae A[Catch: Exception -> 0x0021, TRY_LEAVE, TryCatch #0 {Exception -> 0x0021, blocks: (B:18:0x0048, B:21:0x0054, B:22:0x0073, B:24:0x0079, B:25:0x008c, B:27:0x0092, B:29:0x00a1, B:48:0x00c7, B:49:0x00d3, B:51:0x00d9, B:32:0x00a8, B:35:0x00ae, B:38:0x00b5, B:42:0x00bd, B:52:0x00e7, B:64:0x0114), top: B:69:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b5 A[Catch: Exception -> 0x0021, TRY_ENTER, TryCatch #0 {Exception -> 0x0021, blocks: (B:18:0x0048, B:21:0x0054, B:22:0x0073, B:24:0x0079, B:25:0x008c, B:27:0x0092, B:29:0x00a1, B:48:0x00c7, B:49:0x00d3, B:51:0x00d9, B:32:0x00a8, B:35:0x00ae, B:38:0x00b5, B:42:0x00bd, B:52:0x00e7, B:64:0x0114), top: B:69:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00b9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x00bd A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:18:0x0048, B:21:0x0054, B:22:0x0073, B:24:0x0079, B:25:0x008c, B:27:0x0092, B:29:0x00a1, B:48:0x00c7, B:49:0x00d3, B:51:0x00d9, B:32:0x00a8, B:35:0x00ae, B:38:0x00b5, B:42:0x00bd, B:52:0x00e7, B:64:0x0114), top: B:69:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:18:0x0048, B:21:0x0054, B:22:0x0073, B:24:0x0079, B:25:0x008c, B:27:0x0092, B:29:0x00a1, B:48:0x00c7, B:49:0x00d3, B:51:0x00d9, B:32:0x00a8, B:35:0x00ae, B:38:0x00b5, B:42:0x00bd, B:52:0x00e7, B:64:0x0114), top: B:69:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00e7 A[Catch: Exception -> 0x0021, TryCatch #0 {Exception -> 0x0021, blocks: (B:18:0x0048, B:21:0x0054, B:22:0x0073, B:24:0x0079, B:25:0x008c, B:27:0x0092, B:29:0x00a1, B:48:0x00c7, B:49:0x00d3, B:51:0x00d9, B:32:0x00a8, B:35:0x00ae, B:38:0x00b5, B:42:0x00bd, B:52:0x00e7, B:64:0x0114), top: B:69:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0103  */
    /* JADX WARN: Code duplicated, block: B:55:0x0105 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x0107  */
    /* JADX WARN: Code duplicated, block: B:57:0x0109  */
    /* JADX WARN: Code duplicated, block: B:59:0x010c  */
    /* JADX WARN: Code duplicated, block: B:60:0x010e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0110  */
    /* JADX WARN: Code duplicated, block: B:62:0x0111  */
    /* JADX WARN: Code duplicated, block: B:64:0x0114 A[Catch: Exception -> 0x0021, TRY_LEAVE, TryCatch #0 {Exception -> 0x0021, blocks: (B:18:0x0048, B:21:0x0054, B:22:0x0073, B:24:0x0079, B:25:0x008c, B:27:0x0092, B:29:0x00a1, B:48:0x00c7, B:49:0x00d3, B:51:0x00d9, B:32:0x00a8, B:35:0x00ae, B:38:0x00b5, B:42:0x00bd, B:52:0x00e7, B:64:0x0114), top: B:69:0x0048 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0031 -> B:14:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x0054
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r11) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C9510zO2.u(java.lang.Object):java.lang.Object");
    }
}
