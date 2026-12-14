package defpackage;

import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: loaded from: classes.dex */
public final class Y21 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C6956pr2 S;
    public WM0 T;
    public int U;
    public int V;
    public /* synthetic */ Object W;
    public final /* synthetic */ MayaForegroundService X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y21(MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.X = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((Y21) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        Y21 y21 = new Y21(this.X, interfaceC4174fU);
        y21.W = obj;
        return y21;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00b8 A[Catch: Exception -> 0x00c9, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x00c9, blocks: (B:41:0x00b8, B:23:0x0075), top: B:81:0x0075 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00d5 A[Catch: Exception -> 0x00e9, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x00e9, blocks: (B:46:0x00d5, B:20:0x0066), top: B:79:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x00ed A[Catch: Exception -> 0x012b, TRY_ENTER, TryCatch #0 {Exception -> 0x012b, blocks: (B:51:0x00ed, B:54:0x00ff, B:56:0x0109, B:14:0x0048, B:17:0x0057), top: B:75:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00fe A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0109 A[Catch: Exception -> 0x012b, TRY_LEAVE, TryCatch #0 {Exception -> 0x012b, blocks: (B:51:0x00ed, B:54:0x00ff, B:56:0x0109, B:14:0x0048, B:17:0x0057), top: B:75:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x012a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:61:0x0148 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:64:0x0166 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x017c A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:66:0x017a -> B:39:0x00b2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r12) {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.Y21.u(java.lang.Object):java.lang.Object");
    }
}
