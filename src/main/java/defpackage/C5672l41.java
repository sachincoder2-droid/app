package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: l41, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5672l41 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Object S;
    public Object T;
    public C3679dd0 U;
    public String V;
    public int W;
    public int X;
    public int Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ MayaForegroundService a0;
    public final /* synthetic */ String b0;
    public final /* synthetic */ String c0;
    public final /* synthetic */ String d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5672l41(MayaForegroundService mayaForegroundService, String str, String str2, String str3, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.a0 = mayaForegroundService;
        this.b0 = str;
        this.c0 = str2;
        this.d0 = str3;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5672l41) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C5672l41 c5672l41 = new C5672l41(this.a0, this.b0, this.c0, this.d0, interfaceC4174fU);
        c5672l41.Z = obj;
        return c5672l41;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0139  */
    /* JADX WARN: Code duplicated, block: B:74:0x013a A[Catch: all -> 0x0141, TryCatch #0 {all -> 0x0141, blocks: (B:71:0x0133, B:74:0x013a, B:76:0x013e, B:80:0x0147), top: B:92:0x0133 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x013e A[Catch: all -> 0x0141, TryCatch #0 {all -> 0x0141, blocks: (B:71:0x0133, B:74:0x013a, B:76:0x013e, B:80:0x0147), top: B:92:0x0133 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x0145  */
    /* JADX WARN: Code duplicated, block: B:82:0x0173 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:83:0x0174  */
    /* JADX WARN: Code duplicated, block: B:92:0x0133 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0139 -> B:85:0x0189). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x0174 -> B:84:0x017e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C5672l41.u(java.lang.Object):java.lang.Object");
    }
}
