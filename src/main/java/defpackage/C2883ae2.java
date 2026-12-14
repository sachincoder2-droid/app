package defpackage;

import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: ae2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2883ae2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public Iterator S;
    public C5286jd2 T;
    public int U;
    public /* synthetic */ Object V;
    public final /* synthetic */ C0853Ie2 W;
    public final /* synthetic */ Set X;
    public final /* synthetic */ long Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2883ae2(C0853Ie2 c0853Ie2, ConcurrentHashMap.KeySetView keySetView, long j, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.W = c0853Ie2;
        this.X = keySetView;
        this.Y = j;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2883ae2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        C2883ae2 c2883ae2 = new C2883ae2(this.W, (ConcurrentHashMap.KeySetView) this.X, this.Y, interfaceC4174fU);
        c2883ae2.V = obj;
        return c2883ae2;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:56:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x004d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00da -> B:19:0x004d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:40:0x00ae
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.AbstractC5337jp
    public final java.lang.Object u(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C2883ae2.u(java.lang.Object):java.lang.Object");
    }
}
